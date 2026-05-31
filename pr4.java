/*Создать иерархию классов для хранения информации о квитанциях
настроить фильтрацию по сумме(электричество) и объему потребления(горячая вода)
 */
import java.util.Arrays;
import java.util.Scanner;

abstract class Kvitanciya implements Comparable<Kvitanciya> {
    private String date;
    private double sum;

    public Kvitanciya(String date, double sum) {
        this.date = date;
        this.sum = sum;
    }

    public String getDate() { return date; }
    public double getSum()  { return sum; }

    @Override
    public String toString() {
        return String.format("Дата: %s, Сумма: %.2f руб.", date, sum);
    }

    @Override
    public abstract int compareTo(Kvitanciya o);
}

class ElectricityReceipt extends Kvitanciya {
    private int electricity;

    public ElectricityReceipt(String date, double sum, int electricity) {
        super(date, sum);
        this.electricity = electricity;
    }

    public int getElectricity() { return electricity; }

    @Override
    public String toString() {
        return "Квитанция за электроэнергию: " + super.toString() +
                String.format(", Потрачено: %d кВт·ч", electricity);
    }

    @Override
    public int compareTo(Kvitanciya o) {
        if (o instanceof ElectricityReceipt) {
            ElectricityReceipt other = (ElectricityReceipt) o;
            return this.getDate().compareTo(other.getDate());
        }
        return 0;
    }
}

class HotWaterReceipt extends Kvitanciya {
    private int water;

    public HotWaterReceipt(String date, double sum, int water) {
        super(date, sum);
        this.water = water;
    }

    public int getWater() { return water; }

    @Override
    public String toString() {
        return "Квитанция за горячую воду: " + super.toString() +
                String.format(", Потрачено: %d куб.м", water);
    }

    @Override
    public int compareTo(Kvitanciya o) {
        if (o instanceof HotWaterReceipt) {
            HotWaterReceipt other = (HotWaterReceipt) o;
            return Double.compare(this.getSum(), other.getSum());
        }
        return 0;
    }
}

public class pr4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите количество квитанций за электроэнергию: ");
        int n1 = sc.nextInt();
        sc.nextLine();
        ElectricityReceipt[] elec = new ElectricityReceipt[n1];

        for (int i = 0; i < n1; i++) {
            System.out.println("\nКвитанция за электроэнергию №" + (i + 1));
            System.out.print("Дата (ГГГГ-ММ-ДД): ");
            String date = sc.nextLine();
            System.out.print("Сумма (руб): ");
            double sum = sc.nextDouble();
            System.out.print("Потрачено кВт·ч: ");
            int kwh = sc.nextInt();
            sc.nextLine();
            elec[i] = new ElectricityReceipt(date, sum, kwh);
        }

        System.out.print("\nВведите количество квитанций за горячую воду: ");
        int n2 = sc.nextInt();
        sc.nextLine();
        HotWaterReceipt[] water = new HotWaterReceipt[n2];

        for (int i = 0; i < n2; i++) {
            System.out.println("\nКвитанция за горячую воду №" + (i + 1));
            System.out.print("Дата (ГГГГ-ММ-ДД): ");
            String date = sc.nextLine();
            System.out.print("Сумма (руб): ");
            double sum = sc.nextDouble();
            System.out.print("Потрачено куб.м: ");
            int m3 = sc.nextInt();
            sc.nextLine();
            water[i] = new HotWaterReceipt(date, sum, m3);
        }

        Arrays.sort(elec);
        Arrays.sort(water);

        System.out.println("\n" + "=".repeat(60));
        System.out.println("1) Квитанции за электроэнергию с суммой не более 1500 руб.:");
        boolean hasElec = false;
        for (ElectricityReceipt r : elec) {
            if (r.getSum() <= 1500) {
                System.out.println(r);
                hasElec = true;
            }
        }
        if (!hasElec) System.out.println("Таких квитанций нет.");

        System.out.println("\n2) Квитанции за горячую воду, где потрачено воды не максимальное:");
        if (n2 == 0) {
            System.out.println("Квитанций за воду нет.");
        } else {
            int maxWater = 0;
            for (HotWaterReceipt r : water) {
                if (r.getWater() > maxWater) maxWater = r.getWater();
            }
            boolean hasWater = false;
            for (HotWaterReceipt r : water) {
                if (r.getWater() < maxWater) {
                    System.out.println(r);
                    hasWater = true;
                }
            }
            if (!hasWater) System.out.println("Все квитанции имеют максимальное потребление воды.");
        }
        sc.close();
    }
}