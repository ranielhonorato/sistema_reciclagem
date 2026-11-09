package util;

public class Modificar {
    public Modificar(){}

    public static void quebrarPorPalavras(String texto, int limite) {
        StringBuilder linha = new StringBuilder();

        for (String palavra : texto.split(" ")) {
            if (linha.length() + palavra.length() + 1 > limite) {
                System.out.println(linha);
                linha.setLength(0);
            }
            if (linha.length() > 0) linha.append(" ");
            linha.append(palavra);
        }
        if (linha.length() > 0) System.out.println(linha);
    }


    public static void limparConsole() {
    try {
        String os = System.getProperty("os.name").toLowerCase();

        if (os.contains("win")) {
            new ProcessBuilder("cmd", "/c", "cls")
                .inheritIO()
                .start()
                .waitFor();
        } else {
            System.out.print("\033[H\033[2J");
            System.out.flush();
        }
    } catch (Exception e) {
        for (int i = 0; i < 50; i++) System.out.println();
    }
}
}
