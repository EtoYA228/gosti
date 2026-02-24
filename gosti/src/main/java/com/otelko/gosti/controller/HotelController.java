package com.otelko.gosti.controller;

import com.otelko.gosti.model.Hotel;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.LocalDate;

@Controller
public class HotelController {

    private final HomeController homeController;

    public HotelController(HomeController homeController) {
        this.homeController = homeController;
    }

    @GetMapping("/hotel/{id}")
    public String hotel(@PathVariable Long id, Model model) {
        Hotel hotel = homeController.createHotels().stream()
                .filter(h -> h.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (hotel == null) {
            return "redirect:/home";
        }


        LocalDate checkIn = LocalDate.now().plusDays(1);
        LocalDate checkOut = checkIn.plusDays(3);

        model.addAttribute("hotel", hotel);
        model.addAttribute("checkIn", checkIn);
        model.addAttribute("checkOut", checkOut);
        return "hotel";
    }
}
