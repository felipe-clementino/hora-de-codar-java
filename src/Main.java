import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        ex01();
//        ex02();
//        ex03();
//        ex04();
//        ex05();
//        ex06();
//        ex61();
//        ex07();
//        ex71();
//        ex08();
//        ex09();
//        ex10();
//        ex11();
//        ex12();
//        ex13();
//        ex14();
//        ex15();
//        ex16();
//        ex17();
//        ex18();
//        ex19();
//        ex20();
//        ex21();
//        ex22();
//        ex23();
//        ex24();
//        ex25();
    }

    public static void ex01() {
        String Planeta = "Plutão";

        System.out.println(Planeta);
    }

    public static void ex02() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        String nome = sc.nextLine();

        System.out.println("Olá, " + nome);

        sc.close();
    }

    public static void ex03() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        String nome = sc.nextLine();

        System.out.print("Digite sua idade: ");
        int idade = sc.nextInt();

        System.out.println("Olá, " + nome + ", sua idade é " + idade);

        sc.close();
    }

    public static void ex04() {
//        areaQuadrado();
//        areaRetangulo();
//        areaTriangulo();
//        areaLosango();
//        areaTrapezio();
//        areaCirculo();
//        areaParalelogramo();
    }

    public static void areaQuadrado() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o lado: ");
        double lado = sc.nextDouble();

        double area = lado * lado;

        System.out.println("Área do quadrado: " + area);
    }

    public static void areaRetangulo() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a base: ");
        double base = sc.nextDouble();

        System.out.print("Digite a altura: ");
        double altura = sc.nextDouble();

        double area = base * altura;

        System.out.println("Área do retângulo: " + area);
    }

    public static void areaTriangulo() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a base: ");
        double base = sc.nextDouble();

        System.out.print("Digite a altura: ");
        double altura = sc.nextDouble();

        double area = (base * altura) / 2;

        System.out.println("Área do triângulo: " + area);
    }

    public static void areaLosango() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a diagonal maior: ");
        double diagonalMaior = sc.nextDouble();

        System.out.print("Digite a diagonal menor: ");
        double diagonalMenor = sc.nextDouble();

        double area = (diagonalMaior * diagonalMenor) / 2;

        System.out.println("Área do losango: " + area);
    }

    public static void areaTrapezio() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a base maior: ");
        double baseMaior = sc.nextDouble();

        System.out.print("Digite a base menor: ");
        double baseMenor = sc.nextDouble();

        System.out.print("Digite a altura: ");
        double altura = sc.nextDouble();

        double area = ((baseMaior + baseMenor) * altura) / 2;

        System.out.println("Área do trapézio: " + area);
    }

    public static void areaCirculo() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o raio: ");
        double raio = sc.nextDouble();

        double area = 3.14 * raio * raio;

        System.out.println("Área do círculo: " + area);
    }

    public static void areaParalelogramo() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a base: ");
        double base = sc.nextDouble();

        System.out.print("Digite a altura: ");
        double altura = sc.nextDouble();

        double area = base * altura;

        System.out.println("Área do retângulo: " + area);
    }

    public static void ex05() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um valor: ");
        double valor = sc.nextDouble();

        if (valor > 0) {
            System.out.println("O valor é positivo.");
        } else if (valor < 0) {
            System.out.println("O valor é negativo.");
        } else {
            System.out.println("O valor é neutro.");
        }
    }

    public static void ex06() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o primeiro valor: ");
        double v1 = sc.nextDouble();

        System.out.print("Digite o segundo valor: ");
        double v2 = sc.nextDouble();

        System.out.print("Digite o terceiro valor: ");
        double v3 = sc.nextDouble();

        double maior = v1;

        if (v2 > maior) {
            maior = v2;
        }

        if (v3 > maior) {
            maior = v3;
        }

        System.out.println("O maior valor é: " + maior);
    }

    public static void ex61() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o primeiro valor: ");
        double v1 = sc.nextDouble();

        System.out.print("Digite o segundo valor: ");
        double v2 = sc.nextDouble();

        System.out.print("Digite o terceiro valor: ");
        double v3 = sc.nextDouble();

        System.out.print("Digite o quarto valor: ");
        double v4 = sc.nextDouble();

        double maior = v1;

        if (v2 > maior) {
            maior = v2;
        }

        if (v3 > maior) {
            maior = v3;
        }

        if (v4 > maior) {
            maior = v4;
        }

        System.out.println("O maior valor é: " + maior);
    }

    public static void ex07() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o primeiro valor: ");
        double v1 = sc.nextDouble();

        System.out.print("Digite o segundo valor: ");
        double v2 = sc.nextDouble();

        System.out.print("Digite o terceiro valor: ");
        double v3 = sc.nextDouble();

        double menor = v1;

        if (v2 < menor) {
            menor = v2;
        }

        if (v3 < menor) {
            menor = v3;
        }

        double soma = v1 + v2 + v3 - menor;

        System.out.println("A soma dos dois maiores é: " + soma);
    }

    public static void ex71() {
        Scanner sc = new Scanner(System.in);

        double maior;
        double segundoMaior;

        System.out.print("Digite o 1º valor: ");
        double valor = sc.nextDouble();

        maior = valor;

        System.out.print("Digite o 2º valor: ");
        valor = sc.nextDouble();

        if (valor > maior) {
            segundoMaior = maior;
            maior = valor;
        } else {
            segundoMaior = valor;
        }

        int contador = 3;

        while (contador <= 5) {
            System.out.print("Digite o " + contador + "º valor: ");
            valor = sc.nextDouble();

            if (valor > maior) {
                segundoMaior = maior;
                maior = valor;
            } else if (valor > segundoMaior) {
                segundoMaior = valor;
            }

            contador++;
        }

        double soma = maior + segundoMaior;

        System.out.println("A soma dos dois maiores é: " + soma);
    }

    public static void ex08() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o primeiro valor: ");
        double valor1 = sc.nextDouble();

        System.out.print("Digite o segundo valor: ");
        double valor2 = sc.nextDouble();

        while (valor2 <= 0) {
            System.out.println("O segundo valor deve ser maior que zero.");
            System.out.print("Digite novamente o segundo valor: ");
            valor2 = sc.nextDouble();
        }

        double resultado = valor1 / valor2;

        System.out.println("Resultado da divisão: " + resultado);
    }

    public static void ex09() {
        Scanner sc = new Scanner(System.in);

        double soma = 0;
        int contador = 1;

        while (contador <= 10) {
            System.out.print("Digite o " + contador + "º valor: ");
            double valor = sc.nextDouble();

            System.out.println("Valor informado: " + valor);

            soma = soma + valor;
            contador++;
        }

        double media = soma / 10;

        System.out.println("Média aritmética: " + media);
    }

    public static void ex10() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a primeira nota: ");
        double nota1 = sc.nextDouble();

        System.out.print("Digite a segunda nota: ");
        double nota2 = sc.nextDouble();

        System.out.print("Digite a terceira nota: ");
        double nota3 = sc.nextDouble();

        System.out.print("Digite a quarta nota: ");
        double nota4 = sc.nextDouble();

        double media = (nota1 + nota2 + nota3 + nota4) / 4;

        System.out.println("Média do semestre: " + media);

        if (media >= 6.0) {
            System.out.println("PARABÉNS! Você foi aprovado!");
        }
    }

    public static void ex11() {
        int contador = 30;

        while (contador >= 0) {
            System.out.println(contador);
            contador--;
        }

        System.out.println("EXPLOSÃO");
    }

    public static void ex12() {
        int numero = 10;

        while (numero >= 1) {
            System.out.println(numero);
            numero--;
        }
    }

    public static void ex13() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        int inicio = sc.nextInt();

        System.out.print("Digite o segundo número: ");
        int fim = sc.nextInt();

        int soma = 0;
        int quantidade = 0;
        int numero = inicio;

        while (numero <= fim) {
            soma = soma + numero;
            quantidade++;
            numero++;
        }

        double media = (double) soma / quantidade;

        System.out.println("Média aritmética: " + media);
    }

    public static void ex14() {
        Scanner sc = new Scanner(System.in);

        String resposta = "S";
        int aprovados = 0;

        while (resposta.equalsIgnoreCase("S")) {
            double soma = 0;
            int contador = 1;

            while (contador <= 6) {
                System.out.print("Digite a " + contador + "ª nota: ");
                double nota = sc.nextDouble();

                soma = soma + nota;
                contador++;
            }

            double media = soma / 6;

            System.out.println("Média final: " + media);

            if (media >= 6.5) {
                System.out.println("Aluno aprovado!");
                aprovados++;
            } else {
                System.out.println("Aluno reprovado.");
            }

            System.out.print("Calcular a média de outro aluno? Sim/Não: ");
            resposta = sc.next();
        }

        System.out.println("Quantidade de alunos aprovados: " + aprovados);
    }

    public static void ex15() {
        double anacleto = 1.50;
        double felisberto = 1.10;

        int anos = 0;

        while (felisberto <= anacleto) {
            anacleto = anacleto + 0.02;
            felisberto = felisberto + 0.03;
            anos++;
        }

        System.out.println("Serão necessários " + anos + " anos.");
    }

    public static void ex16() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o número total de eleitores: ");
        double totalEleitores = sc.nextDouble();

        System.out.print("Digite o número de votos brancos: ");
        double votosBrancos = sc.nextDouble();

        System.out.print("Digite o número de votos válidos: ");
        double votosValidos = sc.nextDouble();

        System.out.print("Digite o número de votos nulos: ");
        double votosNulos = sc.nextDouble();

        double percentualBrancos = (votosBrancos / totalEleitores) * 100;
        double percentualValidos = (votosValidos / totalEleitores) * 100;
        double percentualNulos = (votosNulos / totalEleitores) * 100;

        System.out.println("Percentual de votos brancos: " + percentualBrancos + "%");
        System.out.println("Percentual de votos válidos: " + percentualValidos + "%");
        System.out.println("Percentual de votos nulos: " + percentualNulos + "%");
    }

    public static void ex17() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o custo de fábrica do carro: ");
        double custoFabrica = sc.nextDouble();

        double distribuidor = custoFabrica * 0.28;
        double impostos = custoFabrica * 0.45;
        double custoFinal = custoFabrica + distribuidor + impostos;

        System.out.println("Custo de fábrica: R$ " + custoFabrica);
        System.out.println("Valor do distribuidor: R$ " + distribuidor);
        System.out.println("Valor dos impostos: R$ " + impostos);
        System.out.println("Custo final ao consumidor: R$ " + custoFinal);
    }

    public static void ex18() {
        Scanner sc = new Scanner(System.in);

        double salarioFixo = 5000.00;

        System.out.print("Digite o número de carros vendidos: ");
        int carrosVendidos = sc.nextInt();

        System.out.print("Digite o valor total das vendas: ");
        double valorTotalVendas = sc.nextDouble();

        System.out.print("Digite a comissão fixa por carro vendido: ");
        double comissaoPorCarro = sc.nextDouble();

        double totalComissaoCarros = carrosVendidos * comissaoPorCarro;
        double percentualVendas = valorTotalVendas * 0.05;
        double salarioFinal = salarioFixo + totalComissaoCarros + percentualVendas;

        System.out.println("Salário fixo: R$ " + salarioFixo);
        System.out.println("Carros vendidos: " + carrosVendidos);
        System.out.println("Comissão por carro: R$ " + comissaoPorCarro);
        System.out.println("Total de comissão por carros: R$ " + totalComissaoCarros);
        System.out.println("5% sobre o valor total das vendas: R$ " + percentualVendas);
        System.out.println("Salário final: R$ " + salarioFinal);

    }

    public static void ex19() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o lado A: ");
        double a = sc.nextDouble();

        System.out.print("Digite o lado B: ");
        double b = sc.nextDouble();

        System.out.print("Digite o lado C: ");
        double c = sc.nextDouble();

        if (a < b + c && b < a + c && c < a + b) {
            System.out.println("Os valores formam um triângulo.");
        } else {
            System.out.println("Os valores não formam um triângulo.");
        }

    }

    public static void ex20() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o nome do produto: ");
        String produto = sc.nextLine();

        System.out.print("Digite a quantidade adquirida: ");
        int quantidade = sc.nextInt();

        System.out.print("Digite o preço unitário: ");
        double precoUnitario = sc.nextDouble();

        double valorVenda = quantidade * precoUnitario;
        double percentualDesconto;

        if (quantidade <= 5) {
            percentualDesconto = 0.02;
        } else if (quantidade <= 10) {
            percentualDesconto = 0.03;
        } else {
            percentualDesconto = 0.05;
        }

        double valorDesconto = valorVenda * percentualDesconto;
        double imposto = valorVenda * 0.20;
        double totalPagar = valorVenda - valorDesconto + imposto;

        System.out.println("NOTA FISCAL");
        System.out.println("Produto: " + produto);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Preço unitário: R$ " + precoUnitario);
        System.out.println("Valor da venda: R$ " + valorVenda);
        System.out.println("Desconto: " + (percentualDesconto * 100) + "%");
        System.out.println("Valor do desconto: R$ " + valorDesconto);
        System.out.println("Imposto de 20%: R$ " + imposto);
        System.out.println("Total a pagar: R$ " + totalPagar);
    }

    public static void ex21() {
        Scanner sc = new Scanner(System.in);

        int anoAtual = 2026;

        System.out.print("Digite o código do empregado: ");
        int codigo = sc.nextInt();

        System.out.print("Digite o ano de nascimento: ");
        int anoNascimento = sc.nextInt();

        System.out.print("Digite o ano de ingresso na empresa: ");
        int anoIngresso = sc.nextInt();

        int idade = anoAtual - anoNascimento;
        int tempoTrabalho = anoAtual - anoIngresso;

        System.out.println("Código do empregado: " + codigo);
        System.out.println("Idade: " + idade);
        System.out.println("Tempo de trabalho: " + tempoTrabalho + " anos");

        if (idade >= 65 || tempoTrabalho >= 30 || idade >= 60 && tempoTrabalho >= 25) {
            System.out.println("Requerer aposentadoria");
        } else {
            System.out.println("Não requerer");
        }
    }

    public static void ex22() {
        int linha = 1;
        int numero = 1;

        while (linha <= 20) {
            System.out.print("(" + linha + ", ");

            int contador = 1;

            while (contador <= 10) {
                System.out.print(numero);

                if (contador < 10) {
                    System.out.print(", ");
                }

                numero++;
                contador++;
            }

            System.out.println(")");

            linha++;
        }


    }

    public static void ex23() {
        int linha = 1;

        while (linha <= 20) {
            System.out.print("(" + linha + ", ");

            int numero = 1;

            while (numero <= 10) {
                System.out.print(numero);

                if (numero < 10) {
                    System.out.print(", ");
                }

                numero++;
            }

            System.out.println(")");

            linha++;
        }
    }

    public static void ex24() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o número de horas trabalhadas no mês: ");
        double horasTrabalhadas = sc.nextDouble();

        System.out.print("Digite o salário por hora: ");
        double salarioHora = sc.nextDouble();

        double horasNormais = 160;
        double salarioTotal;

        if (horasTrabalhadas > horasNormais) {
            double horasExtras = horasTrabalhadas - horasNormais;
            double valorHoraExtra = salarioHora + (salarioHora * 0.50);

            salarioTotal = horasNormais * salarioHora + horasExtras * valorHoraExtra;

            System.out.println("Horas normais: " + horasNormais);
            System.out.println("Horas extras: " + horasExtras);
            System.out.println("Valor da hora extra: R$ " + valorHoraExtra);
        } else {
            salarioTotal = horasTrabalhadas * salarioHora;

            System.out.println("Horas trabalhadas: " + horasTrabalhadas);
            System.out.println("Não houve horas extras.");
        }

        System.out.println("Salário total: R$ " + salarioTotal);
    }

    public static void ex25() {
        Scanner sc = new Scanner(System.in);

        String[] valores = new String[12];

        int contador = 0;

        while (contador < 12) {
            System.out.print("Digite o " + (contador + 1) + "º valor: ");
            valores[contador] = sc.next();

            contador++;
        }

        System.out.print("Saída 1: ");

        int i = 11;

        while (i >= 0) {
            System.out.print(valores[i]);

            if (i > 0) {
                System.out.print(", ");
            }

            i--;
        }

        System.out.println();

        System.out.print("Saída 2: ");

        i = 11;

        while (i >= 0) {
            if (valores[i].matches("[0-9]+")) {
                System.out.print(valores[i] + " ");
            }

            i--;
        }

        System.out.print("- ");

        i = 11;

        while (i >= 0) {
            if (!valores[i].matches("[0-9]+")) {
                System.out.print(valores[i] + " ");
            }

            i--;
        }
    }

}