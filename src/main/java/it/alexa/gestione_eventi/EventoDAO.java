package it.alexa.gestione_eventi;

import it.alexa.gestione_eventi.entities.Evento;
import it.alexa.gestione_eventi.utils.JpaUtil;
import jakarta.persistence.EntityManager;

public class EventoDAO {

    public void save(Evento evento) {
        EntityManager em = JpaUtil.getEntityManagerFactory().createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(evento);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public Evento getById(Long id) {
        EntityManager em = JpaUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.find(Evento.class, id);
        } finally {
            em.close();
        }
    }
}
