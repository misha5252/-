import java.util.Scanner;

class Main {
    static int multiply(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите первое число: ");
        int a = sc.nextInt();

        System.out.print("Введите второе число: ");
        int b = sc.nextInt();

        int result = multiply(a, b);
        System.out.println("Результат: " + result);

        sc.close();
    }
}
