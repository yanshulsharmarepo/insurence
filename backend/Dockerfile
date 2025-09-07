# Use an official Python runtime as a parent image

# Set the working directory in the container

# Copy the current directory contents into the container at /app

# Install any needed dependencies

# Expose port 5000 to access the application

# Install MySQL client and other system dependencies

# Run the Flask app when the container launches


FROM python:3.9-slim

# Set environment variables to avoid interactive prompts during installation
ENV PYTHONUNBUFFERED=1
ENV PIP_NO_CACHE_DIR=off

# Set the working directory inside the container
WORKDIR /app

# Copy the requirements.txt file into the container
COPY requirements.txt .

# Install system dependencies required for MySQL Connector
RUN apt-get update && \
    apt-get install -y \
    default-libmysqlclient-dev && \
    rm -rf /var/lib/apt/lists/*

# Install Python dependencies from requirements.txt
RUN pip install --no-cache-dir -r requirements.txt

# Copy the rest of the application code into the container
COPY . .

# Expose the port the app runs on (if applicable)

# Command to run the Flask app (modify if necessary)
# Expose the port the app runs on (if applicable)
EXPOSE 5000

# Command to run the Flask app (modify if necessary)
CMD ["python", "main.py"]
