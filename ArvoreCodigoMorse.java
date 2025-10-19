public class ArvoreCodigoMorse {

    private static final char[][][] TABELA_MORSE = {
        {{'A'}, {'.','-', '\0'}}, {{'B'}, {'-','.','.','.', '\0'}}, {{'C'}, {'-','.','-','.', '\0'}}, 
        {{'D'}, {'-','.','.','\0'}}, {{'E'}, {'.', '\0'}}, {{'F'}, {'.','.','-','.', '\0'}}, 
        {{'G'}, {'-','-','.', '\0'}}, {{'H'}, {'.','.','.','.', '\0'}}, {{'I'}, {'.','.', '\0'}}, 
        {{'J'}, {'.','-','-','-', '\0'}}, {{'K'}, {'-','.','-', '\0'}}, {{'L'}, {'.','-','.','.', '\0'}}, 
        {{'M'}, {'-','-', '\0'}}, {{'N'}, {'-','.', '\0'}}, {{'O'}, {'-','-','-', '\0'}},
        {{'P'}, {'.','-','-','.', '\0'}}, {{'Q'}, {'-','-','.','-', '\0'}}, {{'R'}, {'.','-','.', '\0'}}, 
        {{'S'}, {'.','.','.', '\0'}}, {{'T'}, {'-','\0'}}, {{'U'}, {'.','.','-', '\0'}}, 
        {{'V'}, {'.','.','.','-', '\0'}}, {{'W'}, {'.','-','-', '\0'}}, {{'X'}, {'-','.','.','-', '\0'}}, 
        {{'Y'}, {'-','.','-','-', '\0'}}, {{'Z'}, {'-','-','.','.', '\0'}},
        {{'1'}, {'.','-','-','-','-', '\0'}}, {{'2'}, {'.','.','-','-','-', '\0'}}, {{'3'}, {'.','.','.','-','-', '\0'}}, 
        {{'4'}, {'.','.','.','.','-', '\0'}}, {{'5'}, {'.','.','.','.','.', '\0'}}, {{'6'}, {'-','.','.','.','.', '\0'}}, 
        {{'7'}, {'-','-','.','.','.', '\0'}}, {{'8'}, {'-','-','-','.','.', '\0'}}, {{'9'}, {'-','-','-','-','.', '\0'}}, 
        {{'0'}, {'-','-','-','-','-','\0'}}
    };
    private static final int TOTAL_SIMBOLOS = 36;


    private final Node raiz;

    public ArvoreCodigoMorse() {
        this.raiz = new Node();
        this.montarArvore();
    }

    private void montarArvore() {

        for (int i = 0; i < TOTAL_SIMBOLOS; i++) {
            char caractereAtual = TABELA_MORSE[i][0][0];
            char[] codigo = TABELA_MORSE[i][1];
            Node atual = this.raiz;

            int indexer = 0;
            char simboloAtual;
            while (codigo[indexer] != '\0') {
                simboloAtual = codigo[indexer];

                if (simboloAtual == '.') {

                    if (atual.getEsquerdo() == null) {
                        atual.setEsquerdo(new Node());
                    }
                    atual = atual.getEsquerdo();

                } 
                else if (simboloAtual == '-') {
                    
                    if (atual.getDireito() == null) {
                        atual.setDireito(new Node());
                    }
                    atual = atual.getDireito();

                }

                indexer ++;
            }

            atual.setCaractere(caractereAtual);

        }

    }

    public void removerCaractere(char caractere) {

        int index_na_tabela = -1;
        int contador = 0;
        boolean caractere_encontrado = false;
        while (!caractere_encontrado && contador < TOTAL_SIMBOLOS) {

            if (TABELA_MORSE[contador][0][0] == caractere) {
                index_na_tabela = contador;
                caractere_encontrado = true;
            }

            contador ++;
        }

        if (!caractere_encontrado) {

            System.out.println("O valor inserido nao esta na tabela!");

        } 
        else {
            
            char[] codigo = TABELA_MORSE[index_na_tabela][1];
            Node atual = this.raiz;
            char simboloAtual;
            int indexer = 0;
            while (codigo[indexer] != '\0') {

                simboloAtual = codigo[indexer];

                if (simboloAtual == '.') {
                    atual = atual.getEsquerdo();
                }
                else if (simboloAtual == '-') {
                    atual = atual.getDireito();
                }

                indexer ++;
            }

            char caractere_removido = atual.getCaractere();
            atual.setCaractere('\0');
            System.out.println("O caractere " + caractere_removido + " foi removido da arvore!");
                
        }

    }

    public void imprimirArvore() {
        System.out.println("###### INICIANDO IMPRESSAO DA ARVORE ######\n");
        this.impressaoRecursivaArvore(this.raiz, 0);
    }

    private void impressaoRecursivaArvore(Node atual, int nivel) {
        if (atual == null) {return;}

        for (int i = 0; i < nivel; i++) {System.out.print("    ");}

        if (atual.getCaractere() == '\0') {
            System.out.println('*');
        } else {
            System.out.println(atual.getCaractere());
        }

        impressaoRecursivaArvore(atual.getEsquerdo(), nivel + 1);
        impressaoRecursivaArvore(atual.getDireito(), nivel + 1);
    }

    public String buscarCaminho(char caractere) {
        String caminho = buscarCaminhoRecursivo(this.raiz, caractere, "");
        if (caminho == null) {
            System.out.println("Caractere '" + caractere + "' nao encontrado na árvore.");
            return null;
        } else {
            System.out.println("Caminho ate '" + caractere + "': " + caminho);
            return caminho;
        }
    }

    private String buscarCaminhoRecursivo(Node atual, char caractere, String caminhoAtual) {
        if (atual == null) return null;

        if (atual.getCaractere() == caractere) return caminhoAtual;

        String esquerda = buscarCaminhoRecursivo(atual.getEsquerdo(), caractere, caminhoAtual + ".");
        if (esquerda != null) return esquerda;

        String direita = buscarCaminhoRecursivo(atual.getDireito(), caractere, caminhoAtual + "-");
        if (direita != null) return direita;

        return null;
    }

    public String buscarCaminhoBruto(char caractere) {
    return buscarCaminhoRecursivo(this.raiz, caractere, "");
    }


    private static class Node {

        private Node esquerdo;
        private Node direito;
        private char caractere;

        public Node() {
            this.esquerdo = null;
            this.direito = null;
            this.caractere = '\0';
        }

        public void setCaractere(char caractere) {
            this.caractere = caractere;
        }

        public char getCaractere() {
            return this.caractere;
        }

        public void setEsquerdo(Node no) {
            this.esquerdo = no;
        }

        public void setDireito(Node no) {
            this.direito = no;
        }

        public Node getEsquerdo() {
            return this.esquerdo;
        }

        public Node getDireito() {
            return this.direito;
        }

    }

}