void main() {
    Scanner scanner = new Scanner(System.in);
    Random rand = new Random();

    int secretNum = rand.nextInt(100) + 1;
    int kickNumber = 0;

    while (true) {
        System.out.print("Tente acertar o número: ");
        int changes = scanner.nextInt();

        kickNumber++;

        System.out.println("\nSuas tentativas: " + kickNumber);

        if(changes > secretNum){
            System.out.println("\nMuito alto!");
        }
          else if(changes < secretNum){
            System.out.println("\nMuito baixo!");
        }
        else{
            System.out.println("\nParabéns!");
            System.out.println("O número aleatório era: "+ secretNum);
            break;
        }
    }
}
