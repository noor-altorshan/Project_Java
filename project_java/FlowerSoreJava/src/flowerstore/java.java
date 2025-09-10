package flowerstore;

import java.util.Scanner;

// ======================== FlowerType ========================
class FlowerType {
    protected String name;
    protected String color;

    public FlowerType(String n, String c) {
        this.name = n;
        this.color = c;
    }

    public FlowerType() {
        this("", "");
    }

    public void setAll(String n, String c) {
        this.name = n;
        this.color = c;
    }

    public String getName() { return name; }

    public void printInfo() {
        System.out.println("----------------------------------------");
        System.out.println("Information :");
        System.out.println("----------------------------------------");
        System.out.println("Flower: " + name);
        System.out.println("Color: " + color);
    }
}

// ======================== FlowerInfo ========================
class FlowerInfo extends FlowerType {
    private String waterTime;
    private String sunTime;
    private String fertilizer;
    private String country;
    double price;

    public FlowerInfo(String n, String c, String w, String s, String f, String co, double p) {
        super(n, c);
        this.waterTime = w;
        this.sunTime = s;
        this.fertilizer = f;
        this.country = co;
        this.price = p;
    }

    public FlowerInfo() {
        super();
        this.waterTime = "";
        this.sunTime = "";
        this.fertilizer = "";
        this.country = "";
        this.price = 0;
    }

    public void setAll(String n, String c, String w, String s, String f, String co, double p) {
        super.setAll(n, c);
        this.waterTime = w;
        this.sunTime = s;
        this.fertilizer = f;
        this.country = co;
        this.price = p;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Sun: " + sunTime);
        System.out.println("Water time: " + waterTime);
        System.out.println("Fertilizer: " + fertilizer);
        System.out.println("Country of origin: " + country);
        System.out.println("Price: " + price + " JOD");
        System.out.println("----------------------------------------");
    }
}

// ======================== Bouquet ========================
class Bouquet {
    private String name = "";
    private double price = 0;
    private double total = 0;
    private int amount = 0;
    private static int counter = 0;

    public void setAmount(int a) {
        amount += a;
        total = amount * price;
    }

    public int getAmount() { return amount; }
    public double getPrice() { return price; }
    public double getTotal() { return total; }
    public static int getCounter() { return counter; }

    public void print() {
        System.out.println(amount + " " + name + "\t\t\t\t" + (amount * price) + " JOD");
    }

    public void addFlower(FlowerInfo f) {
        price += f.price;
        name += f.getName() + " ";
        counter++;
    }

    public void addBouquets(Bouquet[] b) {
        for (Bouquet bouquet : b) {
            total += bouquet.total;
        }
    }
}

// ======================== StoreApp ========================
class StoreApp {
    private final Scanner sc = new Scanner(System.in);

    public void run() {
        FlowerInfo[] flowers = new FlowerInfo[5];
        Bouquet[] bouquets = new Bouquet[5];

        for (int i = 0; i < 5; i++) {
            flowers[i] = new FlowerInfo();
            bouquets[i] = new Bouquet();
        }

        flowers[0].setAll("Rose", "Red", "6 Hours", "1-1.5 inches per week", "NPK 10-10-10", "Lebanon", 10);
        flowers[1].setAll("Jasmine", "White", "3 Hours", "1-2 inches twice a week", "NPK 10-10-10", "Austria", 15);
        flowers[2].setAll("SunFlower", "Yellow", "10 Hours", "0.5-1 inches per week", "NPK 10-10-10", "Italy", 20);
        flowers[3].setAll("Tulip", "Pink", "No need", "2-3 inches 3 times per week", "NPK 10-10-10", "Turkey", 25);
        flowers[4].setAll("Lavender", "Purple", "7 Hours", "Everyday", "NPK 10-10-10", "Spain, France", 30);

        ask(flowers, bouquets);
    }

    private void ask(FlowerInfo[] f, Bouquet[] b) {
        while (true) {
            System.out.println("Welcome to The Rose Garden flower store.\nWe sell 5 types of flowers");
            System.out.println("1. Rose");
            System.out.println("2. Jasmine");
            System.out.println("3. Sunflower");
            System.out.println("4. Tulip");
            System.out.println("5. Lavender");
            System.out.println("6. Receipt");
            System.out.println("7. Exit");
            System.out.print("Enter your choice ... ");

            int n = sc.nextInt();
            if (n >= 1 && n <= 5) {
                int i = n - 1;
                f[i].printInfo();
                add(f, b, i);
            } else if (n == 6) {
                receipt(b);
            } else if (n == 7) {
                System.exit(0);
            }
        }
    }

    private void add(FlowerInfo[] f, Bouquet[] b, int i) {
        System.out.print("How many flowers do you want to add ? ");
        int n = sc.nextInt();
        if (n > 0) {
            if (b[i].getPrice() == 0)
                b[i].addFlower(f[i]);
            b[i].setAmount(n);
            System.out.println(n + " Added to your basket");
        }
    }

    private void receipt(Bouquet[] b) {
        Bouquet total = new Bouquet();
        total.addBouquets(b);
        System.out.println("---------------------------------------");
        System.out.println("Receipt");
        System.out.println("---------------------------------------");
        for (Bouquet bouquet : b) {
            if (bouquet.getAmount() == 0) continue;
            bouquet.print();
        }
        System.out.println("---------------------------------------");
        System.out.println("Total\t\t\t\t" + total.getTotal() + " JOD");
    }
}


