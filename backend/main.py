from flask import Flask, request, jsonify
import mysql.connector
from mysql.connector import Error
from datetime import datetime
import secrets
from database.mysqlDatabase import DatabaseConnectionPool
import database
import services.user as userService
import services.insurenceUser  as insurenceUserService
import services.hospitaluser  as hospitaluserService
from flask_cors import CORS

app = Flask(__name__)
CORS(app)

# Database connection function
def get_db_connection():
    db_connection = DatabaseConnectionPool()
    return db_connection.get_connection()


# Route to register a normal user
@app.route('/register_user', methods=['POST'])
def register_user():
    data = request.get_json()
    mobile_no = data.get('mobile_no')
    password = data.get('password')
    name = data.get('name')

    token = secrets.token_hex(16)

    connection = get_db_connection()
    print(connection)
    cursor = connection.cursor()

    cursor.execute("""
        INSERT INTO users (name,mobile_no, password, token) 
        VALUES (%s,%s, %s, %s)
    """, (name,mobile_no, password, token))

    connection.commit()
    cursor.close()
    connection.close()

    return jsonify({'message': 'User registered successfully', 'success': True}), 201

@app.route('/login_user', methods=['POST'])
def login_user():
    data = request.get_json()
    mobile_no = data.get('mobile_no')
    password = data.get('password')

    connection = get_db_connection()
    cursor = connection.cursor(dictionary=True)

    cursor.execute("""
        SELECT * FROM users WHERE mobile_no = %s AND password = %s
    """, (mobile_no, password))

    user = cursor.fetchone()
    cursor.close()
    connection.close()
    if user is None:
        return jsonify({'error': 'Invalid mobile number or password'}), 401

    # Generate JWT token
    token = user['token']

    return jsonify({
        'message': 'Login successful',
        'token': token, 'success': True,
    }), 200


@app.route('/all_users_claims', methods=['POST'])
def all_users_claims():
    data = request.get_json()

    hospitalUserData = userService.getUserByToken(data['token'])
    print(hospitalUserData)
    connection = get_db_connection()
    cursor = connection.cursor(dictionary=True)

    cursor.execute("""
    SELECT users.name as userName,claims.policy_number as policy_number ,claims.claim_status as claim_status, claims.hospital_users_id as hospital_users_id, hospital.name as hospitalName, insurence_company.name as insurenceCompanyName
FROM users left join claims on claims.user_id = users.id 
LEFT JOIN insurence_company on insurence_company.id = claims.insurence_company_id 
LEFT JOIN hospital_users on hospital_users.id = claims.hospital_users_id LEFT JOIN hospital on hospital.id= hospital_users.hospital_id
WHERE users.id = %s
""", (hospitalUserData["id"],))

    claims = cursor.fetchall()
    cursor.close()
    connection.close()
    if claims is None:
        return jsonify({'error': 'Invalid mobile number or password'}), 401
    dataToSend = []
    print(claims)
    # for claim in claims:
    #     print(claim)
    #     dataToSend.append({
    #         'userName': claim[0],
    #         'policyNumber': claim[1],
    #         'status': claim[2],
    #         'hospitalUsersId': claim[3],
    #         'hospitalName': claim[4],
    #         'insurenceCompanyName': claim[5],
    #     })

    # Generate JWT token

    return jsonify({
        'message': 'data fetch successful', 'claims' :claims,
         'success': True
    }), 200

# Route for hospitals to add their users
@app.route('/register_hospital_user', methods=['POST'])
def register_hospital_user():
    data = request.get_json()
    hospital_id = data.get('hospital_id')
    email = data.get('email')
    password = data.get('password')
    token = secrets.token_hex(16)

    connection = get_db_connection()
    cursor = connection.cursor()

    cursor.execute("""
        INSERT INTO hospital_users (hospital_id, email, password, token) 
        VALUES (%s, %s, %s, %s)
    """, (hospital_id, email, password, token))

    connection.commit()
    cursor.close()
    connection.close()
    return jsonify({'message': 'Hospital user registered successfully', 'success': True}), 201


