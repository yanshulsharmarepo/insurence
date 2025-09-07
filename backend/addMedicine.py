import json
import mysql.connector
from mysql.connector import Error


# Function to read data from the JSON file
def read_json_file(file_path):
    with open(file_path, 'r') as file:
        data = json.load(file)
    return data


# Function to insert data into MySQL
def insert_data_into_mysql(data):
    try:
        # Connect to MySQL
        connection = mysql.connector.connect(
            host='localhost',
            user='root',
            password='example',  # Your MySQL password
            database='insurance_db'  # Your database name
        )

        if connection.is_connected():
            cursor = connection.cursor()

            # SQL insert query
            insert_query = """
                INSERT INTO medicines (medicine_name, price, data)
                VALUES (%s, %s, %s)
            """
            # Loop through the data and insert each record
            for record in data:
                # price = int(record["price(\u20b9)"]) if record["price(\u20b9)"] else None
                # Insert record into the database
                int_value = int(float(record["price(\u20b9)"]))
                print(int(int_value))

                cursor.execute(insert_query, (record['name'], int_value, json.dumps(record)))  # Store as JSON
            # Commit the changes to the database
            connection.commit()

            print(f"{cursor.rowcount} records inserted successfully.")

    except Error as e:
        print(f"Error connecting to MySQL: {e}")
    finally:
        if connection.is_connected():
            cursor.close()
            connection.close()
            print("MySQL connection closed.")


# Read JSON data
file_path = '/home/yanshul/Documents/Projects/iiit-insurence/defaultData/indian_medicine_data.json'
json_data = read_json_file(file_path)

# Insert data into MySQL
insert_data_into_mysql(json_data)
