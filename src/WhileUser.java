import java.util.Scanner;

public class WhileUser {
    public static void main(String[] args) {
        Scanner op = new Scanner(System.in);
        String nome;
        System.out.println("Seja bem-vindo ao sistema de tabuada! ");

        do {
            System.out.println("Digite 1 para continuar ou 2 para sair: ");
            int op1 = op.nextInt();
            if (op1 == 1) {
                System.out.println("Opção 1 selecionada com sucesso!");
                System.out.println("Escreva seu nome: ");
                op.nextLine();
                 nome = op.nextLine();
                System.out.println("Olá: " + nome);
                LogicaTabuada();
            }else if (op1 == 2) {
                System.out.println("Obrigado por utilizar o nosso sistema, espero que tenha gostado");
                break;
        }
        }while (true);

    }

    public static void LogicaTabuada(){
        Scanner sc = new Scanner(System.in);
        int i = 0;
        int resultado = 1;
        System.out.println("Entre com qualquer numero da tabuada: ");
        int n1 = sc.nextInt();

        while(i <= 9){
            i++;
            resultado = n1 * i;
            System.out.println(n1 + "x" + i + " = " + resultado);

        }

    }

}
