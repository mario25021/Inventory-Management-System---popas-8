import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class InventoryManager {

    private ArrayList<Product> produse;

    public InventoryManager() {
        produse = new ArrayList<>();
    }

    public void addProduct(Product produs) {
        produse.add(produs);
    }

    public void displayAllProducts() {
        if (produse.isEmpty()) {
            System.out.println("no products in inventory");
            return;
        }
        for (Product produs : produse) {
            System.out.println(produs);
        }
    }

    public Product findProductById(int id) {

        for (Product produs : produse) {
            if (produs.getId() == id)
                return produs;
        }
        return null;
    }

    public Product updateProduct(int id)
    {

        for(Product produs : produse)
        {
            if(produs.getId() == id)
                return produs;
        }
        return null;


    }

    public boolean deleteProductById(int id)
    {
        Product found = findProductById(id);
        if(found != null)
        {
            produse.remove(found);
            return true;
        }
        else{
        return false;
        }
    }

    public boolean saveToFile(String filename)
    {
        try(FileWriter fileWriter = new FileWriter(filename)) {
            for (Product p : produse) {
                String linie = "ID= " + p.getId() + " | " + "Name: " + p.getName() + " | " + "Price= " + p.getPrice() + " | " + "Category= " + p.getCategory()+"\n";

                fileWriter.write(linie);
            }
            return true;

        }catch(IOException e){
            return false;
        }
    }






}
