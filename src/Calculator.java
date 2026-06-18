void main() {

    Scanner scanner = new Scanner(System.in);
    boolean execute = true;
    while (execute) {
        IO.println("\n===== CALCULADORA =====");
        IO.println("1 - Somar");
        IO.println("2 - Subtrair");
        IO.println("3 - Multiplicar");
        IO.println("4 - Dividir");
        IO.println("5 - Sair");
        IO.print("Escolha uma opção: ");

        int option = scanner.nextInt();

        if (option == 5) {
            execute = false;
            IO.print("Fechando o programa...");
            break;
        }

        IO.println("Digite um numero: ");
        double num1 = scanner.nextDouble();

        IO.println("Digite o outro numero: ");
        double num2 = scanner.nextDouble();

        double result;

        switch (option) {

            case 1:
                result = sum(num1, num2);
                IO.println("Resultado: " + result);
                break;

            case 2:
                result = sub(num1, num2);
                IO.println("\nResultado: " + result);
                break;

            case 3:
                result = multiply(num1, num2);
                IO.println("\nResultado: " + result);
                break;

            case 4:
                if (num2 == 0) {
                    IO.println("\nNão é possível dividir por 0");
                } else {
                    result = division(num1, num2);
                    IO.println("\nResultado: " + result);
                }
                break;
            default:
                IO.println("Operação inválida");
        }
    }
    scanner.close();
}

private static double sum(double num1, double num2) {
    return num1 + num2;
}

private static double sub(double num1, double num2) {
    return num1 - num2;
}

private static double multiply(double num1, double num2) {
    return num1 * num2;
}

private static double division(double num1, double num2) {
    return num1 / num2;
}
