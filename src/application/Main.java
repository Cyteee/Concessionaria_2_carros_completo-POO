import entities.Carro;

void main() {
    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    Carro carroA, carroB;
    carroA = new Carro();
    carroB = new Carro();

    System.out.println("Digite o modelo, ano e preco do primeiro veiculo: ");
    carroA.modelo = sc.nextLine();
    carroA.ano = sc.nextInt();
    carroA.preco = sc.nextDouble();

    sc.nextLine();

    System.out.println("Digite o modelo, ano e preco do segundo veiculo: ");
    carroB.modelo = sc.nextLine();
    carroB.ano = sc.nextInt();
    carroB.preco = sc.nextDouble();

    if (carroA.ano > carroB.ano){
        System.out.printf("O %s e mais novo. %n", carroA.modelo);
    } else if (carroB.ano > carroA.ano){
        System.out.printf("O %s e mais novo. %n", carroB.modelo);
    } else {
        System.out.println("Ambos sao do mesmo ano.");
    }

    double valorTotal = carroA.preco + carroB.preco;

    System.out.printf("Valor total da frota: R$%.2f%n", valorTotal);

    sc.close();
}
