import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.io.FileWriter;

public class Main{

    static Scanner scanner=new Scanner(System.in);

    public static void main(String[] args)
    {
        /*
        try(FileWriter filewriter= new FileWriter("text.txt"))
        {

        }
        catch(java.io.IOException e){
            System.out.println("Could not write file");
        }*/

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
                case 3 -> {
                    System.out.println("Enter product Id: ");
                    int searchId=Integer.parseInt(scanner.nextLine().trim());
                    Product found = inventory.findProductById(searchId);
                    if(found!=null)
                    {
                        System.out.println("found" + found);
                    }
                    else
                    {
                        System.out.println("Product not found");
                    }
                }



                case 4->{
                    System.out.println("The ID of the product you want to update: ");
                    int searchid=Integer.parseInt(scanner.nextLine().trim());
                    Product found = inventory.findProductById(searchid);
                    if(found!=null)
                    {
                        System.out.println("what do you wanna change?(1 - name; 2 - quantity; 3 - price; 4 - category; 5 - all)");
                        int choise=Integer.parseInt(scanner.nextLine().trim());
                        switch (choise)
                        {
                            case 1->{
                                System.out.print("The new name of the product will be: ");
                                String newThing=scanner.nextLine();
                                found.setName(newThing);
                            }
                            case 2->{
                                System.out.print("The new quantity of the product will be: ");
                                int newThing=Integer.parseInt(scanner.nextLine().trim());
                                found.setPrice(newThing);
                            }
                            case 3->{
                                System.out.print("The new price of the product will be: ");
                                double newThing=Double.parseDouble(scanner.nextLine().trim());
                                found.setPrice(newThing);
                            }
                            case 4->{
                                System.out.print("The new category of the product will be: ");
                                String newThing=scanner.nextLine();
                                found.setCategory(newThing);
                            }
                            case 5->{
                                System.out.print("The new name of the product will be: ");
                                String newThing=scanner.nextLine();
                                found.setName(newThing);

                                System.out.print("The new quantity of the product will be: ");
                                int newThing1=Integer.parseInt(scanner.nextLine().trim());
                                found.setPrice(newThing1);

                                System.out.print("The new price of the product will be: ");
                                double newThing2=Double.parseDouble(scanner.nextLine().trim());
                                found.setPrice(newThing2);

                                System.out.print("The new category of the product will be: ");
                                String newThing3=scanner.nextLine();
                                found.setCategory(newThing3);
                            }
                        }

                    }
                    else
                    {
                        System.out.println("Product not found");
                    }

                }

                case 5 ->{
                    System.out.print("Type the ID of the product you want to remove from the list:");
                    int searchId=Integer.parseInt(scanner.nextLine().trim());

                    if(inventory.deleteProductById(searchId))
                    {
                        System.out.println("Product removed");
                    }
                    else {
                        System.out.println("Product was not found");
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