package kolokvium1;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

enum TaxType {
    A, B, V
}

class AmountNotAllowedException extends Exception {
    public AmountNotAllowedException(int amount) {
        super(String.format("Receipt with amount %d is not allowed to be scanned", amount));
    }
}

class Item {
    private int price;
    private TaxType tax;

    public Item(int price, TaxType tax) {
        this.price = price;
        this.tax = tax;
    }

    public Item(int price) {
        this.price = price;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public TaxType getTax() {
        return tax;
    }

    public void setTax(TaxType tax) {
        this.tax = tax;
    }

    public double getCalculatedTax() {
        if (tax.equals(TaxType.A))
            return price * 0.18;
        else if (tax.equals(TaxType.B))
            return price * 0.05;
        else
            return 0;
    }
}

class Receipt {
    private long id;
    private List<Item> items;

    public Receipt(long id, List<Item> items) {
        this.id = id;
        this.items = items;
    }

    public Receipt(long id) {
        this.id = id;
        this.items = new ArrayList<>();
    }

    public long getId() {
        return id;
    }

    public static Receipt create(String line){
        String [] parts = line.split("\\s+");
        long id = Long.parseLong(parts[0]);
        List<Item> items = new ArrayList<>();

        Arrays.stream(parts).skip(1).forEach(i -> {
            if(Character.isDigit(i.charAt(0))){
                items.add(new Item(Integer.parseInt(i)));
            }
            else {
                items.get(items.size() - 1 ).setTax(TaxType.valueOf(i));
            }
        });

        if(totalAmount(items) > 30000)
            try {
                throw new AmountNotAllowedException(totalAmount(items));
            } catch (AmountNotAllowedException e) {
                throw new RuntimeException(e);
            }
        return new Receipt(id, items);
    }

    public static int totalAmount(List<Item> items){
        return items.stream().mapToInt(Item::getPrice).sum();
    }
}

class MojDDV {

    private List<Receipt> receipts;

    public MojDDV() {
        this.receipts = new ArrayList<>();
    }

//    public void readRecords(InputStream in) {
//        receipts = (List<Receipt>) new BufferedReader(new InputStreamReader(in))
//                .lines()
//                .map(line -> Receipt.create(line));
//    }

    public void printSorted(PrintStream out) {

    }

    public void printStatistics(PrintStream out) {

    }
}

public class MojDDVTest {

    public static void main(String[] args) {
        MojDDV mojDDV = new MojDDV();

        System.out.println("===READING RECORDS FROM INPUT STREAM===");
//        mojDDV.readRecords(System.in);
//
        System.out.println("===PRINTING SORTED RECORDS BY TAX RETURNS TO OUTPUT STREAM ===");
        mojDDV.printSorted(System.out);

        System.out.println("===PRINTING SUMMARY STATISTICS FOR TAX RETURNS TO OUTPUT STREAM===");
        mojDDV.printStatistics(System.out);
    }
}