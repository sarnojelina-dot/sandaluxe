# SANDALUXE for NetBeans 8.2 and JDK 8

1. Extract the entire ZIP into a fresh folder and close older SANDALUXE projects.
2. Start MySQL in XAMPP. Check database.properties if your MySQL server uses a different port, username or password. The local classroom defaults are localhost, port 3306, root and an empty password.
3. In NetBeans open SANDALUXE_Ant, then Clean and Build and Run Project. You can also run Start-SANDALUXE.bat in this folder.
4. On sign-in or registration the app connects to MySQL and requests database creation if missing. The account must have the necessary permissions. For an empty database it creates the tables and starter data. If setup fails or tables are missing, use phpMyAdmin to import database/sandaluxe.sql and check the credentials. Start Apache for phpMyAdmin.
5. Open Source Packages > sandaluxe > HomeForm.java or ShopForm.java > Design for customers, DashboardForm.java > Design for admins to edit. The form scales to the window at runtime. Longer records scroll within their tables.

Admin login    admin@sandaluxe.com / admin123
Customer login customer@sandaluxe.com / customer123

Keep the project folder together. The JDBC driver in lib is included. Existing MySQL accounts keep their previous passwords. Old local demo records are not migrated. DemoStore is retained for isolated tests only. The application uses MySQL, with no storage dropdown or fallback. Payment is simulated. Use only for a local classroom demo.

See PHOTO_GUIDE.txt for editing customer product photos.
