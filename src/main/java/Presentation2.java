import dao.IDao;
import entities.Product;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import util.HibernateConfig;

public class Presentation2 {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class);
        IDao<Product> productDao = context.getBean(IDao.class);

        Product p = new Product("Laptop", 1200.0);
        if (productDao.create(p)) {
            System.out.println("Product saved successfully: " + p);
        } else {
            System.out.println("Failed to save product");
        }

        System.out.println("List of products:");
        for (Product prod : productDao.findAll()) {
            System.out.println(prod);
        }
    }
}
