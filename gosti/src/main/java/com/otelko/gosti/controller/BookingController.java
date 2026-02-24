package com.otelko.gosti.controller;

import com.otelko.gosti.model.Booking;
import com.otelko.gosti.model.Hotel;
import com.otelko.gosti.model.Room;
import com.otelko.gosti.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Controller
@RequestMapping("/booking")
public class BookingController {

    @Autowired
    private BookingRepository bookingRepository;

    private final HomeController homeController;

    public BookingController(HomeController homeController) {
        this.homeController = homeController;
    }

    @GetMapping
    public String bookingForm(@RequestParam Long hotelId,
                              @RequestParam Long roomId,
                              @RequestParam LocalDate checkIn,
                              @RequestParam LocalDate checkOut,
                              Model model) {

        Hotel hotel = homeController.createHotels().stream()
                .filter(h -> h.getId().equals(hotelId))
                .findFirst()
                .orElse(null);

        if (hotel == null) return "redirect:/home";

        Room room = hotel.getRooms().stream()
                .filter(r -> r.getId().equals(roomId))
                .findFirst()
                .orElse(null);

        if (room == null) return "redirect:/home";

        long nights = ChronoUnit.DAYS.between(checkIn, checkOut);
        BigDecimal totalPrice = room.getPricePerNight().multiply(BigDecimal.valueOf(nights));

        model.addAttribute("hotel", hotel);
        model.addAttribute("room", room);
        model.addAttribute("checkIn", checkIn);
        model.addAttribute("checkOut", checkOut);
        model.addAttribute("nights", nights);
        model.addAttribute("totalPrice", totalPrice);

        return "booking";
    }

    @PostMapping("/save")
    public String saveBooking(@RequestParam Long hotelId,
                              @RequestParam Long roomId,
                              @RequestParam String guestName,
                              @RequestParam String guestEmail,
                              @RequestParam String guestPhone,
                              @RequestParam LocalDate checkIn,
                              @RequestParam LocalDate checkOut,
                              @RequestParam BigDecimal totalPrice,
                              Model model) {

        Hotel hotel = homeController.createHotels().stream()
                .filter(h -> h.getId().equals(hotelId))
                .findFirst()
                .orElse(null);

        Room room = hotel.getRooms().stream()
                .filter(r -> r.getId().equals(roomId))
                .findFirst()
                .orElse(null);

        Booking booking = new Booking();
        booking.setGuestName(guestName);
        booking.setGuestEmail(guestEmail);
        booking.setGuestPhone(guestPhone);
        booking.setCheckInDate(checkIn);
        booking.setCheckOutDate(checkOut);
        booking.setTotalPrice(totalPrice);
        booking.setHotel(hotel);
        booking.setRoom(room);

        Booking saved = bookingRepository.save(booking);

        model.addAttribute("booking", saved);
        model.addAttribute("nights", ChronoUnit.DAYS.between(checkIn, checkOut));
        return "success";
    }
}
