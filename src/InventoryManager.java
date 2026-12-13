import java.lang.reflect.Array;
import java.util.ArrayList;

public class InventoryManager {

    private ArrayList<Product> produse;

    public InventoryManager()
    {
        produse =new ArrayList<>();
    }

    public void addProduct(Product produs)
    {
        produse.add(produs);
    }

    public void displayAllProducts(ArrayList produse)
    {
        System.out.println(produse);
    }


}
