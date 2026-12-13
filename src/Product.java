public class Product {

    private int id;
    private String name;
    private int quantity;
    private double price;
    private String category;

    Product(int id, String name, int quantity, double price, String category)
    {
        this.id=id;
        this.name=name;
        this.quantity=quantity;
        this.price=price;
        this.category=category;
    }

    int getId()
    {
        return this.id;
    }

    String getName()
    {
        return this.name;
    }

    void setName(String name)
    {
        this.name=name;
    }


    int getQuantity()
    {
        return this.quantity;
    }

    void setQuantity(int quantity)
    {
        this.quantity=quantity;
    }

    double getPrice()
    {
        return this.price;
    }

    void setPrice(double price)
    {
        this.price=price;
    }

    String getCategory()
    {
        return this.category;
    }

    void setCategory(String category)
    {
        this.category=category;
    }

    public void afisareInformatii()
    {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price: " + price);
        System.out.println("Category: " + category);

    }

    @Override
    public String toString()
    {
        return "ID: " + id + " | Name: " + name + " | Price: " + price + " | Quantity: " + quantity;
    }


}
