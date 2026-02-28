//TIP Для <b>запуска</b> кода нажмите <shortcut actionId="Run"/> или
// щелкните значок <icon src="AllIcons.Actions.Execute"/> в боковой области.
public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1");
        int firstFriday = 2;
        for (firstFriday = 2; firstFriday <= 31; firstFriday = firstFriday + 7) {
            System.out.println("Сегодня пятница " + firstFriday + " число. Необходимо подготовить отчет");
        }
        System.out.println();
        System.out.println("Задача 2.1");
        int distance = 0;
        int totalDistance = 42195;
        int remainingDistance = totalDistance - distance;
        do {
            System.out.println("Пройдено " + distance + " метров. Держитесь! Осталось " + remainingDistance + " метров!");
            distance = distance + 500;
            remainingDistance = 42195 - distance;
        }
        while (remainingDistance >= 0 && remainingDistance <= 42195);
        System.out.println("Марафон завершен");

        System.out.println();
        System.out.println("Задача 2.2");
        int range = 0;
        int residualDistance = totalDistance - range;
        for (; range >= 0 && range <= 42195; range = range + 500) {
            residualDistance = totalDistance - range;
            System.out.println("Пройдено " + range + " метров. Держитесь! Осталось " + residualDistance + " метров!");
        }
        if (distance >= 42195) {
            System.out.println("Марафон завершен");
        }
        System.out.println();
        System.out.println("Задача 3.1");
        int sum = 1000;
        int day = 1;
        while (sum >= 100) {
            day++;
            if (day % 5 == 0) {
                System.out.println("День " + day + " Сегодня парковка бесплатная!");
                continue;
            }
            sum = sum - 100;
            System.out.println("День: " + day + " Бюждет " + sum);
            if (sum == 100){
                System.out.println("Бюджет закончился");
                break;
            }
        }
        System.out.println("Бюджета хватит на " + day + " дней" + "\n");
        System.out.println("Задача 3.2");
        int budget = 1000;
        int date = 1;
        for (; budget > 100; budget = budget - 100){
            System.out.println("День: " + date + " Бюждет " + budget);
            date++;
            if (date % 5 == 0){
                System.out.println("День " + date + " Сегодня парковка бесплатная!");
                date++;
                continue;
            }
        }
        System.out.println("Бюджета хватит на " + date + " дней" + "\n");

        System.out.println("Задача 4");
        int month = 0;
        long total = 0;
        int deposit = 15000;
        while (true){
            total = total + 15000;
            month++;
            if (month % 6 == 0){
                total = total + 7*(total/100);
            }
            System.out.println("Месяц " + month + " Бюджет " + total);
            if (total >= 12_000_000){
                break;
            }
        }
        System.out.println();
        System.out.println("Задача 5");
        int charge = 20;
        int minute = 0;
        int overheats = 0;
        while (charge == 100 || overheats <=3){
            minute++;
            charge = charge + 2;
            if (minute % 10 == 0){
                minute = minute + 2;
                overheats++;
                System.out.println("Случился перегрев " + overheats + " . Заряд " + charge + "%");
                continue;
            }
            if (overheats >=3){
                System.out.println("Зарядка прекращена. Текущий заряд:" + charge + " %");
                break;
            }
        }
        System.out.println("Время зарядки составило " + minute +  " минут ");
    }
}
