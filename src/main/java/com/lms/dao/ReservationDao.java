package com.lms.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.lms.entity.Reservation;

@Repository
public class ReservationDao {

    @Autowired
    private SessionFactory sessionFactory;

    // =============================
    // SAVE
    // =============================

    public void saveReservation(Reservation reservation) {

        Session session = sessionFactory.getCurrentSession();

        session.persist(reservation);
    }

    // =============================
    // GET ALL
    // =============================

    public List<Reservation> getAllReservations() {

        Session session = sessionFactory.getCurrentSession();

        return session.createQuery(
                "from Reservation order by reservationId desc",
                Reservation.class
        ).getResultList();
    }

    // =============================
    // GET BY ID
    // =============================

    public Reservation getReservationById(int id) {

        Session session = sessionFactory.getCurrentSession();

        return session.get(
                Reservation.class,
                id
        );
    }

    // =============================
    // UPDATE
    // =============================

    public void updateReservation(
            Reservation reservation) {

        Session session = sessionFactory.getCurrentSession();

        session.merge(reservation);
    }

    // =============================
    // DELETE
    // =============================

    public void deleteReservation(int id) {

        Session session = sessionFactory.getCurrentSession();

        Reservation reservation =
                session.get(
                        Reservation.class,
                        id
                );

        if (reservation != null) {

            session.remove(reservation);
        }
    }

    // =============================
    // STUDENT RESERVATIONS
    // =============================

    public List<Reservation> getReservationsByStudent(
            int studentId) {

        Session session = sessionFactory.getCurrentSession();

        return session.createQuery(
                "from Reservation r " +
                "where r.student.studentId = :studentId " +
                "order by r.reservationId desc",
                Reservation.class
        )
        .setParameter("studentId", studentId)
        .getResultList();
    }
}