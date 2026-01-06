🍽️ Restaurant Ordering & Billing System
Course: Software Architecture and Design
Institution: Cairo University - Faculty of Computers and AI
Team Members:
    • Mahmoud Magdy Mahmoud


📋 Table of Contents
    • Overview 
    • Features 
    • Design Patterns 
    • Project Structure 
    • Installation & Setup 
    • How to Run 
    • Usage Guide 
    • System Requirements 
    • Documentation 

🎯 Overview
This is a comprehensive Restaurant Ordering & Billing System that demonstrates all eight required design patterns and follows SOLID principles. The system allows customers to interactively browse menus, customize meals, place orders, process payments, and generate bills.
Key Highlights:
    • ✅ 8 Design Patterns implemented correctly 
    • ✅ SOLID Principles compliance 
    • ✅ Interactive user interface 
    • ✅ Modular and extensible architecture 
    • ✅ Clean, well-documented code 

✨ Features
Customer Features:
    • 🍽️ Browse Multiple Menu Types (Vegetarian, Non-Vegetarian, Kids Menu) 
    • 🍕 Select Items with Variants (Italian Pizza, Classic Burger, Grilled Chicken, etc.) 
    • 🎨 Customize Orders with add-ons (Extra Cheese, Sauces, Toppings) 
    • 📦 Choose Order Type (Dine-in, Delivery, Takeaway) 
    • 💰 Apply Discounts (Category-based: Chicken 15%, Meat 20%, Pizza 10%) 
    • 💳 Multiple Payment Methods (Cash, Credit Card, Mobile Wallet) 
    • 🧾 Generate Receipt with itemized bill, taxes, and discounts 
System Features:
    • 🔔 Real-time Notifications to Kitchen and Waiter systems 
    • 📊 Automatic Tax Calculation (8%) 
    • 🔄 Flexible Order Management 
    • 🎯 Interactive Menu-Driven Interface 

🏗️ Design Patterns
Our system implements the following design patterns:
Pattern	Purpose	Implementation
1. Facade	Unified interface for complex subsystems	RestaurantFacade
2. Abstract Factory	Create families of related menu items	MenuFactory hierarchy
3. Factory Method	Create menu item variants	MenuItemFactory hierarchy
4. Decorator	Add customizations dynamically	MenuItemDecorator + concrete decorators
5. Observer	Notify systems when orders placed	OrderObserver (Kitchen, Waiter)
6. Strategy (Payment)	Interchangeable payment algorithms	PaymentStrategy implementations
7. Strategy (Discount)	Interchangeable discount algorithms	DiscountStrategy implementations
8. Template Method	Fixed workflow with customizable steps	OrderingWorkflow

🚀 Installation & Setup
Prerequisites:
    • Java Development Kit (JDK) 8 or higher 
    • Any Java IDE (IntelliJ IDEA, Eclipse, VS Code) or command line 
Setup Steps:
Option 1: Using Command Line
    1. Extract the ZIP file:
       unzip ID1_ID2.zip
       cd RestaurantSystem
    2. Create bin directory (if not exists):
       mkdir bin
Option 2: Using IDE
    1. Extract ZIP file 
    2. Open IDE (IntelliJ IDEA / Eclipse / VS Code) 
    3. Import Project: 
        ◦ IntelliJ: File → Open → Select RestaurantSystem folder 
        ◦ Eclipse: File → Import → Existing Projects → Select folder 
        ◦ VS Code: File → Open Folder → Select RestaurantSystem 

▶️ How to Run
Method 1: Command Line (Windows)
# Compile all Java files
javac -d bin -sourcepath src src\com\restaurant\Main.java

# Run the application
java -cp bin com.restaurant.Main
Method 2: Command Line (Linux/Mac)
# Compile all Java files
javac -d bin -sourcepath src src/com/restaurant/Main.java

# Run the application
java -cp bin com.restaurant.Main
Method 3: Using IDE
    1. IntelliJ IDEA:
        ◦ Right-click Main.java → Run 'Main.main()' 
    2. Eclipse:
        ◦ Right-click Main.java → Run As → Java Application 
    3. VS Code:
        ◦ Open Main.java → Press F5 (or click Run button) 

📖 Usage Guide
Starting the Application
When you run the program, you'll see:
============================================================
️  WELCOME TO RESTAURANT ORDERING SYSTEM  🍽️
============================================================
Step-by-Step Order Process:
1️⃣ Select Order Type
📋 SELECT ORDER TYPE:
1. Dine-in
2. Delivery
3. Takeaway

Enter your choice (1-3): 
2️⃣ Choose Menu Type
🍴 SELECT MENU TYPE:
1. Vegetarian Menu
2. Non-Vegetarian Menu
3. Kids Menu

