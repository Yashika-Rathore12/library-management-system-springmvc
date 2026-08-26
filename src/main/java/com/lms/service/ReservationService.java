package com.lms.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.lms.dao.ReservationDao;
import com.lms.entity.Reservation;

@Service
@Transactional
public class ReservationService {

    @Autowired
    private ReservationDao reservationDao;

    // =============================
    // SAVE
    // =============================

    public void saveReservation(
            Reservation reservation) {

        reservationDao.saveReservation(reservation);
    }

    // =============================
    // GET ALL
    // =============================

    public List<Reservation> getAllReservations() {

        return reservationDao.getAllReservations();
    }

    // =============================
    // GET BY ID
    // =============================

    public Reservation getReservationById(int id) {

        return reservationDao.getReservationById(id);
    }

    // =============================
    // UPDATE
    // =============================

    public void updateReservation(
            Reservation reservation) {

        Reservation existing =
                reservationDao.getReservationById(
                        reservation.getReservationId()
                );

        if (existing != null) {

            existing.setReservationDate(
                    reservation.getReservationDate()
            );

            existing.setStatus(
                    reservation.getStatus()
            );

            existing.setStudent(
                    reservation.getStudent()
            );

            existing.setBook(
                    reservation.getBook()
            );

            reservationDao.updateReservation(existing);
        }
    }

    // =============================
    // DELETE
    // =============================

    public void deleteReservation(int id) {

        reservationDao.deleteReservation(id);
    }

    // =============================
    // STUDENT RESERVATIONS
    // =============================

    public List<Reservation> getReservationsByStudent(
            int studentId) {

        return reservationDao.getReservationsByStudent(
                studentId
        );
    }

    // =============================
    // CREATE RESERVATION
    // =============================

    public void reserveBook(
            Reservation reservation) {

        reservation.setReservationDate(
                LocalDate.now()
        );

        reservation.setStatus(
                "RESERVED"
        );

        reservationDao.saveReservation(
                reservation
        );
    }

    // =============================
    // CANCEL RESERVATION
    // =============================

    public void cancelReservation(int id) {

        Reservation reservation =
                reservationDao.getReservationById(id);

        if (reservation != null) {

            reservation.setStatus(
                    "CANCELLED"
            );

            reservationDao.updateReservation(
                    reservation
            );
        }
    }
}