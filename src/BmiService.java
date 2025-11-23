public class BmiService {
    public int calculate(double weight, double height) {
        double heightInMeters = height / 100; // переводим рост в метры
        double bmi = weight / (heightInMeters * heightInMeters);
        return (int) bmi; // приводим к целому числу
    }
}
