from flask import jsonify

from database.mysqlDatabase import DatabaseConnectionPool

def get_db_connection():
    db_connection = DatabaseConnectionPool()
    return db_connection.get_connection()

def getUserByToken(token):
    connection = get_db_connection()
    cursor = connection.cursor(dictionary=True)

    cursor.execute("""
            SELECT insurence_users.id as id, insurence_users.email as email, insurence_company.name as name , insurence_company.id as insurence_company_id FROM insurence_users LEFT JOIN insurence_company on insurence_company.id=insurence_users.insurence_company_id where token = %s limit 1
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
        'insurence_company_id' : users['insurence_company_id'],
    }
