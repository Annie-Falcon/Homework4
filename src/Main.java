public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1");
        byte age = 24;

        if (age >= 18) {
            System.out.println("Если возраст человека равен " + age + ", то он совершеннолетний");
        }

        age = 14;

        if (age < 18) {
            System.out.println("Если возраст человека равен " + age + ", он не достиг совершеннолетия, нужно немного подождать");
        }
        System.out.println(" ");

        System.out.println("Задача 2");
        int teperature = 3;

        if (teperature < 5) {
            System.out.println("На улице " + teperature + " градусов. Холодно, нужно надеть шапку");
        }

        teperature = 10;

        if (teperature > 5) {
            System.out.println("На улице " + teperature + " градусов. Сегодня тепло, можно идти без шапки");
        }

        if (teperature == 5) {
            System.out.println("На улице " + teperature + " градусов. Условие неопределено");
        }
        System.out.println(" ");

        System.out.println("Задача 3");
        int speed = 74;

        if (speed > 60) {
            System.out.println("Если скорость " + speed + ", то придется заплатить штраф");
        }

        speed = 40;

        if (speed < 60) {
            System.out.println("Если скорость " + speed + ", то можно ездить спокойно");
        }

        if (speed == 60) {
            System.out.println("Скорость" + speed + ". Условие неопределено");
        }
        System.out.println(" ");

        System.out.println("Задача 4");
        age = 5;

        if (age >= 2 && age <= 6) {
            System.out.println("Если возраст человека равен " + age + ", то ему нужно ходить детский в сад");
        }

        age = 8;

        if (age >= 7 && age <= 17) {
            System.out.println("Если возраст человека равен " + age + ", то ему нужно ходить в школу");
        }

        age = 20;

        if (age >= 18 && age <= 24) {
            System.out.println("Если возраст человека равен " + age + ", то ему нужно ходить в университет");
        }

        age = 34;

        if (age > 24) {
            System.out.println("Если возраст человека равен " + age + ", то ему нужно ходить на работу");
        }

        if (age < 2) {
            System.out.println("Если возраст человека равен " + age + ". Условие неопределено");
        }
        System.out.println(" ");

        System.out.println("Задача 5");
        age = 3;

        if (age < 5) {
            System.out.println("Если возраст ребенка равен " + age + ", то ему нельзя кататься на аттракционе");
        }

        age = 7;

        if (age >= 5 && age <= 14) {
            System.out.println("Если возраст ребенка равен " + age + ", то ему можно кататься на аттракционе в сопровождении взрослого. Если взрослого нет, то кататься нельзя.");
        }

        age = 18;

        if (age > 14) {
            System.out.println("Если возраст ребенка равен " + age + ", то он может кататься без сопровождения взрослого");
        }
        System.out.println(" ");

        System.out.println("Задача 6");
        int carriageCapacity = 102;
        int seatingPositions = 60;
        int numPassangers = 5;

        if (numPassangers < seatingPositions) {
            System.out.println("В вагоне " + numPassangers + " пассажиров. Есть сидячие и стоячие места");
        } else {
            if (numPassangers >= seatingPositions && numPassangers < carriageCapacity) {
                System.out.println("В вагоне " + numPassangers + " пассажиров. Остались только стоячие места");
            } else {
                System.out.println("Количество пассажиров: " + numPassangers + ". Этот вагон переполнен! \n Попробуйте найти места в другом вагоне!");
            }
        }
        System.out.println(" ");

        System.out.println("Задача 7");
        int one = 8;
        int two = 9;
        int three = 7;
        int biggest;

        if (one == two && one == three) {
            System.out.println("Все три числа равны");
        } else {
            if (one > two && one > three) {
                biggest = one;
            } else {
                if (two > three) {
                    biggest = two;
                } else {
                    biggest = three;
                }
            }
            System.out.println("Из чисел " + one + ", " + two + ", " + three + ". Большее " + biggest);
        }
    }
}