public class Main {
    public static void main(String[] args) {
        BmiService service = new BmiService();

        double weight = 98;   // вес в кг
        double height = 187;  // рост в см

        int bmi = service.calculate(weight, height);
        System.out.println(bmi);
    }
}
