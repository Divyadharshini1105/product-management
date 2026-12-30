import java.util.Arrays;
import java.util.List;

public class ProductService {

    public static void main(String[] args) {

        List<String> products = Arrays.asList(
                "Laptop",
                "Mobile",
                "Headphones",
                "Keyboard"
        );

        System.out.println("Product List:");

        for (String product : products) {
            System.out.println(product);
        }
    }
}