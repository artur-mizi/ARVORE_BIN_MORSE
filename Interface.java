import java.util.Scanner;

public class Interface {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        ArvoreCodigoMorse arvore = new ArvoreCodigoMorse();

        int opcao = 0;

        while(opcao != 5) {

            System.out.println("\n - MENU ARVORE CODIGO MORSE -");
            System.out.println("1 - Imprimir arvore");
            System.out.println("2 - Buscar caminho de um caractere");
            System.out.println("3 - Converter mensagem para morse");
            System.out.println("4 - Remover caractere da arvore");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma opcao: ");

            opcao = teclado.nextInt();
            teclado.nextLine();

            if(opcao == 1) {

                arvore.imprimirArvore();

            } 
            
            else if (opcao == 2) {

                System.out.print("Digite um caractere: ");
                String texto = teclado.nextLine();

                if (texto.length() > 0) {
                    char c = texto.charAt(0);
                    arvore.buscarCaminho(c);
                } 
                
                else {
                    System.out.println("Entrada invalida!");
                }

            } 
            
            else if(opcao == 3) {

                System.out.print("Digite a mensagem: ");
                String texto = teclado.nextLine();
                int i = 0;

                System.out.println("\nCaminhos encontrados:\n");

                while(i < texto.length()) {

                    char c = texto.charAt(i);

                    if((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') || (c >= '0' && c <= '9')) {

                        if(c >= 'a' && c <= 'z') {
                            c = (char)(c - 32);
                        }

                        String caminho = arvore.buscarCaminhoBruto(c);

                        if(caminho == null) {
                            System.out.println(c + " : (nao encontrado)");
                        } 
                        
                        else {
                            System.out.println(c + " : " + caminho);
                        }

                    } 
                    
                    else if(c == ' '){
                        System.out.println(" ");
                    }

                    else {
                        System.out.println(c + " : (ignorado, caractere invalido)");
                    }

                    i = i + 1;
                }

            } 

            else if(opcao == 4){
                System.out.print("Escolha um caractere para remover: ");
                String texto = teclado.nextLine();

                if (texto.length() > 0) {
                    char c = texto.charAt(0);
                    arvore.removerCaractere(c);

                }

                else{
                    System.out.println("Entrada invalida!");
                }
            }
            
            else if(opcao == 5) {

                System.out.println("Encerrando o programa...");

            } 
            
            else {

                System.out.println("Opcao invalida!");
            }
        }

        teclado.close();
    }
}
