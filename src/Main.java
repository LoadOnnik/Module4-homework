import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Выберите тип транспорта:"+"\n"+"1 - Car, 2 - Motorcycle, 3 - Truck");
        System.out.println("4 - Bus");
        System.out.print("Введите цифру: ");
        int choice = sc.nextInt();
        sc.nextLine();

        VehicleFactory fac;

        switch (choice) {
            case 1:{
                System.out.print("Марка: ");
                String marka = sc.nextLine();
                System.out.print("Модель: ");
                String model = sc.nextLine();
                System.out.print("Топливо: ");
                String fuel = sc.nextLine();

                fac = new CarFactory(marka, model, fuel);
                break;
            }

            case 2:{
                System.out.print("Тип мотоцикла: ");
                String type = sc.nextLine();
                System.out.print("Объем двигателя: ");
                double V_dvig = sc.nextDouble();
                sc.nextLine();

                fac = new MotorcycleFactory(type, V_dvig);
                break;
            }

            case 3:{
                System.out.print("Грузоподъемность: ");
                double gruz = sc.nextDouble();
                System.out.print("Кол-во осей: ");
                double osy = sc.nextDouble();
                sc.nextLine();

                fac = new TruckFactory(gruz, osy);
                break;
            }

            case 4:{
                System.out.print("Кол-во дверей: ");
                int dveri = sc.nextInt();
                System.out.print("Вместимость людей: ");
                int vmest = sc.nextInt();
                sc.nextLine();

                fac = new BusFactory(dveri, vmest);
                break;
            }

            default:
                System.out.println("Неверный выбор.");
                sc.close();
                return;
        }

        IVehicle vehicle = fac.CreateVehicle();
        System.out.println("Транспорт создан!");
        vehicle.Drive();
        vehicle.Refuel();
    }
}