import java.util.Scanner;

public class calculadoraIMC {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Digite seu peso(Kg): ");
        double peso = scanner.nextDouble();

        System.out.print("Digite sua altura(Mtrs): ");
        double altura = scanner.nextDouble();

        double imc = peso / (altura * altura);


        System.out.printf("\nSeu IMC é: %.2f\n", imc);

        System.out.println("Classificação:");
        if (imc < 18.5) {
            System.out.println("Você está abaixo do peso");
        } else if (imc >= 18.5 && imc <= 24.9) {
            System.out.println("Seu peso está normal");
        } else if (imc >= 25.0 && imc <= 29.9) {
            System.out.println("sobrepeso");
        } else {
            System.out.println("obeso");
        }
        scanner.close();
    }
}












