package CarRentalSystem;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════════════════════╗");
        System.out.println("║   СИСТЕМА ПРОКАТУ АВТОМОБІЛІВ                     ║");
        System.out.println("║   З ВИКОРИСТАННЯМ FACTORY PATTERN                 ║");
        System.out.println("╚═══════════════════════════════════════════════════╝\n");

        // ============ ДЕМОНСТРАЦІЯ FACTORY PATTERN ============
        System.out.println("█ СТВОРЕННЯ АВТОМОБІЛІВ ЧЕРЕЗ ФАБРИКУ");
        System.out.println("═══════════════════════════════════════════════════\n");

        List<Car> cars = new ArrayList<>();

        // Спосіб 1: Створення автомобілів з конкретними параметрами
        System.out.println("▸ Спосіб 1: Створення з параметрами\n");
        cars.add(CarFactory.createCar("economy", "Renault", "Logan", 600));
        cars.add(CarFactory.createCar("economy", "Hyundai", "Accent", 650));
        cars.add(CarFactory.createCar("economy", "Skoda", "Rapid", 700));

        cars.add(CarFactory.createCar("comfort", "Toyota", "Corolla", 1000));
        cars.add(CarFactory.createCar("comfort", "Volkswagen", "Passat", 1100));

        cars.add(CarFactory.createCar("premium", "BMW", "5-Series", 2000));
        cars.add(CarFactory.createCar("premium", "Mercedes", "E-Class", 2200));
        cars.add(CarFactory.createCar("premium", "Audi", "A6", 2100));

        System.out.println("Створено " + cars.size() + " автомобілів через фабрику!\n");

        // Спосіб 2: Створення автомобілів за замовчуванням
        System.out.println("▸ Спосіб 2: Створення за замовчуванням\n");
        Car defaultEconomy = CarFactory.createDefaultCar("economy");
        Car defaultComfort = CarFactory.createDefaultCar("comfort");
        Car defaultPremium = CarFactory.createDefaultCar("premium");

        System.out.println("Створено автомобілі за замовчуванням:");
        defaultEconomy.showInfo();
        defaultComfort.showInfo();
        defaultPremium.showInfo();

        // Показати всі автомобілі
        System.out.println("\n\n█ СПИСОК ВСІХ АВТОМОБІЛІВ");
        System.out.println("═══════════════════════════════════════════════════\n");
        for (int i = 0; i < cars.size(); i++) {
            System.out.print((i + 1) + ". ");
            cars.get(i).showInfo();
        }

        // Створення клієнтів
        System.out.println("\n\n█ РЕЄСТРАЦІЯ КЛІЄНТІВ");
        System.out.println("═══════════════════════════════════════════════════\n");

        Client client1 = new Client("Іван Петренко", "+380501234567", "ВО123456");
        Client client2 = new Client("Марія Коваленко", "+380671234567", "СН987654");
        Client client3 = new Client("Олег Шевченко", "+380931234567", "АХ456789");

        client1.showInfo();
        client2.showInfo();
        client3.showInfo();

        // Створення орend
        System.out.println("\n\n█ СТВОРЕННЯ ОРЕНД");
        System.out.println("═══════════════════════════════════════════════════");

        Rental rental1 = new Rental(client1, cars.get(0), 3);
        rental1.showRentalInfo();

        Rental rental2 = new Rental(client2, cars.get(5), 7);
        rental2.showRentalInfo();

        Rental rental3 = new Rental(client3, cars.get(3), 5);
        rental3.showRentalInfo();

        // Показати оновлений список автомобілів
        System.out.println("\n\n█ ОНОВЛЕНИЙ СПИСОК АВТОМОБІЛІВ");
        System.out.println("═══════════════════════════════════════════════════\n");
        for (int i = 0; i < cars.size(); i++) {
            System.out.print((i + 1) + ". ");
            cars.get(i).showInfo();
        }

        // Демонстрація переваг фабрики
        System.out.println("\n\n█ ПЕРЕВАГИ FACTORY PATTERN");
        System.out.println("═══════════════════════════════════════════════════\n");

        System.out.println("✓ Централізоване створення об'єктів");
        System.out.println("✓ Легко додати нові типи автомобілів");
        System.out.println("✓ Зменшення дублювання коду");
        System.out.println("✓ Гнучкість у виборі класу для створення");

        System.out.println("\n▸ Приклад: Створення нового автомобіля одним викликом:");
        Car newCar = CarFactory.createCar("premium", "Porsche", "Panamera", 3000);
        System.out.print("   ");
        newCar.showInfo();

        // Завершення орend
        System.out.println("\n\n█ ЗАВЕРШЕННЯ ОРEND");
        System.out.println("═══════════════════════════════════════════════════\n");

        rental1.completeRental();
        rental2.completeRental();
        rental3.completeRental();

        System.out.println("\n\n█ ФІНАЛЬНИЙ СПИСОК АВТОМОБІЛІВ");
        System.out.println("═══════════════════════════════════════════════════\n");
        for (int i = 0; i < cars.size(); i++) {
            System.out.print((i + 1) + ". ");
            cars.get(i).showInfo();
        }

        System.out.println("\n╔═══════════════════════════════════════════════════╗");
        System.out.println("║         ДЕМОНСТРАЦІЯ ЗАВЕРШЕНА!                   ║");
        System.out.println("╚═══════════════════════════════════════════════════╝");
    }
}