Enter your choice (1-3): 
3️⃣ Add Items
🍽️  ADD ITEMS TO YOUR ORDER:
1. Add Main Dish
2. Add Side Dish
3. Done adding items

Enter your choice (1-3): 
4️⃣ Select Variants
When adding items, choose from available variants:
    • Pizza: Italian, Eastern, Classic 
    • Burger: Classic, Cheese, Deluxe 
    • Salad: Caesar, Greek, Garden 
    • Chicken: Grilled, Fried, Roasted 
    • Meat: Steak, Ribs, Lamb 
5️⃣ Customize Items
🎨 CUSTOMIZE YOUR ITEM:
1. Add Extra Cheese (+$2.00)
2. Add Sauce (+$1.50)
3. Add Topping (+$1.00)
4. No more customizations
6️⃣ Select Discount
💰 SELECT DISCOUNT:
1. No Discount
2. Chicken Discount (15% off)
3. Meat Discount (20% off)
4. Pizza Discount (10% off)
7️⃣ Choose Payment
💳 SELECT PAYMENT METHOD:
1. Cash
2. Credit Card
3. Mobile Wallet
8️⃣ Review & Confirm
    • View order summary with all items 
    • See subtotal, tax, discount, and total 
    • Confirm to place order 
9️⃣ Order Placed!
    • Kitchen and Waiter systems are notified 
    • Receipt is generated 
    • Option to place another order 

💻 System Requirements
Minimum Requirements:
    • OS: Windows 7/8/10/11, macOS, or Linux 
    • Java: JDK 8 or higher 
    • RAM: 512 MB 
    • Disk Space: 50 MB 
Recommended:
    • Java: JDK 11 or higher 
    • RAM: 1 GB or more 
    • IDE: IntelliJ IDEA, Eclipse, or VS Code with Java extensions 

📚 Documentation
Files Included:
    1. DesignDocument.md
        ◦ Comprehensive design decisions 
        ◦ Pattern explanations 
        ◦ SOLID principles implementation 
        ◦ System architecture 
        ◦ Extensibility examples 
    2. UMLDiagram.png
        ◦ Complete UML class diagram 
        ◦ Shows all design patterns 
        ◦ Class relationships 
        ◦ Method signatures 
    3. Source Code
        ◦ Fully commented 
        ◦ Clean architecture 
        ◦ 38 Java files 
        ◦ Pattern implementations 
    4. README.md (this file)
        ◦ Setup instructions 
        ◦ Usage guide 
        ◦ Project overview 

🧪 Testing
Manual Testing Scenarios:
    1. Test All Menu Types:
        ◦ Place order with Vegetarian menu 
        ◦ Place order with Non-Vegetarian menu 
        ◦ Place order with Kids menu 
    2. Test Decorators (Stacking):
        ◦ Add item with no customizations 
        ◦ Add item with one customization 
        ◦ Add item with multiple customizations (cheese + sauce + topping) 
    3. Test Discounts:
        ◦ Order with chicken items + chicken discount 
        ◦ Order with meat items + meat discount 
        ◦ Order with mixed items + appropriate discount 
        ◦ Order with no discount 
    4. Test Payments:
        ◦ Pay with cash 
        ◦ Pay with credit card (test card number input) 
        ◦ Pay with mobile wallet (test wallet ID input) 
    5. Test Order Types:
        ◦ Dine-in order 
        ◦ Delivery order 
        ◦ Takeaway order 
    6. Test Observer Pattern:
        ◦ Verify kitchen receives notification 
        ◦ Verify waiter receives notification 
        ◦ Check notification content matches order 

🔧 Troubleshooting
Common Issues:
Issue 1: "javac is not recognized"
Solution: Add Java to your PATH or use full path to javac
Issue 2: "package com.restaurant does not exist"
Solution: Make sure you're compiling from the correct directory with -sourcepath src
Issue 3: "Could not find or load main class"
Solution: Use correct classpath: java -cp bin com.restaurant.Main
Issue 4: Compilation errors
Solution: Verify all 38 files are present and package declarations are correct

📞 Contact
For questions or clarifications about this project:
Team Members:
    • 01153345579
Course: Software Architecture and Design
Instructor: Manar Elkady
Institution: Cairo University - Faculty of Computers and AI

📄 License
This project is submitted as coursework for Cairo University. All rights reserved by the authors.

🙏 Acknowledgments
    • Cairo University Faculty of Computers and AI 
    • Course instructor and teaching assistants 
    • Design Patterns: Elements of Reusable Object-Oriented Software (Gang of Four) 
    • Clean Architecture principles by Robert C. Martin 

Version: 1.0


