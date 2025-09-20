import java.util.*;

class Stock {
    String name;
    double price;

    Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

public class Task2_StockTrading {
    static Map<String, Stock> market = new HashMap<>();
    static Map<String, Integer> portfolio = new HashMap<>();

    public static void main(String[] args) {
        market.put("AAPL", new Stock("AAPL", 150));
        market.put("TSLA", new Stock("TSLA", 250));
        market.put("GOOG", new Stock("GOOG", 2800));

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1. View Market  2. Buy Stock  3. Sell Stock  4. View Portfolio  5. Exit");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("📈 Market Prices:");
                    for (Stock s : market.values()) {
                        System.out.println(s.name + " - $" + s.price);
                    }
                    break;
                case 2:
                    System.out.print("Enter stock to buy: ");
                    String buy = sc.next();
                    if (market.containsKey(buy)) {
                        System.out.print("Enter quantity: ");
                        int qty = sc.nextInt();
                        portfolio.put(buy, portfolio.getOrDefault(buy, 0) + qty);
                        System.out.println("Bought " + qty + " shares of " + buy);
                    } else {
                        System.out.println("Stock not found!");
                    }
                    break;
                case 3:
                    System.out.print("Enter stock to sell: ");
                    String sell = sc.next();
                    if (portfolio.containsKey(sell)) {
                        System.out.print("Enter quantity: ");
                        int qty = sc.nextInt();
                        if (qty <= portfolio.get(sell)) {
                            portfolio.put(sell, portfolio.get(sell) - qty);
                            System.out.println("Sold " + qty + " shares of " + sell);
                        } else {
                            System.out.println("Not enough shares!");
                        }
                    } else {
                        System.out.println("You don't own this stock!");
                    }
                    break;
                case 4:
                    System.out.println("💼 Portfolio:");
                    for (String stock : portfolio.keySet()) {
                        System.out.println(stock + " - " + portfolio.get(stock) + " shares");
                    }
                    break;
                case 5:
                    sc.close();
                    System.exit(0);
            }
        }
    }
}