import java.util.Scanner;

public class Main{

    static Scanner scanner=new Scanner(System.in);

    public static void main(String[] args)
    {

        InventoryManager inventory = new InventoryManager();
        int alegere=-1;

        //Product product=new Product(101,"Laptop",15,2499.99,"Electronics");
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

    public static void addProduct(InventoryManager inventory)
    {
        boolean test=false;

        System.out.print("product Id: ");
        int id = Integer.parseInt(scanner.nextLine().trim());

        /*
        while(test==false) {
            System.out.print("Product name: ");
            String name = scanner.nextLine();
            if (name.trim().isEmpty()) {
                System.out.println("nu merge");
            }
            test=true;
        }*/


        System.out.print("Product name: ");
        String name = scanner.nextLine();

        System.out.print("Quantity: ");
        int quantity = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Price: ");
        double price = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));

        System.out.print("Category: ");
        String category = scanner.nextLine();

        Product produs = new Product(id, name, quantity, price, category);
        inventory.addProduct(produs);
    }


}