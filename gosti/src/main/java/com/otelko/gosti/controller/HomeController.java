package com.otelko.gosti.controller;

import com.otelko.gosti.model.Hotel;
import com.otelko.gosti.model.Room;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Controller
public class HomeController {

    @GetMapping("/home")
    public String home(Model model) {
        List<Hotel> hotels = createHotels();
        model.addAttribute("hotels", hotels);
        return "home";
    }

    public List<Hotel> createHotels() {
        List<Hotel> hotels = new ArrayList<>();


        Hotel h1 = new Hotel(1l,"Гранд Авеню", "ул. Ленина, 15", 4);
        h1.getRooms().add(new Room(1l,"Стандарт", 1, new BigDecimal("3500")));
        h1.getRooms().add(new Room(2l,"Люкс", 2, new BigDecimal("6000")));
        for (Room r : h1.getRooms()) r.setHotel(h1);
        hotels.add(h1);


        Hotel h2 = new Hotel(2l,"Отель Центральный", "пр. Ленина, 52", 5);
        h2.getRooms().add(new Room(3l,"Стандарт", 1, new BigDecimal("5200")));
        h2.getRooms().add(new Room(4l,"Полулюкс", 2, new BigDecimal("7800")));
        for (Room r : h2.getRooms()) r.setHotel(h2);
        hotels.add(h2);


        Hotel h3 = new Hotel(3l,"Хостел Урал", "ул. Вайнера, 10", 2);
        h3.getRooms().add(new Room(5l,"Койко-место", 1, new BigDecimal("850")));
        h3.getRooms().add(new Room(6l,"Двухместный", 2, new BigDecimal("1500")));
        for (Room r : h3.getRooms()) r.setHotel(h3);
        hotels.add(h3);

        return hotels;
    }
}
