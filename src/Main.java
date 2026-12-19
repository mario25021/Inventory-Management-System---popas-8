import java.util.Scanner;


public class Main{

    static Scanner scanner=new Scanner(System.in);

    public static void main(String[] args)
    {

        InventoryManager inventory = new InventoryManager();
        int alegere=-1;


        int continua=1;
        while(continua==1) {
            afisare();
            int incorect=1;

            while(incorect==1)
                try {
                    String alegere1 = scanner.nextLine();
                    alegere = Integer.parseInt(alegere1);
                    incorect=0;
                }catch (NumberFormatException e) {
                    System.out.println("Cant type a letter");
                    System.out.println("Choose an option:");
                }

            switch (alegere)
            {
                case 1-> addProduct(inventory);
                case 2 -> inventory.displayAllProducts();
                case 3 -> {
                    int searchId=readInt("Enter product Id: ");
                    Product found = inventory.findProductById(searchId);
                    if(found!=null)
                    {
                        System.out.println("Found: " + found);
                    }
                    else
                    {
                        System.out.println("Product not found");
                    }
                }



                case 4->{
                    int searchid=readInt("The ID of the product you want to update: ");
                    Product found = inventory.findProductById(searchid);
                    if(found!=null)
                    {
                        int choise=readInt("what do you wanna change?(1 - name; 2 - quantity; 3 - price; 4 - category; 5 - all)");
                        switch (choise)
                        {
                            case 1->{
                                String newName=readNonEmptyString("The new name of the product will be: ");
                                found.setName(newName);
                            }
                            case 2->{
                                int newQuantity=readNonNegativeInt("The new quantity of the product will be: ");
                                found.setQuantity(newQuantity);
                            }
                            case 3->{
                                double newPrice=readNonNegativeDouble("The new price of the product will be: ");
                                found.setPrice(newPrice);
                            }
                            case 4->{
                                String newCategory=readNonEmptyString("The new category of the product will be: ");
                                found.setCategory(newCategory);
                            }
                            case 5->{
                                String newName=readNonEmptyString("The new name of the product will be: ");
                                found.setName(newName);

                                int newQuantity=readNonNegativeInt("The new quantity of the product will be: ");
                                found.setQuantity(newQuantity);

                                double newPrice=readNonNegativeDouble("The new price of the product will be: ");
                                found.setPrice(newPrice);

                                String newCategory=readNonEmptyString("The new category of the product will be: ");
                                found.setCategory(newCategory);
                            }
                            default -> System.out.println("Invalid choice");

                        }

                    }
                    else
                    {
                        System.out.println("Product not found");
                    }

                }

                case 5 ->{
                    int searchId=readInt("Type the ID of the product you want to remove from the list: ");

                    if(inventory.deleteProductById(searchId))
                    {
                        System.out.println("Product removed");
                    }
                    else {
                        System.out.println("Product was not found");
                    }

                }
                case 6->{
                    boolean maiDeparte= inventory.saveToFile("Products.txt");
                    if(maiDeparte)
                    {

                        System.out.println("Changes are saved");
                    }
                    else
                    {
                        System.out.println("Failed to save file");
                    }
                }

                case 7 -> continua=0;
                default -> System.out.println("not a valid option");
            }

        }
        System.out.println("Goodbye!");
    }

    static void afisare()
    {
        System.out.print("========= INVENTORY MANAGER =========\n" +
                "\n" +
                "1. Add product\n" +
                "2. Display all products\n" +
                "3. Search product by ID\n" +
                "4. Update product\n" +
                "5. Delete product\n" +
                "6. Save inventory\n" +
                "7. Exit\n" +
                "\n" +
                "Choose an option:");
    }

    public static void addProduct(InventoryManager inventory) {
        int id = 0;
        while (true) {
            System.out.print("Product ID: ");
            try {
                id = Integer.parseInt(scanner.nextLine().trim());
                if (id <= 0) {
                    System.out.println("ID must be greater than 0.");
                    continue;
                }
                if (inventory.findProductById(id) != null) {
                    System.out.println("This ID already exists. Enter a different ID.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid ID. Please enter a valid number.");
            }
        }

        String name = readNonEmptyString("Product name: ");
        int quantity = readNonNegativeInt("Quantity: ");
        double price = readNonNegativeDouble("Price: ");
        String category = readNonEmptyString("Category: ");

        Product produs = new Product(id, name, quantity, price, category);
        inventory.addProduct(produs);
        System.out.println("Product added successfully.");
    }

    static int readInt(String prompt)
    {
        while(true)
        {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }

    static double readDouble(String prompt)
    {
        while(true)
        {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
                if (Double.isNaN(value) || Double.isInfinite(value)) {
                    System.out.println("Invalid number. Please try again.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }

    static String readNonEmptyString(String prompt)
    {
        while(true)
        {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (value.isEmpty()) {
                System.out.println("This field cannot be empty.");
                continue;
            }
            return value;
        }
    }

    static int readNonNegativeInt(String prompt)
    {
        while(true)
        {
            int value = readInt(prompt);
            if (value < 0) {
                System.out.println("Value cannot be negative.");
                continue;
            }
            return value;
        }
    }

    static double readNonNegativeDouble(String prompt)
    {
        while(true)
        {
            double value = readDouble(prompt);
            if (value < 0) {
                System.out.println("Value cannot be negative.");
                continue;
            }
            return value;
        }
    }



}
