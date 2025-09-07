from flask import jsonify

from database.mysqlDatabase import DatabaseConnectionPool

def get_db_connection():
    db_connection = DatabaseConnectionPool()
    return db_connection.get_connection()


def getUserByToken(token):
    connection = get_db_connection()
    cursor = connection.cursor(dictionary=True)

    cursor.execute("""
            SELECT hospital_users.id as id, hospital_users.email as email, hospital.name as name , hospital.id as hospital_id FROM hospital_users LEFT JOIN hospital on hospital.id=hospital_users.hospital_id where token = %s limit 1
        """, (token,))

    users = cursor.fetchone()
    cursor.close()
    connection.close()
    if users is None:
        return {}

    return {
        'id': users['id'],
        'name': users['name'],
        'email': users['email'],
        "hospital_id": users['hospital_id'],
    }
