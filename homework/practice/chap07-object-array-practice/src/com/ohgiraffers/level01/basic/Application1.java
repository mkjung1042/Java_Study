package com.ohgiraffers.level01.basic;

public class Application1 {
    public static void main(String[] args) {
        Product[] p = new Product[3];

        p[0] = new Product("상품1", 1000);
        p[1] = new Product("상품2", 2000);
        p[2] = new Product("상품3", 3000);

        int sum= 0;
        for (int i = 0; i < p.length; i++) {
            sum += p[i].getPrice();
        }
        System.out.println("총 가격 : " + sum);
    }
}
