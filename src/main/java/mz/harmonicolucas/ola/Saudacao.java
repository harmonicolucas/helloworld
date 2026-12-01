package mz.harmonicolucas.ola;

public final class Saudacao {
    private Saudacao() {
    }

    public static String cumprimentar(String nome) {
        if (nome == null || nome.isBlank()) {
            return "Ola";
        }
        return "Ola, " + nome.trim();
    }
}