@app.route('/login_hospital_user', methods=['POST'])
def login_hospital_user():
    data = request.get_json()
    email = data.get('email')
    password = data.get('password')

    # Retrieve a database connection from the pool
    connection = get_db_connection()
    if connection is None:
        return jsonify({'error': 'Database connection failed'}), 500

    try:
        cursor = connection.cursor(dictionary=True)
        cursor.execute("""
            SELECT * FROM hospital_users WHERE email = %s AND password = %s
        """, (email, password))

        hospital_user = cursor.fetchone()
        cursor.close()
        connection.close()
        if hospital_user is None:
            return jsonify({'error': 'Invalid email or password'}), 401

        # Generate JWT token
        token = hospital_user['token']
        print(hospital_user)
        return jsonify({
            'message': 'Login successful', 'id':hospital_user['hospital_id'],
            'token': token, 'success': True
        }), 200
    except Error as e:
        # Log any error that happens during the database operation
        return jsonify({'error': f"Database error: {e}"}), 500

        # Ensure the cursor and connection are closed after the operation
        # if cursor:
        #     cursor.close()
        # if connection:
        #     connection.close()
@app.route('/create_claim', methods=['POST'])
def create_claim():
    data = request.get_json()

    hospitalUserData  = hospitaluserService.getUserByToken(data['token'])

    if(hospitalUserData is None):
        return jsonify({'error': 'Invalid token', 'success': False}), 200
    policy_number = data.get('policy_number')
    claim_amount = 0#data.get('claim_amount')
    getting_amount = 0#data.get('getting_amount')
    insurence_company_id = data.get('insurence_company_id')
    hospital_users_id = hospitalUserData['id']
    user_id = data.get('user_id')
    UserData = userService.getUserByMobile(data['user_id'])
    if(UserData is None):
        return jsonify({'message': 'Invalid mobile number or password','success': False}), 401

    print(hospitalUserData,policy_number,claim_amount,getting_amount,insurence_company_id,hospital_users_id,user_id)
    claim_status = 'pending'  # Default claim status
   
    connection = get_db_connection()
    cursor = connection.cursor()

    cursor.execute("""
        INSERT INTO claims (policy_number, claim_amount, getting_amount, claim_status, insurence_company_id, hospital_users_id, user_id) 
        VALUES (%s, %s, %s, %s, %s, %s, %s)
    """, (policy_number, claim_amount, getting_amount, claim_status, insurence_company_id, hospital_users_id, UserData['id']))

    connection.commit()
    cursor.close()
    #cursor.close()
    connection.close()
    return jsonify({'message': 'Claim created successfully', 'success': True}), 201


# Route to add a medicine (for hospital users)
@app.route('/add_medicine', methods=['POST'])
def add_medicine():
    # Check if the user is authenticated via the JWT token
    # Get medicine data from request
    data = request.get_json()
    token = data.get('token')
    hospitalUserData  = hospitaluserService.getUserByToken(data['token'])
    if(hospitalUserData is None):
        return jsonify({'error': 'Invalid token', 'success': False}), 200
    print(hospitalUserData)
    medicine_id = data.get('medicine_id')
    price = data.get('price')
    claims_id = data.get('claims_id')  # Additional data related to the medicine

    # Insert medicine into the medicines table
    connection = get_db_connection()
    cursor = connection.cursor()

    #cursor.close()
    #connection.close()

    # Insert into medicine_approval table with initial approval status 'pending'
    cursor.execute("""
        INSERT INTO medicine_approval (medicine_id, approval_status, claims_id,price)
        VALUES (%s, 'pending', %s, %s)
    """, (medicine_id,claims_id, price))

    connection.commit()
    cursor.close()
   #cursor.close()
    connection.close()
    return jsonify({'message': 'Medicine added successfully and waiting for approval!', 'success': True}), 201

@app.route('/update_medicine', methods=['POST'])
def update_medicine():
    # Check if the user is authenticated via the JWT token
    # Get medicine data from request
    data = request.get_json()
    token = data.get('token')
    hospitalUserData = hospitaluserService.getUserByToken(data['token'])
    if (hospitalUserData is None):
        return jsonify({'error': 'Invalid token', 'success': False}), 200

    medicine_id = data.get('medicine_id')
    id = data.get('id')
    price = data.get('price')
    claims_id = data.get('claims_id')  # Additional data related to the medicine

    # Insert medicine into the medicines table
    connection = get_db_connection()
    cursor = connection.cursor()



    # Insert into medicine_approval table with initial approval status 'pending'
    cursor.execute("""
        UPDATE medicine_approval
        SET medicine_id = %s, claims_id = %s, price = %s
        WHERE id = %s
    """, (medicine_id, claims_id, price, id))

    connection.commit()
    cursor.close()
    #cursor.close()
    connection.close()
    return jsonify({'message': 'Medicine added successfully and waiting for approval!', 'success': True}), 201


