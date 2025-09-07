import mysql.connector
from mysql.connector import Error
from mysql.connector import pooling
import logging

# Configure logging for better error tracking
logging.basicConfig(level=logging.DEBUG)

class DatabaseConnectionPool:
    _instance = None
    _connection_pool = None

    def __new__(cls):
        """Ensure only one instance of the connection pool is created"""
        if cls._instance is None:
            cls._instance = super(DatabaseConnectionPool, cls).__new__(cls)
            cls._connection_pool = cls._create_connection_pool()
        return cls._instance

    @staticmethod
    def _create_connection_pool():
        """Create the MySQL connection pool with a size of 30"""
        try:
            # Establish the connection pool with a maximum size of 30
            connection_pool = pooling.MySQLConnectionPool(
                pool_name="mypool",
                pool_size=30,  # Set the pool size to 30
                host="172.31.47.30",  # Database host
                user="root",  # MySQL user
                password="example",  # MySQL password
                database="insurance_db"  # Database name
            )
            logging.info("Connection pool created successfully.")
            return connection_pool
        except Error as e:
            # Log the error and return None if the connection pool fails to be created
            logging.error(f"Error creating connection pool: {e}")
            return None

    def get_connection(self):
        """Retrieve a connection from the pool"""
        if self._connection_pool:
            try:
                # Attempt to retrieve a connection from the pool
                connection = self._connection_pool.get_connection()
                if connection.is_connected():
                    logging.info("Successfully retrieved connection from pool.")
                    return connection
                else:
                    logging.error("Connection retrieved from pool is not connected.")
                    return None
            except Error as e:
                # Handle any errors that occur while retrieving a connection
                logging.error(f"Error retrieving connection from pool: {e}")
                return None
        else:
            logging.error("Connection pool not available.")
            return None

# Usage of the Singleton Pattern
def get_db_connection():
    """Retrieve a database connection from the pool using the singleton pattern"""
    db_connection = DatabaseConnectionPool()
    return db_connection.get_connection()

# Example of usage in the Flask route (or any other part of the application):
