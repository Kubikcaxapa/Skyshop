package org.skypro.skyshop;

import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.Product;

public class App {
    public static void main(String[] args) {
        ProductBasket basket = new ProductBasket();
        basket.addProduct(new Product("Хлеб", 50));
        basket.addProduct(new Product("Молоко", 80));
        basket.addProduct(new Product("Яйца", 90));
        basket.addProduct(new Product("Сыр", 300));
        basket.addProduct(new Product("Чай", 200));
        basket.addProduct(new Product("Торт", 999)); // тест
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