@app.route('/get_all_claims_hospitals', methods=['POST'])
def get_all_claims_hospitals():
    # Check if the user is authenticated via the JWT token
    # Get medicine data from request
    data = request.get_json()
    token = data.get('token')
    hospitalUserData = hospitaluserService.getUserByToken(data['token'])
    if (hospitalUserData is None):
        return jsonify({'error': 'Invalid token', 'success': False}), 200


    # Insert medicine into the medicines table
    connection = get_db_connection()
    cursor = connection.cursor()



    # Insert into medicine_approval table with initial approval status 'pending'
     #cursor.execute("""cursor.execute("""
      #          select claims.id as claimsId,hospital.id as hospitalId, claims.hospital_users_id as hospitalUsersId,hospital.name as hospitalName , claims.claim_status as   claimStatus, claims.policy_number as policy_number 
       #         from claims left join hospital_users on claims.hospital_users_id = hospital_users.id
       #          LEFT JOIN hospital ON hospital_users.hospital_id = hospital.id where hospital.id = %s
       #   """, (hospitalUserData['hospital_id'],))


 #   cursor.execute("""
#		 select claims.id as claimsId,hospital.id as hospitalId, claims.hospital_users_id as hospitalUsersId,hospital.name as hospitalName , claims.claim_status as   claimStatus, claims.policy_number as policy_number ,users.name  as username, 
#users.mobile_no  as mobile_no from claims left join hospital_users on claims.hospital_users_id = hospital_users.id LEFT JOIN hospital ON hospital_users.hospital_id = hospital.id LEFT JOIN users ON users.id = claims.user_id where hospital.id  = %s
#     """, (hospitalUserData['hospital_id'],))

    cursor.execute("""
	select claims.id as claimsId,hospital.id as hospitalId, claims.hospital_users_id as hospitalUsersId,hospital.name as hospitalName , claims.claim_status as   claimStatus, claims.policy_number as policy_number ,users.name  as username, 
users.mobile_no  as mobile_no, insurence_company.name as insurenceCompanyName  from claims left join hospital_users on claims.hospital_users_id = hospital_users.id LEFT JOIN hospital ON hospital_users.hospital_id = hospital.id LEFT JOIN users ON users.id = claims.user_id  LEFT JOIN insurence_company ON claims.insurence_company_id = insurence_company.id where hospital.id = %s 
    """,(hospitalUserData['hospital_id'],))
    claims = cursor.fetchall()  # Fetch all results as a list of dictionaries

    # Close the database connection
    cursor.close()
   #cursor.close()
    connection.close()
    # If no claims are found, return a message
    if not claims:
        return jsonify({'message': 'No claims found for this hospital.', 'success': True}), 200

    dataToSend = []
    for claim in claims:
        dataToSend.append({
            'claimsId' : claim[0],
            'hospitalId': claim[1],
            'hospitalUsersId': claim[2],
            'hospitalName':claim[3],
            'claimStatus'  : claim[4],
            'policy'  : claim[5],
	    'username'  : claim[6],
            'mobilenumber'  : claim[7],
            'company' : claim[8]


        })
    # Return the claims data in the response
    return jsonify({
        'claims': dataToSend,
        'success': True
    }), 200

@app.route('/get_all_claims_medicines_hospitals', methods=['POST'])
def get_all_claims_medicines_hospitals():
    # Check if the user is authenticated via the JWT token
    # Get medicine data from request
    data = request.get_json()
    token = data.get('token')
    claimsId = data.get('claimsId')

    hospitalUserData = hospitaluserService.getUserByToken(data['token'])
    if (hospitalUserData is None):
        return jsonify({'error': 'Invalid token', 'success': False}), 200


    # Insert medicine into the medicines table
    connection = get_db_connection()
    cursor = connection.cursor()



    # Insert into medicine_approval table with initial approval status 'pending'
    cursor.execute("""
                select medicine_approval.id as id , medicine_approval.price as price, approval_status as approval_status, reason as reason,medicines.id as medicineId,  medicines.medicine_name as medicine_name  from medicine_approval 
               left join medicines on medicines.id = medicine_approval.medicine_id  where claims_id = %s
          """, (claimsId,))

    claims = cursor.fetchall()  # Fetch all results as a list of dictionaries

    # Close the database connection
    cursor.close()
   #cursor.close()
    connection.close()
    # If no claims are found, return a message
    if not claims:
        return jsonify({'message': 'No claims found for this hospital.', 'success': True}), 200

    dataToSend = []
    for claim in claims:
        dataToSend.append({
            'id': claim[0],
            'price': claim[1],
            'approvalStatus': claim[2],
            'reason': claim[3],
            'medicineId': claim[4],
            'medicineName': claim[5],
        })
    # Return the claims data in the response
    return jsonify({
        'claims': dataToSend,
        'success': True
    }), 200




