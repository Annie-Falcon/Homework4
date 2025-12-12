public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1");
        byte age = 15;

        if (age >= 18) {
            System.out.println("Если возраст человека равен " + age + ", то он совершеннолетний");
        } else {
            System.out.println("Если возраст человека равен " + age + ", он не достиг совершеннолетия, нужно немного подождать");
        }
        System.out.println(" ");

        System.out.println("Задача 2");
        int temperature = 6;

        if (temperature <= 5) {
            System.out.println("На улице " + temperature + " градусов. Холодно, нужно надеть шапку");
        } else {
            System.out.println("На улице " + temperature + " градусов. Сегодня тепло, можно идти без шапки");
        }
        System.out.println(" ");

        System.out.println("Задача 3");
        int speed = 74;

        if (speed > 60) {
            System.out.println("Если скорость " + speed + ", то придется заплатить штраф");
        } else {
            System.out.println("Если скорость " + speed + ", то можно ездить спокойно");
        }
        System.out.println(" ");

        System.out.println("Задача 4");
        byte ageMan = 20;

        if (ageMan >= 2 && ageMan <= 6) {
            System.out.println("Если возраст человека равен " + ageMan + ", то ему нужно ходить детский в сад");
        } else if (ageMan >= 7 && ageMan <= 17) {
            System.out.println("Если возраст человека равен " + ageMan + ", то ему нужно ходить в школу");
        } else if (ageMan >= 18 && ageMan <= 24) {
            System.out.println("Если возраст человека равен " + ageMan + ", то ему нужно ходить в университет");
        } else if (ageMan > 24) {
            System.out.println("Если возраст человека равен " + ageMan + ", то ему нужно ходить на работу");
        }
        System.out.println(" ");

        System.out.println("Задача 5");
        byte ageChild = 3;

        if (ageChild < 5) {
            System.out.println("Если возраст ребенка равен " + ageChild + ", то ему нельзя кататься на аттракционе");
        } else if (ageChild >= 5 && ageChild <= 14) {
            System.out.println("Если возраст ребенка равен " + ageChild + ", то ему можно кататься на аттракционе в сопровождении взрослого. Если взрослого нет, то кататься нельзя.");
        } else if (ageChild > 14) {
            System.out.println("Если возраст ребенка равен " + ageChild + ", то он может кататься без сопровождения взрослого");
        }
        System.out.println(" ");

        System.out.println("Задача 6");
        int carriageCapacity = 102;
        int seatingPositions = 60;
        int numPassengers = 103;

        if (numPassengers < 0) {
            System.out.println("Введено неверное число пассажиров!");
        } else if (numPassengers < seatingPositions) {
            System.out.println("В вагоне " + numPassengers + " пассажиров. Есть сидячие и стоячие места");
        } else if (numPassengers >= seatingPositions && numPassengers < carriageCapacity) {
            System.out.println("В вагоне " + numPassengers + " пассажиров. Остались только стоячие места");
        } else {
            System.out.println("Количество пассажиров: " + numPassengers + ". Этот вагон переполнен! \n Попробуйте найти места в другом вагоне!");
        }
        System.out.println(" ");

        System.out.println("Задача 7");
        int one = 8;
        int two = 5;
        int three = 12;
        int biggest = 0;

        if (one == two && one == three) {
            System.out.println("Все три числа равны");
        } else if (one > two && one > three) {
            biggest = one;
        } else if (two > three) {
            biggest = two;
        } else {
            biggest = three;
        }
        if (biggest != 0) {
            System.out.println("Из чисел " + one + ", " + two + ", " + three + ". Большее " + biggest);
        }
    }
}