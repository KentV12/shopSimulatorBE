package kentv.shopSimulatorBE.Controller;

import kentv.shopSimulatorBE.Model.Product;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductController {

    @GetMapping("/products")
    public List<Product> getProducts() {
        return List.of(
                new Product(
                        "Kettle-Cooked Sea Salt Chips",
                        3.49,
                        "Snacks & Treats",
                        "Crisp small-batch golden kettle chips",
                        "/images/products/kettle-chips.jpg"
                ),
                new Product(
                        "Belgian 70% Dark Chocolate Bar",
                        4.99,
                        "Snacks & Treats",
                        "Smooth single-origin dark cocoa",
                        "/images/products/dark-chocolate.jpg"
                ),
                new Product(
                        "Aged Sharp Cheddar Cheese",
                        6.49,
                        "Dairy & Refrigerated",
                        "12-month aged farmhouse block",
                        "/images/products/aged-cheddar.jpg"
                ),
                new Product(
                        "Organic Vanilla Greek Yogurt",
                        4.29,
                        "Dairy & Refrigerated",
                        "Thick strained yogurt with vanilla bean",
                        "/images/products/greek-yogurt.jpg"
                ),
                new Product(
                        "Grass-Fed Cultured Butter",
                        5.49,
                        "Dairy & Refrigerated",
                        "Rich European-style salted butter",
                        "/images/products/cultured-butter.jpg"
                ),
                new Product(
                        "Organic Honeycrisp Apples",
                        4.99,
                        "Fresh Produce",
                        "Sweet & crisp orchard-picked apples (3 lb)",
                        "/images/products/honeycrisp-apples.jpg"
                ),
                new Product(
                        "Small-Batch Cold Brew Coffee",
                        5.29,
                        "Beverages",
                        "18-hour steeped smooth dark roast",
                        "/images/products/cold-brew.jpg"
                ),
                new Product(
                        "Artisan Country Sourdough Loaf",
                        6.29,
                        "Artisan Bakery",
                        "Naturally leavened hearth-baked boule",
                        "/images/products/sourdough-loaf.jpg"
                )
        );
    }

}