# Route to add an insurance company user
@app.route('/register_insurence_user', methods=['POST'])
def register_insurence_user():
    data = request.get_json()
    insurence_company_id = data.get('insurence_company_id')
    email = data.get('email')
    password = data.get('password')
    token = secrets.token_hex(16)

    connection = get_db_connection()
    cursor = connection.cursor()

    cursor.execute("""
        INSERT INTO insurence_users (insurence_company_id, email, password, token) 
        VALUES (%s, %s, %s, %s)
    """, (insurence_company_id, email, password, token))

    connection.commit()
    cursor.close()
   #cursor.close()
    connection.close()
    return jsonify({'message': 'Insurance company user registered successfully'}), 201

@app.route('/login_insurance_user', methods=['POST'])
def login_insurance_user():
    data = request.get_json()
    email = data.get('email')
    password = data.get('password')

    connection = get_db_connection()
    cursor = connection.cursor(dictionary=True)

    cursor.execute("""
        SELECT * FROM insurence_users WHERE email = %s AND password = %s
    """, (email, password))

    insurance_user = cursor.fetchone()
    cursor.close()
    #cursor.close()
    connection.close()
    if insurance_user is None:
        return jsonify({'error': 'Invalid email or password'}), 401

    # Generate JWT token
    token =  insurance_user['token']

    return jsonify({
        'message': 'Login successful',
        'token': token
    }), 200

@app.route('/approve_medicine_by', methods=['POST'])
def approve_medicine():
    # Check if the user is authenticated via the JWT token
    # Get medicine data from request
    data = request.get_json()
    print(data)
    token = data.get('token')
    insurenceUserData = insurenceUserService.getUserByToken(data['token'])
    if (insurenceUserData is None):
        return jsonify({'error': 'Invalid token', 'success': False}), 200

    print(insurenceUserData)
    approved_by = insurenceUserData['id']
    id = data.get('id')
    approval_status = data.get('status')
    reason = data.get('reason')  # Additional data related to the medicine

    # Insert medicine into the medicines table
    connection = get_db_connection()
    cursor = connection.cursor()



    # Insert into medicine_approval table with initial approval status 'pending'
    cursor.execute("""
        UPDATE medicine_approval
        SET approval_status = %s, reason = %s, approved_by= %s
        WHERE id = %s
    """, (approval_status, reason, approved_by , id ))

    connection.commit()
    cursor.close()
    #cursor.close()
    connection.close()
    return jsonify({'message': 'Medicine added successfully and waiting for approval!'}), 201


@app.route('/get_all_claims_insurence', methods=['POST'])
def get_all_claims_insurence():
    # Check if the user is authenticated via the JWT token
    # Get medicine data from request
    data = request.get_json()
    token = data.get('token')
    hospitalUserData = insurenceUserService.getUserByToken(data['token'])
    if (hospitalUserData is None):
        return jsonify({'error': 'Invalid token', 'success': False}), 200

    print(hospitalUserData)
    # Insert medicine into the medicines table
    connection = get_db_connection()
    cursor = connection.cursor()



    # Insert into medicine_approval table with initial approval status 'pending'
    cursor.execute("""
                select claims.id as claimsId,hospital.id as hospitalId, claims.hospital_users_id as hospitalUsersId,hospital.name as hospitalName ,claims.claim_status as   claimStatus 
                from claims left join hospital_users on claims.hospital_users_id = hospital_users.id
                 LEFT JOIN hospital ON hospital_users.hospital_id = hospital.id where claims.insurence_company_id = %s
          """, (hospitalUserData['insurence_company_id'],))

    claims = cursor.fetchall()  # Fetch all results as a list of dictionaries

    # Close the database connection
    cursor.close()
    #cursor.close()
    connection.close()
    # If no claims are found, return a message
    if not claims:
        return jsonify({'message': 'No claims found for this hospital.', 'success': True}), 200
    dataToSend = []
    for claim in claims:
        dataToSend.append({
            'claimsId': claim[0],
            'hospitalId': claim[1],
            'hospitalUsersId': claim[2],
            'hospitalName': claim[3],
            'claimStatus': claim[4],

        })

    # Return the claims data in the response
    return jsonify({
        'claims': dataToSend,
        'success': True
    }), 200

