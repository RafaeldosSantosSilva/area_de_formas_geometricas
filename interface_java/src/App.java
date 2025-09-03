import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        var scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Escolha a forma geometrica para calcular a area:");
            System.out.println("1 - Square");
            System.out.println("2 - Rectangle");
            System.out.println("3 - Circle");
            System.out.println("0 - Exit");

            int option = scanner.nextInt();

            if (option == 0) {
                System.out.println("Saindo...");
                break;
            }

            GeometricForm geometricForm = null;

            switch (option) {
                case 1 -> {
                    System.out.println("Coloque qual o lado do quadrado:");
                    double side = scanner.nextDouble();
                    geometricForm = new Square(side);
                }
                case 2 -> {
                    System.out.println("Coloque a altura do retangulo:");
                    double height = scanner.nextDouble();
                    System.out.println("Coloque a base do retangulo:");
                    double base = scanner.nextDouble();
                    geometricForm = new Rectangle(height, base);
                }
                case 3 -> {
                    System.out.println("Coloque o raio do circulo:");
                    double radius = scanner.nextDouble();
                    geometricForm = new Circle(radius);
                }
                default -> System.out.println("Opção invalida.");
            }

            if (geometricForm != null) {
                System.out.printf("A area é: %.2f%n", geometricForm.getArea());
            }

            System.out.println();
            
        }


    }
}
