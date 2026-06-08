//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Домашняя работа 3");

        System.out.println("Задача 1");

            byte length = 12;
            short height =200;
            int equator = 40075;
            long distanceToMoon = 384400L;
            float square = 154.17f;
            double lightSpeed = 1079252848.8;

            System.out.println("Значение переменной с типом byte=  " + length);
            System.out.println("Значение переменной с типом short=  " + height);
            System.out.println("Значение переменной с типом int=  " + equator);
            System.out.println("Значение переменной с типом long=  " + distanceToMoon);
            System.out.println("Значение переменной с типом float=  " + square);
            System.out.println("Значение переменной с типом double=  " + lightSpeed);

        System.out.println("Задача 2");

            double first = 27.12;
            long second = 987678965549L;
            float third = 2.786f;
            short fourth = 569;
            short fifth = -159;
            int sixth = 27897;
            byte seventh = 67;

        System.out.println("Задача 3");

            byte schoolboysLP = 23; // количество учеников в классе Людмилы Павловны
            byte schoolboysAS = 27; // количество учеников в классе Анны Сергеевны
            byte schoolboysEA = 30; // количество учеников в классе Екатерины Андреевны

            short totalSheets = 480; // общее количество листов бумаги
            int totalSchoolboys = schoolboysLP + schoolboysAS + schoolboysEA; // общее количество учеников в 3х классах
            int schoolboySheets = totalSheets /totalSchoolboys;

            System.out.println("На каждого ученика рассчитано  " + schoolboySheets + "  листов бумаги");

        System.out.println("Задача 4");

            byte time = 2;
            byte bottles = 16;
            int bottlesPerMinute = bottles / time; // производительность за минуту

            byte timeTwenty = 20; // первый промежуток времени
            int bottlesPerTwenty = bottlesPerMinute * timeTwenty; //производительность за 20 минут
            System.out.println("За " + timeTwenty + " машина произвела " + bottlesPerTwenty + " штук бутылок");

            int minutesPerHour = timeTwenty * 3; // количество минут в одном часу
            int minutesPerDay = minutesPerHour * 24; // второй промежуток времени (минут в сутках)
            int bottlesPerDay = minutesPerDay * bottlesPerMinute; //производительность за сутки
            System.out.println("За " + minutesPerDay + " машина произвела " + bottlesPerDay + " штук бутылок");

            int minutesPerThreeDays = minutesPerDay * 3; // третий промежуток времени (количество минут в 3 днях)
            int bottlesPerThreeDays = bottlesPerDay * 3;
            System.out.println("За " + minutesPerThreeDays + " машина произвела " + bottlesPerThreeDays + " штук бутылок");

            int minutesPerMonth = minutesPerThreeDays * 10; // четвертый промежуток времени (минут в месяц)
            int bottlesPerMonth = bottlesPerThreeDays * 10;
            System.out.println("За " + minutesPerMonth + " машина произвела " + bottlesPerMonth + " штук бутылок");

        System.out.println("Задача 5");

            byte totalPot = 120;
            byte klassPotWhite = 2;
            byte klassPotBrown = 4;

            int totalClasses = totalPot / (klassPotWhite + klassPotBrown); // всего классов в школе
            int totalWhite = totalClasses * klassPotWhite;
            int totalBrown = totalClasses * klassPotBrown;

            System.out.println("В школе, где " + totalClasses + " классов, нужно " + totalWhite + " банок белой краски и " + totalBrown + " банок коричневой краски");

        System.out.println("Задача 6");

            byte quantityBanana = 5;
            byte weightBanana = 80;
            short quantityMilk = 200;
            byte weightMilk = 105;
            byte quantityIceCream = 2;
            byte weightIceCream = 100;
            byte quantityEgg = 4;
            byte weightEgg = 70;

            int allBananaWeight = quantityBanana * weightBanana;
            int allMilkWeight = (quantityMilk * weightMilk) / 100;
            int allIceCreamWeight = quantityIceCream * weightIceCream;
            int allEggWeight = quantityEgg * weightEgg;

            int totalWeightBreakfast = allBananaWeight + allMilkWeight + allIceCreamWeight + allEggWeight;
            float koeffKg = 0.001f;
            float totalWeightKg = totalWeightBreakfast * koeffKg;

            System.out.println("Вес завтрака " + totalWeightBreakfast + " грамм");
            System.out.println("Вес завтрака " + totalWeightKg + " килограмм");

        System.out.println("Задача 7");

            byte excessWeight = 7;
            short weightKoeff = 1000;
            int excessWeightGr = excessWeight * weightKoeff;

            short weightPerDayFirst = 250;
            short weightPerDaySecond = 500;

            int weightLossFirst = excessWeightGr / weightPerDayFirst;
            int weightLossSecond = excessWeightGr / weightPerDaySecond;

            byte numberOfValues = 2;
            int averagePerDay = (weightPerDayFirst + weightPerDaySecond) / numberOfValues;
            int weightLossAverage = excessWeightGr / averagePerDay;

            System.out.println("При потере веса 250 грамм в день, результат будет достигнут через " + weightLossFirst + " дней");
            System.out.println("При потере веса 500 грамм в день, результат будет достигнут через " + weightLossSecond + " дней");
            System.out.println("В среднем, результат будет достигнут через " + weightLossAverage + " дней");

        System.out.println("Задача 8");

             int salaryMasha = 67760;
             int salaryDenis = 83690;
             int salaryCristin = 76230;

             float koeff = 0.1f;

             float newSalaryMasha = salaryMasha + salaryMasha * koeff;
             float newSalaryDenis = salaryDenis + salaryDenis * koeff;
             float newSalaryCristin = salaryCristin + salaryCristin * koeff;

             byte numberOfMonths = 12;
             float differenceMasha = (newSalaryMasha * numberOfMonths) - (salaryMasha * numberOfMonths);
             float differenceDenis = (newSalaryDenis * numberOfMonths) - (salaryDenis * numberOfMonths);
             float differenceCristine = (newSalaryCristin * numberOfMonths) - (salaryCristin * numberOfMonths);

             System.out.println("Маша теперь получает " + newSalaryMasha + " рублей. Годовой доход вырос на " + differenceMasha);
             System.out.println("Денис теперь получает " + newSalaryDenis + " рублей. Годовой доход вырос на " + differenceDenis);
             System.out.println("Кристина теперь получает " + newSalaryCristin + " рублей. Годовой доход вырос на " + differenceCristine);










    }
}