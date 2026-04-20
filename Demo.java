import java.util.*;

class Demo {

    static Scanner input = new Scanner(System.in);

    static String[][] suppliers = new String[2][2];

    static String[][] items = new String[2][6];

    static String[] itemCategories = new String[2];

    static int supplierCount = 0;
    static int itemCount = 0;
    static int itemCategoriesCount = 0;

    static String currentUsername = "admin";
    static String currentPassword = "1234";

    // suppliersla wadi krana widiha
    private static void expandSupplierArray() {
        String[][] newSuppliers = new String[suppliers.length * 2][2]; // double the size

        // coppy old data 
        for (int i = 0; i < supplierCount; i++) {
            newSuppliers[i][0] = suppliers[i][0];
            newSuppliers[i][1] = suppliers[i][1];
        }

        suppliers = newSuppliers;

    }

    // Clear Console method
    private static void clearConsole() {
        final String os = System.getProperty("os.name");

        try {
            if (os.equals("Linux")) {
                System.out.print("\033\143");
            } else if (os.equals("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (final Exception e) {
            System.err.println(e.getMessage());
        }
    }

    // Supplier Management Main Page 
    public static void supplierMainPage() {
        while (true) {
            clearConsole();

            System.out.println("\n+------------------------------------------------------------------------+");
            System.out.println("| \t \t \t   SUPPLIER MANAGEMENT       \t \t \t |");
            System.out.println("+------------------------------------------------------------------------+");

            System.out.println("[1] Add Supplier \t [2] Update Supplier \n[3] Delete Supplier \t [4] View Supplier \n[5] Search Supplier \t [6] Home Page");

            System.out.print("\nEnter an option to continue > ");
            int option = input.nextInt();

            input.nextLine(); // Consume newline

            switch (option) {
                case 1:
                    addSuppliers();
                    break;
                case 2:
                    updateSupplierName();
                    break;
                case 3:
                    deleteSupplier();
                    break;
                case 4:
                    viewAllSuppliers();
                    break;
                case 5:
                    searchSupplier();
                    break;
                case 6:
                    homePage();
                    return;
                default:
                    System.out.println("Invalid Option! Please choose between 1 - 5.");
                    System.out.print("\nPress Enter to continue...");
                    input.nextLine();
                    break;
            }
        }
    }

    // Add Suppliers method
    public static void addSuppliers() {
        clearConsole();

        System.out.println("\n+------------------------------------------------------------------------+");
        System.out.println("| \t \t \t     ADD SUPPLIER       \t \t \t |");
        System.out.println("+------------------------------------------------------------------------+");

        while (true) {

            if (supplierCount < suppliers.length) {
                expandSupplierArray();                     // array full unama auto exapand wenna
            }

            System.out.print("\nSupplier ID : ");
            String id = input.next();

            // Check for duplicate ID
            boolean duplicate = false;

            for (int i = 0; i < supplierCount; i++) {
                if (suppliers[i][0] != null && suppliers[i][0].equals(id)) {
                    duplicate = true;
                    break;
                }
            }

            if (duplicate) {
                System.out.println("Already exists. Try another supplier ID!");
                continue;
            }

            System.out.print("Supplier Name : ");
            String name = input.next();

            // Add supplier to array
            suppliers[supplierCount][0] = id;
            suppliers[supplierCount][1] = name;
            supplierCount++;

            while (true) {
                System.out.print("\nAdded successfully! Do you want to add another supplier (Y/N)? ");
                String yesOrNo = input.next();

                if (yesOrNo.equalsIgnoreCase("Y")) {
                    addSuppliers();
                    break;
                }

                if (yesOrNo.equalsIgnoreCase("N")) {
                    supplierMainPage();
                    return;
                }
                System.out.println("Invalid input! Please enter 'Y' or 'N'.");
            }

        }
    }

    // Update Supplier Name method
    public static void updateSupplierName() {
        clearConsole();

        System.out.println("\n+------------------------------------------------------------------------+");
        System.out.println("| \t \t \t   UPDATE SUPPLIER NAME      \t \t \t |");
        System.out.println("+------------------------------------------------------------------------+");

        if (supplierCount == 0) {
            System.out.println("No suppliers found. Please add suppliers first.");
            System.out.println("\nPress Enter to continue...");
            input.nextLine();
            return;
        }

        while (true) {
            System.out.print("\nSupplier ID : ");
            String searchID = input.next();

            boolean found = false;

            for (int i = 0; i < supplierCount; i++) {
                if (suppliers[i][0] != null && suppliers[i][0].equals(searchID)) {
                    System.out.println("Supplier Name : " + suppliers[i][1]);

                    System.out.print("\nEnter the new supplier name : ");
                    String newName = input.next();

                    suppliers[i][1] = newName;
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Can't find supplier ID. Try again!");
                continue;
            }

            while (true) {
                System.out.print("Updated successfully! Do you want to update another supplier name (Y/N)? ");
                String yesOrNo = input.next();

                if (yesOrNo.equalsIgnoreCase("Y")) {
                    updateSupplierName();
                    return;
                }

                if (yesOrNo.equalsIgnoreCase("N")) {
                    supplierMainPage();
                    return;
                }
                System.out.println("Invalid input! Please enter 'Y' or 'N'.\n");
            }
        }
    }

    // View All Suppliers method
    public static void viewAllSuppliers() {
        clearConsole();

        System.out.println("\n+------------------------------------------------------------------------+");
        System.out.println("| \t \t \t   VIEW SUPPLIERS       \t \t \t |");
        System.out.println("+------------------------------------------------------------------------+");

        boolean hasSupplier = false;

        for (int i = 0; i < supplierCount; i++) {
            if (suppliers[i][0] != null && suppliers[i][1] != null) {
                hasSupplier = true;
                break;
            }
        }

        if (!hasSupplier) {
            System.out.println("\nNo suppliers found in the system. Firstly add Suppliers");
        } else {
            System.out.printf("%n+----------------------+--------------------------+%n");
            System.out.printf("| %-20s | %-24s |%n", "Supplier ID", "Supplier Name");
            System.out.printf("+----------------------+--------------------------+%n");

            for (int i = 0; i < supplierCount; i++) {
                if (suppliers[i][0] != null && suppliers[i][1] != null) {
                    System.out.printf("| %-20s | %-24s |%n", suppliers[i][0], suppliers[i][1]);
                }
            }
            System.out.printf("+----------------------+--------------------------+");
        }

        while (true) {
            System.out.print("\nDo you want to go to the supplier manage page (Y/N)? ");
            String yesOrNo = input.next();

            if (yesOrNo.equalsIgnoreCase("Y")) {
                supplierMainPage();
                return;
            }

            if (yesOrNo.equalsIgnoreCase("N")) {
                System.out.println(".-.-.- STAY THIS PAGE .-.-.-");
                return;
            }

            System.out.println("Invalid input! Please enter 'Y' or 'N'.");
        }
    }

    // suppliersla delete Method
    public static void deleteSupplier() {
        clearConsole();

        System.out.println("\n+------------------------------------------------------------------------+");
        System.out.println("| \t \t \t   DELETE SUPPLIER       \t \t \t |");
        System.out.println("+------------------------------------------------------------------------+");

        if (supplierCount == 0) {
            System.out.println("\nNo suppliers found. Please add suppliers first.");
            System.out.print("\nPress Enter to continue...");
            input.nextLine();
            return;
        }

        while (true) {
            System.out.print("\nSupplier ID : ");
            String deleteID = input.next();

            boolean found = false;

            for (int i = 0; i < supplierCount; i++) {

                if (suppliers[i][0] != null && suppliers[i][0].equals(deleteID)) {
                    for (int j = 0; j < itemCount; j++) {
                        if (items[j][1] != null && items[j][1].equals(deleteID)) {
                            for (int k = j; k < itemCount - 1; k++) {
                                items[k][0] = items[k + 1][0];
                                items[k][1] = items[k + 1][1];
                                items[k][2] = items[k + 1][2];
                                items[k][3] = items[k + 1][3];
                                items[k][4] = items[k + 1][4];
                                items[k][5] = items[k + 1][5];
                            }
                            items[itemCount - 1][0] = null;
                            items[itemCount - 1][1] = null;
                            items[itemCount - 1][2] = null;
                            items[itemCount - 1][3] = null;
                            items[itemCount - 1][4] = null;
                            items[itemCount - 1][5] = null;
                            itemCount--;
                            j--;
                        }
                    }


                    for (int j = i; j < supplierCount - 1; j++) {
                        suppliers[j][0] = suppliers[j + 1][0];
                        suppliers[j][1] = suppliers[j + 1][1];
                    }

                    suppliers[supplierCount - 1][0] = null;
                    suppliers[supplierCount - 1][1] = null;
                    supplierCount--;

                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Can't find supplier ID. Try again!");
            } else {
                while (true) {
                    System.out.print("Deleted successfully! Do you want to delete another supplier (Y/N)? ");
                    String yesOrNo = input.next();

                    if (yesOrNo.equalsIgnoreCase("Y")) {
                        deleteSupplier();
                        return;
                    }

                    if (yesOrNo.equalsIgnoreCase("N")) {
                        supplierMainPage();
                        return;
                    }
                    System.out.println("Invalid input! Please enter 'Y' or 'N'.\n");
                }
            }
        }
    }

    // Search Supplier method
    public static void searchSupplier() {
        clearConsole();

        System.out.println("\n+------------------------------------------------------------------------+");
        System.out.println("| \t \t \t   SEARCH SUPPLIER       \t \t \t |");
        System.out.println("+------------------------------------------------------------------------+");

        if (supplierCount == 0) {
            System.out.println("No suppliers found. Please add suppliers first.");
            System.out.print("\nPress Enter to continue...");
            input.nextLine();
            return;
        }

        while (true) {
            System.out.print("\nSupplier ID : ");
            String searchID = input.next();

            boolean found = false;

            for (int i = 0; i < supplierCount; i++) {

                if (suppliers[i][0] != null && suppliers[i][0].equals(searchID)) {
                    System.out.println("Supplier Name: " + suppliers[i][1]);
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Can't find supplier ID. Try again! " + searchID);
            }

            while (true) {
                System.out.print("\nDo you want to search another supplier (Y/N)? ");
                String yesOrNo = input.next();

                if (yesOrNo.equalsIgnoreCase("Y")) {
                    searchSupplier();
                    return;
                }

                if (yesOrNo.equalsIgnoreCase("N")) {
                    supplierMainPage();
                    return;
                }
                System.out.println("Invalid input! Please enter 'Y' or 'N'.");
            }

        }
    }

    // Credential Management method
    public static void credentialManage() {
        clearConsole();

        System.out.println("+------------------------------------------------------------------------------------+");
        System.out.println("|                                 CREDENTIAL MANAGE                                  |");
        System.out.println("+------------------------------------------------------------------------------------+");

        // Verify username
        while (true) {
            System.out.print("\nPlease enter the user name to verify it's you : ");
            String checkUsername = input.next();

            if (currentUsername.equals(checkUsername)) {
                System.out.println("Hey " + currentUsername);
                break;
            } else {
                System.out.println("Invalid username. Try again!");
            }
        }

        while (true) {
            System.out.print("Enter your current password : ");
            String currentPass = input.next();

            if (currentPassword.equals(currentPass)) {
                System.out.print("Enter your new password: ");
                String newPassword = input.next();

                currentPassword = newPassword;


                while (true) {
                    System.out.print("\nPassword changed successfully! Do you want to go to the home page (Y/N)? ");
                    String yesOrNo = input.next();

                    if (yesOrNo.equalsIgnoreCase("Y")) {
                        homePage();
                        return;
                    }

                    if (yesOrNo.equalsIgnoreCase("N")) {
                        System.out.println("Staying on this page...");
                        return;
                    }
                    System.out.println("Invalid input! Please enter 'Y' or 'N'.");
                }
            } else {
                System.out.println("Incorrect password. Try again!\n");
            }
        }
    }

    // Home Page method
    public static void homePage() {
        while (true) {
            clearConsole();

            System.out.println("+--------------------------------------------------------------------------------------------+");
            System.out.println("|                          WELCOME TO IJSE STOCK MANAGEMENT SYSTEM                           |");
            System.out.println("+--------------------------------------------------------------------------------------------+");

            System.out.println("\n[1] Change the Credentials \t\t[2] Supplier Manage ");
            System.out.println("[3] Stock Manage \t\t\t[4] Log out");
            System.out.println("[5] Exit the System");

            System.out.print("\nEnter an option to continue > ");
            String option = input.next();

            switch (option) {
                case "1":
                    credentialManage();
                    break;
                case "2":
                    supplierMainPage();
                    break;
                case "3":
                    stockManagementPage();
                    break;
                case "4":
                    System.out.println("Logging out...");
                    loginPage();
                    return;
                case "5":
                    exit();
                    break;
                default:
                    System.out.println("Invalid Option! Please choose between 1 - 5.");
                    System.out.print("\nPress Enter to continue...");
                    input.nextLine();
                    break;
            }
        }
    }

    // Login Page method
    public static void loginPage() {
        clearConsole();

        System.out.println("+--------------------------------------------------------------------------------------------+");
        System.out.println("|                                        LOGIN PAGE                                          |");
        System.out.println("+--------------------------------------------------------------------------------------------+");

        // Username verification
        while (true) {
            System.out.print("\nUser name : ");
            String inputUsername = input.next();

            if (currentUsername.equals(inputUsername)) {
                break;
            } else {
                System.out.println("User name is invalid. Please try again!");
            }
        }

        // Password verification
        while (true) {
            System.out.print("Password : ");
            String inputPassword = input.next();

            if (currentPassword.equals(inputPassword)) {
                break;
            } else {
                System.out.println("Password is invalid. Please try again!\n");
            }
        }

        homePage();
    }

    //Extit method
    public static void exit(){
        clearConsole();

        System.out.println("-----------------------------");
        System.out.println("(Program exited with code : 0)");
        System.out.print("Press return to continue ");
        input.nextLine();
        input.nextLine();
        input.close();
        System.exit(0);

    }

    // stock manage page method
    public static void stockManagementPage(){
        clearConsole();
        System.out.println("+------------------------------------------------------------------------------------+");
        System.out.println("|                                 STOCK MANAGEMENT                                   |");
        System.out.println("+------------------------------------------------------------------------------------+");

        System.out.println("\n[1] Manage Item Categories \t\t [2] Add Item");
        System.out.println("[3] Get Item Supplier Wise \t\t [4] View Items");
        System.out.println("[5] Rank Item Per Unit Price \t\t [6] Home Page\n");

        System.out.print("Enter an option to continue > ");
        String option = input.next();

        switch(option){
            case "1" :
                manageItemCategories();
                break;
            case "2" :
                addItem();
                break;
            case "3" :
                getItemSupplierWise();
                break;
            case "4" :
                viewItems();
                break;
            case "5" :
                rankItemsPerUnitPrice();
                break;
            case "6" :
                homePage();
                break;
            default :
                System.out.println("wrong input key try again...");
                break ;

        }
    }

    // management item methode
    public static void manageItemCategories(){
        clearConsole();
        System.out.println("+--------------------------------------------------------------------------------------------+");
        System.out.println("|                                   MANAGE ITEM CATEGORY                                     |");
        System.out.println("+--------------------------------------------------------------------------------------------+");

        System.out.print("\n[1] Add New Item Category \t\t [2] Delete Item Category\n");
        System.out.print("[3] Update Item Category \t\t [4] Stock Management\n");

        System.out.print("\nEnter an option to continue > ");
        String option = input.next();

        switch (option) {
            case "1" :
                addItemCategory();
                break;
            case "2" :
                deleteItemCategory();
                break;
            case "3" :
                updateItemCategories();
                break;
            case "4" :
                stockManagementPage();
                break;
            default:
                System.out.println("Invalid Option! Please choose between 1 - 5.");
                System.out.print("\nPress Enter to continue...");
                input.next();
                break;
        }
    }

    // expand categorys array method
    public static void expandCategoriesArray() {

        String[] newCategories = new String[itemCategories.length * 2];
        for (int i = 0; i < itemCategoriesCount; i++) {
            newCategories[i] = itemCategories[i];
        }
        itemCategories = newCategories;
    }

    // add item category method
    public static void addItemCategory(){
        clearConsole();

        System.out.println("+--------------------------------------------------------------------------------------------+");
        System.out.println("|                                     ADD ITEM CATEGORY                                      |");
        System.out.println("+--------------------------------------------------------------------------------------------+");

        while(true){
            if(itemCategoriesCount >= itemCategories.length){
                expandCategoriesArray();
            }
            System.out.print("\nEnter the new item category : ");
            String itemCategory = input.next();

            if (itemCategory.isEmpty()) {
                System.out.print("Category cannot be empty. Please try again.\n");
                continue;
            }

            itemCategories[itemCategoriesCount] = itemCategory;
            itemCategoriesCount++;

            while (true) {
                System.out.print("Added successfully! Do you want to add another category (Y/N)? ");
                String yesOrNo = input.next();

                if (yesOrNo.equalsIgnoreCase("Y")) {
                    addItemCategory();
                    return;
                }

                if (yesOrNo.equalsIgnoreCase("N")) {
                    manageItemCategories();
                    return;
                }
                System.out.println("Invalid input! Please enter 'Y' or 'N'.");
            }
        }
    }

    // delete item category methode
    public static void deleteItemCategory(){
        clearConsole();

        System.out.println("+--------------------------------------------------------------------------------------------+");
        System.out.println("|                                   DELETE ITEM CATEGORY                                     |");
        System.out.println("+--------------------------------------------------------------------------------------------+");

        if(itemCategoriesCount == 0){
            System.out.println("\nNo item category found. Please add item categories first.");
            System.out.println("Press Enter to continue...");
            input.nextLine();
            return;
        }
        while(true){
            System.out.print("\nEnter delete item category : ");
            String deletecategory = input.next();

            boolean found = false;

            for(int i = 0; i < itemCategoriesCount; i++){
                if(itemCategories[i] != null && itemCategories[i].equals(deletecategory)){

                    for(int j = i; j < itemCategoriesCount - 1 ; j++){
                        itemCategories[j] = itemCategories[j + 1];

                    }

                    itemCategories[itemCategoriesCount - 1] = null;
                    itemCategoriesCount--;

                    found = true;
                    break;
                }
            }
            if(!found){
                System.out.println("Can't find item category. Try again.");

            }else{
                while (true) {
                    System.out.print("Deleted successfully! Do you want to delete another category (Y/N)? ");
                    String yesOrNo = input.next();

                    if (yesOrNo.equalsIgnoreCase("Y")) {
                        deleteItemCategory();
                        return;
                    }

                    if (yesOrNo.equalsIgnoreCase("N")) {
                        manageItemCategories();
                        return;
                    }
                    System.out.println("Invalid input! Please enter 'Y' or 'N'.\n");
                }
            }
        }
    }

    // update item category method
    public static void updateItemCategories(){
        clearConsole();

        System.out.println("+--------------------------------------------------------------------------------------------+");
        System.out.println("|                                   UPDATE ITEM CATEGORY                                     |");
        System.out.println("+--------------------------------------------------------------------------------------------+");

        if (itemCategoriesCount == 0) {
            System.out.println("\nNo item category found. Please add item categories first.");
            input.next();

            System.out.println("Press Enter to continue...");
            input.next();

            addItemCategory();
            return;
        }



        while(true){
            System.err.print("Item Category Name : ");
            String searchItem = input.next();

            boolean found = false ;

            for(int i = 0; i < itemCategoriesCount; i++){

                if(itemCategories[i] != null && itemCategories[i].equals(searchItem)){

                    System.out.print("\nEnter the new item name : ");
                    String newItemName = input.next();

                    itemCategories[i] = newItemName;
                    System.out.print("\nUpdate Successfully! ");
                    found = true;
                    break;

                }
            }

            if(!found){
                System.out.println("\nCan't find item category name. Try again!");
                continue;
            }
            while (true) {
                System.out.print("Do you want to update any item category name (Y/N)? ");
                String yesOrNo = input.next();

                if (yesOrNo.equalsIgnoreCase("Y")) {
                    updateItemCategories();
                    return;
                }

                if (yesOrNo.equalsIgnoreCase("N")) {
                    manageItemCategories();
                    return;
                }
                System.out.println("Invalid input! Please enter 'Y' or 'N'.\n");
            }
        }
    }

    // expand item array method 
    public static void expandItemsArrays() {

        String[][] newItems = new String[items.length + 1][6];

        for (int i = 0; i < items.length; i++) {
            for (int j = 0; j < 6; j++) {
                newItems[i][j] = items[i][j];
            }
        }

        items = newItems;
    }

    // add item method
    public static void addItem(){
        clearConsole();

        System.out.println("+--------------------------------------------------------------------------------------------+");
        System.out.println("|                                          ADD ITEM                                          |");
        System.out.println("+--------------------------------------------------------------------------------------------+");

        if(itemCategoriesCount == 0){
            while (true) {
                System.out.print("OOPS! It seems that you don't have any item category in the system.");
                System.out.print("Do you want to add a new item category? (Y/N): ");
                String yesOrNo = input.next();

                if (yesOrNo.equalsIgnoreCase("Y")) {
                    addItemCategory();
                    return;
                }

                if (yesOrNo.equalsIgnoreCase("N")) {
                    stockManagementPage();
                    return;
                }
                System.out.println("Invalid input! Please enter 'Y' or 'N'.\n");
            }
        }else{
            if(supplierCount == 0){
                while (true) {
                    System.out.print("OOPS! It seems that you don't have any supplier in the system. ");
                    System.out.print("Do you want to add a new supplier? (Y/N): ");
                    String yesOrNo = input.next();

                    if (yesOrNo.equalsIgnoreCase("Y")) {
                        addSuppliers();
                        return;
                    }

                    if (yesOrNo.equalsIgnoreCase("N")) {
                        stockManagementPage();
                        return;
                    }
                    System.out.println("Invalid input! Please enter 'Y' or 'N'.\n");
                }
            }
        }
        while(true){
            if(itemCount >= items.length){
                expandItemsArrays();

            }
            System.out.print("\nItem Code : ");
            String itemCode = input.next();

            boolean duplicate = false;

            for (int i = 0; i < itemCount; i++) {
                if (items[i][0] != null && items[i][0].equals(itemCode)) {
                    duplicate = true;
                    break;
                }
            }

            if (duplicate) {
                System.out.println("Already exists. Try another Item Code!");
                continue;
            }
            System.out.printf("%nSupplier List : ");
            System.out.printf("%n+--------+--------------------+--------------------+%n");
            System.out.printf("| %-6s | %-18s | %-18s |%n", "#","SUPPLIER ID","SUPPLIER NAME");
            System.out.printf("+--------+--------------------+--------------------+%n");
            for (int i = 0; i < supplierCount; i++) {
                System.out.printf("| %-6d | %-18s | %-18s |%n", (i + 1), suppliers[i][0], suppliers[i][1]);
            }
            System.out.printf("+--------+--------------------+--------------------+%n");

            System.out.print("\nEnter the Supplier Number : ");
            int supplierNumber = input.nextInt();

            String selectedSupplierID = suppliers[supplierNumber - 1][0];

            System.out.printf("%nItem Categories : ");
            System.out.printf("%n+--------+---------------------+%n");
            System.out.printf("| %-6s | %-18s  |%n","#","CATERGORY NAME");
            System.out.printf("+--------+---------------------+%n");

            for(int i = 0; i < itemCategoriesCount; i++){
                System.out.printf("| %-6d | %-18s  |\n", (i + 1), itemCategories[i]);
            }
            System.out.printf("+--------+---------------------+%n");

            System.out.print("\nEnter the Category Number > ");
            int categoryNumber = input.nextInt();
            input.nextLine();

            String selectedCategory = itemCategories[categoryNumber - 1];

            System.out.print("\nDescription : ");
            String description = input.nextLine();

            System.out.print("Unit price : ");
            String unitPrice = input.next();

            System.out.print("Qty on hand : ");
            String quantity = input.next();

            items[itemCount][0] = itemCode;
            items[itemCount][1] = selectedSupplierID;
            items[itemCount][2] = selectedCategory;
            items[itemCount][3] = description;
            items[itemCount][4] = unitPrice;
            items[itemCount][5] = quantity;

            itemCount++;

            while (true) {
                System.out.print("Added successfully! Do you want to add another item (Y/N)? ");
                String yesOrNo = input.next();

                if (yesOrNo.equalsIgnoreCase("Y")) {
                    addItem();
                    return;
                }

                if (yesOrNo.equalsIgnoreCase("N")) {
                    stockManagementPage();
                    return;
                }
                System.out.println("Invalid input! Please enter 'Y' or 'N'.\n");
            }
        }
    }

    // search supplier method(all items)
    public static void getItemSupplierWise(){
        clearConsole();

        System.out.println("\n+------------------------------------------------------------------------+");
        System.out.println("| \t \t \t  SEARCH ITEM SUPPLIER WISE     \t \t |");
        System.out.println("+------------------------------------------------------------------------+");

        if (supplierCount == 0) {
            System.out.println("\nNo suppliers found. Please add suppliers first.");
            System.out.print("\nPress Enter to continue...");
            input.next();
            return;
        }

        while (true) {
            System.out.print("\nEnter Supplier ID : ");
            String enterSearchID = input.next();

            boolean found = false;
            String supplierName = "";

            for (int i = 0; i < supplierCount; i++) {

                if (suppliers[i][0] != null && suppliers[i][0].equals(enterSearchID)) {
                    supplierName = suppliers[i][1];

                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Can't find supplier ID. Try again! " + enterSearchID);
            }

            System.out.print("Supplier Name : " + supplierName);
            System.out.println();
            System.out.printf("%n+------------+---------------+------------------+------------------+----------------+%n");
            System.out.printf("| %-10s | %-13s | %-16s | %-16s | %-14s |%n",
                    "ITEM CODE", "DESCRIPTION", "UNIT PRICE", "QTY ON HAND", "CATEGORY");
            System.out.printf("+------------+---------------+------------------+------------------+----------------+%n");

            boolean hasItems = false;

            for (int i = 0; i < itemCount; i++) {

                if (items[i][1] != null && items[i][1].equals(enterSearchID)) {

                    System.out.printf("| %-10s | %-13s | %-16s | %-16s | %-14s |%n",
                            items[i][0], items[i][3], items[i][4], items[i][5], items[i][2]);

                    hasItems = true;
                }
            }

            System.out.printf("+------------+---------------+------------------+------------------+----------------+%n");

            while (true) {
                System.out.print("\nDo you want to search another supplier (Y/N)? ");
                String yesOrNo = input.next();

                if (yesOrNo.equalsIgnoreCase("Y")) {
                    getItemSupplierWise();
                    return;
                }

                if (yesOrNo.equalsIgnoreCase("N")) {
                    stockManagementPage();
                    return;
                }
                System.out.println("Invalid input! Please enter 'Y' or 'N'.");
            }
        }
    }

    //view item method
    public static void viewItems() {
        clearConsole();

        System.out.println("\n+------------------------------------------------------------------------+");
        System.out.println("| \t \t \t \t VIEW ITEMS    \t \t \t \t |");
        System.out.println("+------------------------------------------------------------------------+");

        if (supplierCount == 0) {
            System.out.println("\nNo suppliers found. Please add suppliers first.");
            input.nextLine();
            System.out.print("\nPress Enter to continue...");
            input.nextLine();
            addSuppliers();
            return;
        }

        for (int i = 0; i < itemCategoriesCount; i++) {
            String currentCategories = itemCategories[i];
            System.out.println("\n" + currentCategories.toUpperCase());

            System.out.printf("%n+------------+------------------+------------------+------------------+------------------+%n");
            System.out.printf("| %-10s | %-16s | %-16s | %-16s | %-16s |%n", "SID", "CODE", "DESC", "PRICE", "QTY");
            System.out.printf("+------------+------------------+------------------+------------------+------------------+%n");

            boolean hasItemsInCategory = false;

            for (int j = 0; j < itemCount; j++) {
                if (items[j][2] != null && items[j][2].equalsIgnoreCase(currentCategories)) {

                    boolean supplierExists = false;
                    String supplierId = "";

                    for (int k = 0; k < supplierCount; k++) {
                        if (suppliers[k][0] != null && suppliers[k][0].equals(items[j][1])) {
                            supplierExists = true;
                            supplierId = suppliers[k][0];
                            break;
                        }
                    }

                    if (supplierExists) {
                        System.out.printf("| %-10s | %-16s | %-16s | %-16s | %-16s |%n",
                                supplierId, items[j][0], items[j][3], items[j][4], items[j][5]);
                        hasItemsInCategory = true;
                    }
                }
            }

            System.out.printf("+------------+------------------+------------------+------------------+------------------+%n");
        }

        while (true) {
            System.out.print("\nDo you want to go stock manage page (Y/N)? ");
            String yesOrNo = input.next();

            if (yesOrNo.equalsIgnoreCase("Y")) {
                stockManagementPage();
                return;
            }

            if (yesOrNo.equalsIgnoreCase("N")) {
                System.out.println(".-.-.- STAY THIS PAGE .-.-.-");
                return;
            }

            System.out.println("Invalid input! Please enter 'Y' or 'N'.");
        }
    }


    // rank item & sort methode
    public static void rankItemsPerUnitPrice(){
        clearConsole();

        System.out.println("+--------------------------------------------------------------------------------------------+");
        System.out.println("|                                    RANKED UNIT PRICE                                       |");
        System.out.println("+--------------------------------------------------------------------------------------------+");

        if (itemCount == 0) {
            System.out.println("No items found. Please add items first.");
            System.out.print("Press Enter to continue...");
            input.next();
            addItem();;
        }
        String[][] sortedItems = new String[itemCount][6];
        for(int i = 0; i < itemCount; i++){
            for(int j = 0; j < 6; j++){
                sortedItems[i][j] = items[i][j];
            }
        }
        for(int i = 0; i < itemCount; i++){
            for(int j = 0; j < itemCount - i - 1; j++){
                double price1 = Double.parseDouble(sortedItems[j][4]);
                double price2 = Double.parseDouble(sortedItems[j + 1][4]);  // bubble sort

                if(price1 > price2){
                    String [] temp = sortedItems[j];
                    sortedItems[j] = sortedItems[j + 1];
                    sortedItems[j + 1] = temp;
                }
            }
        }

        System.out.printf("%n+-----------------+-----------------+-----------------+-----------------+-----------------+-----------------+%n");
        System.out.printf("| %-15s | %-15s | %-15s | %-15s | %-15s | %-15s |%n", "SID", "CODE", "DESC", "PRICE", "QTY " , "CAT" );
        System.out.printf("+-----------------+-----------------+-----------------+-----------------+-----------------+-----------------+%n");

        for (int i = 0; i < itemCount; i++) {

            String supplierID = "";
            for (int s = 0; s < supplierCount; s++) {
                if (suppliers[s][0] != null && suppliers[s][0].equals(sortedItems[i][1])) {
                    supplierID = suppliers[s][0];
                    break;
                }
            }

            System.out.printf("| %-15s | %-15s | %-15s | %-15s | %-15s | %-15s |%n",
                    supplierID,sortedItems[i][0], sortedItems[i][3], sortedItems[i][4], sortedItems[i][5],sortedItems[i][2]);
        }

        System.out.printf("+-----------------+-----------------+-----------------+-----------------+-----------------+-----------------+%n");

        while (true) {
            System.out.print("\nDo you want to go stock manage page (Y/N)? ");
            String yesOrNo = input.next();

            if (yesOrNo.equalsIgnoreCase("Y")) {
                stockManagementPage();
                return;
            }

            if (yesOrNo.equalsIgnoreCase("N")) {
                System.out.println(".-.-.- Stay this page .-.-.-");
                return;
            }
            System.out.println("Invalid input! Please enter Y or N.");
        }
    }

    public static void main(String[] args) {
        clearConsole();
        loginPage();
    }
}