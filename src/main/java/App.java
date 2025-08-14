import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        ValidateContato validateContato =  new ValidateContato();

        System.out.println("- - - Agenda Telefônica - - - ");
        int opcao = -1;

        do{
            System.out.println("1 - Cadastrar Novo Contato");
            System.out.println("2 - Listar Contatos");
            System.out.println("3 - Remover Contato");
            System.out.println("4 - Sair Contato");
            opcao = ler.nextInt();

            if (opcao == 1) {
                System.out.println("Digite o nome:");
                String nome = ler.next();
                System.out.println("Digite o contato:");
                String contato = ler.next();

                validateContato.validate(nome, contato);
                System.out.println("Contato cadastrado com sucesso!");
            }
            else if (opcao == 2) {


            }

            else if (opcao == 3 ) {

            }
        }
        while (opcao != 4);
    }
}
