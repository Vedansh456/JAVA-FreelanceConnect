FreelanceConnect

A Java desktop application where Customers can post freelance gigs and Freelancers can accept them. Built using Java Swing for the GUI and Java Serialization for saving data.


Project Files

Coremodels.java      - Person, User, Gig classes and StatusTracker interface
Datamanager.java     - save() and load() methods using file serialization
FreelanceApp.java    - main application, GUI, login, and dashboard

How to Run

javac OOPsproject/*.java
java OOPsproject.FreelanceApp

Or open the project in any Java IDE and run FreelanceApp.java directly.


 How to Use

1. Enter a username and password
2. Select a role - Customer or Freelancer
3. Click Login / Register

If the account does not exist it will be created automatically.

As a Customer, click Post Gig, enter a title and budget, and it appears in the table.

As a Freelancer, select a gig from the table and click Accept Selected to claim it.


OOP Concepts Used
| Abstract Class | Person is abstract, extended by User |
| Inheritance | User extends Person |
| Interface | Gig implements StatusTracker |
| Serialization | DataManager saves and loads data to .dat files |
| Java Swing GUI | JFrame, JTable, JButton, JComboBox, JOptionPane |
| Collections | ArrayList is used to store users and gigs |


Data Storage

No database is used. Data is saved to two files in the project directory.

users.dat    - saves all user accounts
gigs.dat     - saves all posted gigs

These files are created automatically on first run.
