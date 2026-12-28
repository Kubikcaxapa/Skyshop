package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

public class ProductBasket {
    private Product[] products = new Product[5];

    public void addProduct(Product product) {
        for (int i = 0; i < products.length; i++) {
            if (products[i] == null) {
                products[i] = product;
                return;
            }
        }
        System.out.println("Невозможно добавить продукт");
    }

    public int getTotalPrice() {
        int total = 0;
        for (int i = 0; i < products.length; i++) {
            if (products[i] != null) {
                total = products[i].getPrice() + total;
            }
        }
        return total;
    }

    public void printBasket() {
        int total = 0;
        int count = 0;
        for (Product i : products) {
            if (i != null) {
                System.out.println(i.getName() + ":" + i.getPrice());
                total = total + i.getPrice();
                count++;
            }
        }
        if (count == 0) {
            System.out.println("В корзине пусто");
        } else {
            System.out.println("Итого: " + total);
        }
    }

    public boolean containsProduct(String name) {
        for (Product i : products) {
            if (i != null && i.getName().equals(name)) return true;
        }
        return false;
    }

    public void clear() {
        for (int i = 0; i < products.length; i++) {
            products[i] = null;
        }
    }
}