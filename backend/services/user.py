from flask import jsonify

from database.mysqlDatabase import DatabaseConnectionPool

def get_db_connection():
    db_connection = DatabaseConnectionPool()
    return db_connection.get_connection()


def getUserByToken(token):
    connection = get_db_connection()
    cursor = connection.cursor(dictionary=True)

    cursor.execute("""
            SELECT * FROM users where token = %s limit 1
        """, (token,))

    users = cursor.fetchone()
    cursor.close()
    connection.close()
    if users is None:
        return {}

    return {
        'id': users['id'],
        'name': users['name'],
        'mobile_no': users['mobile_no'],
    }



def getUserByMobile(token):
    connection = get_db_connection()
    cursor = connection.cursor(dictionary=True)

    cursor.execute("""
            SELECT * FROM users where mobile_no = %s limit 1
        """, (token,))

    users = cursor.fetchone()
    cursor.close()
    connection.close()
    if users is None:
        return {}

    return {
        'id': users['id'],
        'name': users['name'],
        'mobile_no': users['mobile_no'],
    }
