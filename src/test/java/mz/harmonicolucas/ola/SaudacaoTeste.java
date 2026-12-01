package mz.harmonicolucas.ola;

import java.time.LocalDate;

public final class SaudacaoTeste {
    private SaudacaoTeste() {
    }

    public static void main(String[] args) {
        exigir("Ola, Lucas".equals(Saudacao.cumprimentar(" Lucas ")), "nome");
        exigir("Ola".equals(Saudacao.cumprimentar("   ")), "vazio");
        exigir("Ola".equals(Saudacao.cumprimentar(null)), "nulo");
        String texto = Relogio.porExtenso(LocalDate.of(2022, 3, 6));
        exigir(texto.contains("2022") && texto.toLowerCase().contains("mar"), "data " + texto);
        System.out.println("helloworld ok");
    }

    private static void exigir(boolean ok, String mensagem) {
        if (!ok) {
            throw new AssertionError(mensagem);
        }
    }
}
