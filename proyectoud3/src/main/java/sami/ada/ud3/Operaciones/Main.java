package sami.ada.ud3.Operaciones;

import java.time.LocalDate;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import sami.ada.ud3.entidades.Persona;

public class Main {

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("miBD");

        EntityManager em = emf.createEntityManager();

        Persona persona1 = new Persona(100, "Pepito", "Calle Esclava del Señor SN", LocalDate.of(2000, 12, 31));

        EntityTransaction t = em.getTransaction();

        t.begin();

        em.persist(persona1);

        t.commit();

        em.close();
    }
}
