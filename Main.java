import java.util.Scanner;
public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.println("---------CALCULADORA JAVA------------");

    System.out.println("Quantas repetições deseja fazer?");

    int repeticao = scanner.nextInt();
    int i = 0;
    while (i < repeticao) {

        System.out.println("Informe o primeiro número: ");
        double numero1 = scanner.nextInt();

        System.out.println("Informe a operação: ");
        char operacao = scanner.next().charAt(0);

        System.out.println("Informe o segundo número: ");
        double numero2 = scanner.nextInt();

        i++;

        switch (operacao) {
            case '+':
                System.out.println("Seu resultado é: " + (numero1 + numero2));

                break;

            case '-':
                System.out.println("Seu resultado é: " + (numero1 - numero2));

                break;

            case '*':
                System.out.println("Seu resultado é: " + numero1 * numero2);

                break;


            case '/':
                System.out.println("Seu resultado é: " + numero1 / numero2);

        }
        

    }
}
