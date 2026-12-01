package mz.harmonicolucas.ola;

public final class Aplicacao {
    private Aplicacao() {
    }

    public static void main(String[] args) {
        String nome = args.length == 0 ? "mundo" : args[0];
        System.out.println(Saudacao.cumprimentar(nome));
    }
}
