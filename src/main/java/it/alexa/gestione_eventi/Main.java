package it.alexa.gestione_eventi;

import java.time.LocalDate;

public class Application {

    public static void main(String[] args) {

        EventoDAO dao = new EventoDAO();

        Evento evento = new Evento(
                "Concerto Rock",
                LocalDate.of(2026, 6, 20),
                "Concerto all'aperto",
                TipoEvento.PUBBLICO,
                5000
        );

        dao.save(evento);

        Evento eventoLetto = dao.getById(1L);
        System.out.println(eventoLetto.getTitolo());
    }
}
