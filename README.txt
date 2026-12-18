SCHOLARMATCH - INTELLIGENT SCHOLARSHIP RECOMMENDATION SYSTEM

REQUIREMENTS
- Java 17 or later
- Apache Maven 3.10.3 or later

HOW TO RUN FROM CMD / POWERSHELL
1. Open CMD or PowerShell in the folder containing pom.xml.
2. Run: mvn clean compile
3. Run: mvn exec:java

MAIN MENU
1. Existing Student Login
2. New Student Registration
3. Admin Login
4. Exit

PRELOADED STUDENT LOGIN
The project includes 15 sample student accounts.
Student IDs: STU1001 to STU1015
Demo password for each preloaded student: student123

NEW STUDENTS
Choose New Student Registration. Enter the requested details and create a password.
The system generates a new Student ID and saves the student record and login details.

ADMIN LOGIN
Username: admin
Password: admin123
Only the admin can view the complete student dataset, add scholarships,
update application statuses, and open the application status pie chart.

DATA FILES
- data/students.txt: student profile dataset (admin can view it through the application)
- data/users.txt: student login credentials
- data/scholarships.txt: scholarship records
- data/applications.txt: application records

IMPORTANT
The included student and scholarship records are fictional demonstration data.
Replace them with verified records before using the system for real decisions.
This is a classroom demonstration. The sample credentials are stored locally
for simplicity; production systems should use securely hashed passwords.
