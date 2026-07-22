public class Main {
    public static void main(String[] args) {
        // Входные данные
        int ticketPrice = 13676; // стоимость билета в рублях

        // Параметры программы
        int rublesForOneMile = 20; // количество рублей для одной бонусной мили

        // Расчет бонусных миль
        int bonusMiles = ticketPrice / rublesForOneMile;

        // Вывод результата
        System.out.println("Количество начисленных миль: " + bonusMiles);
    }
}