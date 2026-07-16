//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

     // Задача №1
        System.out.println("Задача №1");

        int firstFriday = 3;
        for (int i = 1; i <=31; i++) {
            if ((i - firstFriday) % 7 == 0) {
                System.out.println(" Сегодня пятница , " + i + "е число. Необходимо подготовить отчет");
            }
        }

        // Задача №2
        System.out.println("Задача №2");
        int distanceCovered = 0;
        int distanse = 42195;
        do {
            System.out.println("Держись, осталось " + (distanceCovered - distanse)  + "метров");
            distanceCovered += 500;

        }
        while ( distanceCovered <= distanse);

        // Вариант с for

        System.out.println(" Задача №2, 2-ой вариант");
        int dist = 42195;
        int distCov = 0;
        for (; distCov <= 42_195; distCov += 500){

            System.out.println("Держитесь, осталось " + ( dist - distCov) + " метров");
        }

        // Задача №3
        System.out.println("Задача №3");
        int dayParked =0; //дни парковки
        int dayCurrent= 0; // настоящий день
        int money = 700;
        while ( money >0 ){
            dayCurrent++;

            if (dayCurrent % 5 == 0){
                System.out.println("День" + dayCurrent + ": бесплатная парковка");
                continue;
            }
            money-= 100;
            dayParked ++ ;
            System.out.println(" День " + dayCurrent + ". Списано 100 руб. Остаток: " + money + " рублей");
        }

        System.out.println("Деньги закончились. Всего заплачено за " + dayParked + " парковочных дней");


        // Задача №3 2-ой вариант
        System.out.println("Задача №3 с for");
        int money2 = 700;
        int dayParked2 =0;

        for (int i = 1; money2>0; i++) {
            dayParked2++;
            money2 -= 100;

            if (i % 5 == 0) {
                System.out.println("День" + i + ": бесплатная парковка");
                continue;
            }
            if (i!= 0){

            System.out.println(" День " + i + ". Списано 100 руб. Остаток: " + money2 + " рублей");}

            if (money2 < 100){
                System.out.println("деньги закончились. Всего заплачено за " + i+ " дней");
            }

        }

        // Задача №4
        System.out.println(" Задача №4");
        int month = 0;
        int total = 0;
        while (true){
            total+= 15_000;
            month++;
            if ( month % 6 ==0){
                total= total + (total * 7 /100);}

            {System.out.println(" Месяц № " + month + " - Сумма " + total);
            }
            if (total >= 12_000_000) {
                break;
            }
        }

        // Задача №5
        System.out.println(" Задача №5");
        int charge = 20;
        int minute = 0;
        int overheats = 0;
        while ( charge <=100){
            minute++;
            charge += 2;
            if ( minute % 10 ==0){
                overheats++;
                System.out.println(" Перегрев ");
                minute ++;
                continue;
            }
            if ( overheats >=3){
                break;

            }
        }System.out.println( "Зардка завершена. Батарея заряжена на " + charge + "%. Время зарядки " + minute +"минут");










    }
}