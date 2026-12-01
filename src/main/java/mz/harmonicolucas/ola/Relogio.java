package mz.harmonicolucas.ola;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public final class Relogio {
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern(
        "d 'de' MMMM 'de' yyyy",
        Locale.of("pt", "PT")
    );

    private Relogio() {
    }

    public static String porExtenso(LocalDate data) {
        return FORMATO.format(data);
    }
}
