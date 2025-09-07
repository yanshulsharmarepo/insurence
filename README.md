# 🚀 Flask + MySQL + phpMyAdmin with Docker Compose

This project runs a **Flask app**, **MySQL database**, and **phpMyAdmin** interface using **Docker Compose**.

---

## 📦 Docker Compose Setup

### `docker-compose.yml`

```yaml
version: '3.8'

services:

  flask-app:
    build: ./iiitg/
    ports:
      - "5000:5000"
    restart: always
    depends_on:
      - mysql-db
    volumes:
      - .:/app
    networks:
      - app-network

  mysql:
    image: mysql:latest
    container_name: mysql-db
    restart: always
    environment:
      MYSQL_ROOT_PASSWORD: example # Root password for MySQL
      MYSQL_DATABASE: example_db    # Creates database on startup
      MYSQL_USER: user              # Creates a user
      MYSQL_PASSWORD: userpassword  # User password
    volumes:
      - mysql_data:/var/lib/mysql    # Persists MySQL data
    ports:
      - "3306:3306"
    networks:
      - app-network

  phpmyadmin:
    image: phpmyadmin/phpmyadmin
    container_name: phpmyadmin
    restart: always
    environment:
      PMA_HOST: mysql
      PMA_PORT: 3306
      MYSQL_ROOT_PASSWORD: example
    ports:
      - "8080:80"
    networks:
      - app-network

networks:
  app-network:
    driver: bridge

volumes:
  mysql_data:


flask-app → Runs your Flask application from ./iiitg/.
🔗 Access: http://localhost:5000

mysql-db → Runs MySQL with persistent storage.
🔗 Access: localhost:3306 (use any MySQL client)

phpmyadmin → Web-based MySQL management interface.
🔗 Access: http://localhost:8080

app-network → Shared network that allows all services to communicate internally.

mysql_data (volume) → Persists MySQL data files even if the container is stopped or rebuilt.
```
## 🛠 Setting Up Android Studio (Optional - for Frontend Projects)

If you also have Android frontend projects in this repository, follow these steps:

1. **Install Android Studio**  
   📥 [Download & Install Guide](https://developer.android.com/codelabs/basic-android-kotlin-compose-install-android-studio#0)

2. **Open Your Frontend Projects**  
   - Launch **Android Studio**
   - Click **"Open"** and select the folder containing your frontend project
   - Allow Android Studio to sync Gradle dependencies (this may take a few minutes)

3. **Run the Project**  
   - Choose a physical device (USB connected) or start an emulator
   - Click **Run ▶️** in Android Studio to build and launch the app

## 🛠 Setting Up nginx
1. **If you want to run all backend service in one project then use nginx**
    - GO to nginx project and run docker compose.yml 



