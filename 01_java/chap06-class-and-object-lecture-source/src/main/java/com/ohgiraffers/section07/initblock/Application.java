package com.ohgiraffers.section07.initblock;

public class Application {
    public static void main(String[] args) {
        Product product = new Product();
        System.out.println(product.getInformation());

        System.out.println(" ========================== ");
        Product p2 = new Product(3000);
        System.out.println(p2.getInformation());
    }
}
