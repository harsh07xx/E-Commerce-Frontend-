package com.eshop.service;

import com.eshop.model.Product;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    /** Neutral woven-pattern placeholder, one per category accent color. */
    private static String placeholder(String hex) {
        String svg = "<svg xmlns='http://www.w3.org/2000/svg' width='500' height='500'>"
                + "<defs><pattern id='w' width='14' height='14' patternUnits='userSpaceOnUse'>"
                + "<rect width='14' height='14' fill='%23E2D9C7'/>"
                + "<path d='M0 0L14 14M14 0L0 14' stroke='" + hex + "' stroke-width='1.4'/>"
                + "</pattern></defs><rect width='500' height='500' fill='url(%23w)'/></svg>";
        return "data:image/svg+xml;utf8," + svg.replace(" ", "%20").replace("#", "%23");
    }

    private final List<Product> products = List.of(
            new Product(1, "Gooseneck Pour-Over Kettle", "Kitchen", 2400, 4, placeholder("%23C1502B"), "Matte black steel, a thin steady spout."),
            new Product(2, "Waxed Canvas Tote", "Textile", 1850, 11, placeholder("%235C6B53"), "Stiffens with age, softens with use."),
            new Product(3, "Brass Figure Table Lamp", "Light", 4200, 2, placeholder("%23C1A24A"), "Cast by hand, one figure per lamp."),
            new Product(4, "Fountain Pen, No.3", "Stationery", 1290, 8, placeholder("%234A443B"), "Fine nib, gold trim, refillable."),
            new Product(5, "Linen Napkin Set", "Textile", 980, 16, placeholder("%235C6B53"), "Stonewashed slate linen, two to a set."),
            new Product(6, "Hand-Painted Ceramic Bowls", "Kitchen", 1650, 9, placeholder("%23C1502B"), "Set of four, no two glazed alike."),
            new Product(7, "Wire Mesh Storage Tray", "Stationery", 620, 14, placeholder("%234A443B"), "Stamped steel, stacks two high."),
            new Product(8, "Woven Bamboo Pendant Shade", "Light", 3100, 1, placeholder("%23C1A24A"), "Hand-latticed, casts a moving light.")
    );

    private static final List<String> CATEGORIES = List.of("All", "Kitchen", "Textile", "Light", "Stationery");

    public List<Product> findAll(String search, String category) {
        String q = search == null ? "" : search.trim().toLowerCase();
        String cat = category == null ? "All" : category;

        return products.stream()
                .filter(p -> p.getName().toLowerCase().contains(q))
                .filter(p -> cat.equals("All") || p.getCategory().equals(cat))
                .toList();
    }

    public Optional<Product> findById(long id) {
        return products.stream().filter(p -> p.getId() == id).findFirst();
    }

    public List<String> getCategories() {
        return CATEGORIES;
    }
}
