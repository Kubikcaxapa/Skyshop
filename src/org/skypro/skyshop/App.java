package org.skypro.skyshop;

import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.SimpleProduct;

public class App {
    public static void main(String[] args) {
        ProductBasket basket = new ProductBasket();
        basket.addProduct(new SimpleProduct("Хлеб", 50));
        basket.addProduct(new DiscountedProduct("Молоко", 100, 20));
        basket.addProduct(new SimpleProduct("Яйца", 90));
        basket.addProduct(new DiscountedProduct("Сыр", 300, 10));
        basket.addProduct(new FixPriceProduct("Чай"));
        basket.addProduct(new SimpleProduct("Торт", 999)); // тест
        basket.printBasket();
        System.out.println(basket.getTotalPrice());
        System.out.println(basket.containsProduct("Молоко"));
        System.out.println(basket.containsProduct("Печенья"));
        basket.clear();
        basket.printBasket();
        System.out.println(basket.getTotalPrice());
        System.out.println(basket.containsProduct("Хлеб"));
    }
}
