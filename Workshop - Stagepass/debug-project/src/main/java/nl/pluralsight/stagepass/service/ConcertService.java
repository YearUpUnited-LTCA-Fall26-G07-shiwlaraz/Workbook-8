package nl.pluralsight.stagepass.service;

import nl.pluralsight.stagepass.model.Booking;
import nl.pluralsight.stagepass.model.Concert;
import nl.pluralsight.stagepass.model.ConcertSummary;
import nl.pluralsight.stagepass.repository.ConcertRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import nl.pluralsight.stagepass.repository.BookingRepository;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class ConcertService {

    private final ConcertRepository concertRepository;
    private final BookingRepository bookingRepository;

    public ConcertService(ConcertRepository concertRepository,
                          BookingRepository bookingRepository) {
        this.concertRepository = concertRepository;
        this.bookingRepository = bookingRepository;
    }

    public List<Concert> getAllConcerts() {
        return concertRepository.findAll();
    }

    public Optional<Concert> getConcertById(Long id) {
        return concertRepository.findById(id);
    }

    public Concert createConcert(Concert concert) {
        return concertRepository.save(concert);
    }

    public Optional<Concert> updateConcert(Long id, Concert updatedConcert) {
        return concertRepository.findById(id).map(existing -> {
            existing.setTitle(updatedConcert.getTitle());
            existing.setDate(updatedConcert.getDate());
            existing.setArtist(updatedConcert.getArtist());
            existing.setVenue(updatedConcert.getVenue());
            existing.setTotalSeats(updatedConcert.getTotalSeats());
            existing.setAvailableSeats(updatedConcert.getAvailableSeats());
            existing.setTicketPrice(updatedConcert.getTicketPrice());
            return concertRepository.save(existing);
        });
    }

    public boolean deleteConcert(Long id) {
        if (concertRepository.existsById(id)) {
            concertRepository.deleteById(id);
            return true;
        }
        return false;
    }
    // FEAT-02 - Search Concerts by Artist
    public List<Concert> getConcertByArtist(Long artistId) {
        return concertRepository.findByArtistId(artistId);
    }
    // FEAT-03 – Upcoming Concerts Filter
    public List<Concert> getUpcomingConcerts () {
        return concertRepository.findByDateAfterOrderByDateAsc(LocalDate.now());

    }
    // FEAT-04 — Concert Booking Summary
    public ConcertSummary getConcertSummary(Long id) {
        Concert concert = concertRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Concert not found"));
        List<Booking> bookings = bookingRepository.findByConcertId(id);

        int seatsBooked = 0;
        BigDecimal totalRevenue = BigDecimal.ZERO;

        for (Booking booking : bookings) {
            seatsBooked += booking.getNumberOfTickets();
            totalRevenue = totalRevenue.add(booking.getTotalPrice());
        }
        return new ConcertSummary(concert.getId(), concert.getTitle(), concert.getTotalSeats(),
                seatsBooked, concert.getAvailableSeats(), totalRevenue
        );

    }


}