@app.route('/get_all_claims_medicines_insurence', methods=['POST'])
def get_all_claims_medicines_insurence():
    # Check if the user is authenticated via the JWT token
    # Get medicine data from request
    data = request.get_json()
    token = data.get('token')
    claimsId = data.get('claimsId')

    hospitalUserData = insurenceUserService.getUserByToken(data['token'])
    if (hospitalUserData is None):
        return jsonify({'error': 'Invalid token', 'success': False}), 200


    # Insert medicine into the medicines table
    connection = get_db_connection()
    cursor = connection.cursor()



    # Insert into medicine_approval table with initial approval status 'pending'
    cursor.execute("""
                    select medicine_approval.id as id , medicine_approval.price as price, approval_status as approval_status, reason as reason,medicines.id as medicineId,  medicines.medicine_name as medicine_name  from medicine_approval 
                   left join medicines on medicines.id = medicine_approval.medicine_id  where claims_id = %s
              """, (claimsId,))

    claims = cursor.fetchall()  # Fetch all results as a list of dictionaries

    # Close the database connection
    cursor.close()
   #cursor.close()
    connection.close()
    # If no claims are found, return a message
    if not claims:
        return jsonify({'message': 'No claims found for this hospital.', 'success': True}), 200
    dataToSend = []
    for claim in claims:
        dataToSend.append({
            'id': claim[0],
            'price': claim[1],
            'approvalStatus': claim[2],
            'reason': claim[3],
            'medicineId': claim[4],
            'medicineName': claim[5],
        })
    # Return the claims data in the response
    return jsonify({
        'claims': dataToSend,
        'success': True
    }), 200



@app.route('/update_claimns', methods=['POST'])
def update_claimns():
    # Check if the user is authenticated via the JWT token
    # Get medicine data from request
    data = request.get_json()
    token = data.get('token')
    id = data.get('id')
    status = data.get('status')
    hospitalUserData = hospitaluserService.getUserByToken(data['token'])
    if (hospitalUserData is None):
        return jsonify({'error': 'Invalid token', 'success': False}), 200


    # Insert medicine into the medicines table
    connection = get_db_connection()
    cursor = connection.cursor()


    cursor.execute("""
UPDATE `claims` SET `claim_status` = %s WHERE `id` = %s;
    """,(status,id,))
      # Fetch all results as a list of dictionaries
    connection.commit()
    cursor.close()
   #cursor.close()
    connection.close()
    # Close the database connection
    #cursor.close()

    # If no claims are found, return a message
    return jsonify({'message': 'Insurance company user registered successfully'}), 201


@app.route('/searchMedicines', methods=['GET'])
def get_medicines():
    # Connect to the database (replace with your database details)
    connection = get_db_connection()
    cursor = connection.cursor()
    search_term = request.args.get('search', '')
    # SQL query to search for medicine names containing 'dd'
#    query = "SELECT * FROM medicines WHERE medicine_name LIKE ?"
#    cursor.execute(query, ('%'+search_term+'%',))  # Using parameterized query
    query = "SELECT * FROM medicines WHERE medicine_name LIKE %s"
    cursor.execute(query, ('%' + search_term + '%',))  
    # Fetch all results
    results = cursor.fetchall()

    # Close the cursor and connection
    cursor.close()
    #conn.close()
   #cursor.close()
    connection.close()
    # If no results are found, return a message
    if not results:
        return jsonify({"message": "No medicines found with 'dd' in the name"}), 404

    # Return results as JSON
    medicines = []
    for row in results:
        medicines.append({
            "medicine_id": row[0],  # Assuming the first column is ID
            "medicine_name": row[1]  # Assuming the second column is name
        })

    return jsonify(medicines)

@app.route('/searchInsuranceCompanies', methods=['GET'])
def searchInsuranceCompanies():
    # Connect to the database (replace with your database details)
    connection = get_db_connection()
    cursor = connection.cursor()
    search_term = request.args.get('search', '')
    # SQL query to search for medicine names containing 'dd'
#    query = "SELECT * FROM medicines WHERE medicine_name LIKE ?"
#    cursor.execute(query, ('%'+search_term+'%',))  # Using parameterized query
    query = "SELECT * FROM insurence_company WHERE name LIKE %s"
    cursor.execute(query, ('%' + search_term + '%',))  
    # Fetch all results
    results = cursor.fetchall()

    # Close the cursor and connection
    cursor.close()
    #conn.close()
   #cursor.close()
    connection.close()
    # If no results are found, return a message
    if not results:
        return jsonify({"message": "No medicines found with 'dd' in the name"}), 404

    # Return results as JSON
    medicines = []
    for row in results:
        medicines.append({
            "id": row[0],  # Assuming the first column is ID
            "name": row[1]  # Assuming the second column is name
        })

    return jsonify(medicines)

if __name__ == '__main__':
    app.run(host='0.0.0.0', port=5000, debug=False)
