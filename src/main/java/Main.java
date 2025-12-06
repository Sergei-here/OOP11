public class Main {

    public static void main(String[] args) {
        String xValue = "5";
        String yValue = "3";

        System.out.println("Вычисляем " + xValue + "^" + yValue + ":");


            // Вызываем метод из класса Number с заданными значениями
            double result = Number.calculatePower(xValue, yValue);

            // Выводим результат
            System.out.println("Результат: " + result);



    }
}