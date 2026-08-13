import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Meal[] meals = {
        new Meal("雞排飯", 100),
        new Meal("排骨飯", 90),
        new Meal("雞腿飯", 110),
        new Meal("滷肉飯", 60)
    };

    static Drink[] drinks = {
        new Drink("不加飲料", 0),
        new Drink("紅茶", 20),
        new Drink("綠茶", 25),
        new Drink("奶茶", 35)
    };

    public static void showMenu() {
        System.out.println("==============================");
        System.out.println("歡迎使用 Java lunch box pos");
        System.out.println("==============================");

        for (int i = 0; i < meals.length; i++) {
            System.out.println((i + 1) + ". " + meals[i].name + " " + meals[i].price + " 元");
        }

        System.out.println("請輸入編號: ");
    }

    public static void showDrinkMenu() {
        System.out.println("請選擇飲料");

        for (int i = 0; i < drinks.length; i++) {
            System.out.println(i + ". " + drinks[i].name + " " + drinks[i].price + " 元");
        }

        System.out.println("請輸入 : ");
    }

    public static void printReceipt(Order order) {
        System.out.println("----------------------");
        System.out.println("點餐明細");
        System.out.println("----------------------");
        System.out.println("主餐 : ");

        for (OrderItem item : order.orderItems) {
            if (item.addEgg) {
                System.out.println("- " + item.meal.name + " " + item.meal.price
                        + " 元 加蛋 / " + item.drink.name + " " + item.drink.price + " 元");
            } else {
                System.out.println("- " + item.meal.name + " " + item.meal.price
                        + " 元 不加蛋 / " + item.drink.name + " " + item.drink.price + " 元");
            }
        }

        System.out.println("總金額 : " + order.total + "元");
        System.out.println("姓名 : " + order.customerName);
        System.out.println("電話 : " + order.phone);
        System.out.println("取餐方式 : " + order.pickupType);

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        System.out.println("下單時間 : " + order.orderTime.format(formatter));

        if (order.pickupType.equals("外送")) {
            System.out.println("地址 : " + order.address);
        }
    }

    public static String askAgain(Scanner scanner) {
        System.out.println("是否繼續點餐(y/n)");
        return scanner.next();
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String again = "y";

        while (again.equalsIgnoreCase("y")) {

            ArrayList<OrderItem> orderItems = new ArrayList<>();

            String addMoreMeal = "y";
            int total = 0;

            while (addMoreMeal.equalsIgnoreCase("y")) {

                showMenu();

                int choice = scanner.nextInt();

                while (choice < 1 || choice > meals.length) {
                    System.out.println("輸入錯誤，請輸入1~" + meals.length + ":");
                    choice = scanner.nextInt();
                }

                Meal meal = meals[choice - 1];

                total += meal.price;
                boolean addEgg;

                System.out.println("是否加蛋(y/n)");
                String eggChoice = scanner.next();

                while (!eggChoice.equalsIgnoreCase("y")
                        && !eggChoice.equalsIgnoreCase("n")) {

                    System.out.println("輸入錯誤，請重新輸入(y/n)");
                    eggChoice = scanner.next();
                }

                if (eggChoice.equalsIgnoreCase("y")) {
                    addEgg = true;
                    total += 15;
                } else {
                    addEgg = false;
                }

                showDrinkMenu();

                int drinkChoice = scanner.nextInt();

                while (drinkChoice < 0 || drinkChoice >= drinks.length) {
                    System.out.println("輸入錯誤，請輸入0~" + (drinks.length - 1));
                    drinkChoice = scanner.nextInt();
                }

                Drink drink = drinks[drinkChoice];

                System.out.println("您選的是 : " + drink.name);

                total += drink.price;

                OrderItem item = new OrderItem(meal, addEgg, drink);
                orderItems.add(item);

                System.out.println("是否要再加點主餐(y/n)");
                addMoreMeal = scanner.next();

                while (!addMoreMeal.equalsIgnoreCase("y")
                        && !addMoreMeal.equalsIgnoreCase("n")) {

                    System.out.println("輸入錯誤，請重新輸入(y/n)");
                    addMoreMeal = scanner.next();
                }
            }

            System.out.println("請輸入姓名：");
            String customerName = scanner.next();

            System.out.println("請輸入電話：");
            String phone = scanner.next();

            System.out.println("1. 自取");
            System.out.println("2. 外送");

            int pickupChoice = scanner.nextInt();

            while (pickupChoice < 1 || pickupChoice > 2) {
                System.out.println("輸入錯誤請輸入1~2");
                pickupChoice = scanner.nextInt();
            }

            String pickupType = "";
            String address = "";

            if (pickupChoice == 1) {
                pickupType = "自取";
            } else {
                pickupType = "外送";

                System.out.println("請輸入外送地址 : ");
                address = scanner.next();
            }

            LocalDateTime orderTime = LocalDateTime.now();

            Order order = new Order(
                    orderItems,
                    total,
                    customerName,
                    phone,
                    pickupType,
                    address,
                    orderTime
            );

            printReceipt(order);
            again = askAgain(scanner);

            while (!again.equalsIgnoreCase("y")
                    && !again.equalsIgnoreCase("n")) {

                System.out.println("輸入錯誤，請重新輸入(y/n)");
                again = scanner.next();
            }
        }

        scanner.close();
    }
}