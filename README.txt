# NetBeans MySQL Homepage Project (With Dedicated MySQL User)

This project is ready to run with NetBeans and MySQL. 
It includes error handling and a dedicated MySQL user account.

## MySQL User for the Project
- Username: `javauser`
- Password: `java123`
- Database: `sample_db`

## Application Login (GUI)
- Username: `admin`
- Password: `admin123`

## Setup Instructions
1. **Unzip the Project**  
   Open it in NetBeans.

2. **Add JDBC Driver**  
   Replace the placeholder in `lib/` with the real `mysql-connector-java-8.0.33.jar`  
   Download it from: https://repo1.maven.org/maven2/com/mysql/mysql-connector-j/8.0.33/

3. **Import SQL Script**  
   Run `sample_db.sql` in MySQL.  
   This will:
   - Create `sample_db` database  
   - Create `users` table  
   - Insert default app user `admin/admin123`  
   - Create MySQL user `javauser/java123` with full access to `sample_db`  

4. **Run the Project**  
   Run `LoginForm.java` in NetBeans.  
   Use app login `admin/admin123`.  

Enjoy coding!
