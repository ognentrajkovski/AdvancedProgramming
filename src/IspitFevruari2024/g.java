package IspitFevruari2024;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class OrderProcessing {
    static Map<String, Double> process(InputStream is) {
        Map<String, Double> map = new HashMap<>();
        Scanner sc = new Scanner(is);

        while (sc.hasNextLine()) {

            String[] parts = sc.nextLine().split(";");
            String[] ceni = parts[1].split(",");
            String[] kolicini = parts[2].split(",");

            if (!(ceni.length == kolicini.length))
                continue;

            String orderID;
            double[] prices = new double[ceni.length];
            int[] quantities = new int[kolicini.length];

            orderID = parts[0];

            for (int i = 0; i < ceni.length; i++) {
                prices[i] = Double.parseDouble(ceni[i]);
            }
            for (int i = 0; i < kolicini.length; i++) {
                quantities[i] = Integer.parseInt(kolicini[i]);
            }

            double orderPrice = 0;
            for (int i = 0; i < kolicini.length; i++) {
                double itemPrice = 0;
                itemPrice = prices[i] * quantities[i];
                orderPrice += itemPrice;
            }

            map.putIfAbsent(orderID, orderPrice);
        }
        return map;
    }
}

class OrderProcessingTest {
    public static void main(String[] args) {
        OrderProcessing.process(System.in).forEach((k, v) -> System.out.printf("%s -> %.2f%n", k, v));
    }
}