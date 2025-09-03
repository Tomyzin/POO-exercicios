public class ContadorCaracter {

    public static int contarCaracter(String texto, char caractere) {
        int contagem = 0;

        for (int i = 0; i < texto.length(); i++) {
            if (texto.charAt(i) == caractere) {
                contagem++;
            }
        }

        return contagem;
    }

    public static void main(String[] args) {
        String frase = "banana";
        char letra = 'a';

        int resultado = contarCaracter(frase, letra);
        System.out.println("O caractere '" + letra + "' aparece " + resultado + " vezes.");
    }
}
