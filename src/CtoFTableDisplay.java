public class CtoFTableDisplay {
    public static void main(String[] args) {
        System.out.println("Celsius\tFahrenheit");
        System.out.println("--------------------");
        for (int c = -100; c <= 100; c++) {
            System.out.printf("%d\t%.2f\n", c, CtoF(c));
        }
    }

    public static double CtoF(double Celsius) {
        return (Celsius * 9 / 5) + 32;
    }
}