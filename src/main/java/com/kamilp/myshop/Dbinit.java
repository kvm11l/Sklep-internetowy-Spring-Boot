package com.kamilp.myshop;

import com.kamilp.myshop.model.Item;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import com.kamilp.myshop.repository.ItemRepository;

import java.math.BigDecimal;
import java.util.List;

@Configuration // adnotacja oznaczająca że klasa jest konfiguracją Springa
public class Dbinit implements CommandLineRunner { // klasa implementująca interfejs CommandLineRunner, która pozwala na uruchomienie dodatkowego kodu podczas startu aplikacji

    private final ItemRepository itemRepository; // repozytorium przedmiotów

    @Autowired // adnotacja oznaczająca wstrzykiwanie zależności przez konstruktor
    public Dbinit(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    @Override
    public void run(String... args) throws Exception { // metoda wywoływana podczas startu aplikacji
        itemRepository.saveAll(List.of(                 // zapis listy przedmiotów do bazy danych
                new Item("10353 Williams Racing FW14B i Nigel Mansell - KLOCKI LEGO ICONS", new BigDecimal("275.00"), "https://planetaklockow.pl/userdata/public/gfx/40630/10353_Box1_v29.jpg"),
                new Item("10330 McLaren MP4/4 i Ayrton Senna - KLOCKI LEGO ICONS", new BigDecimal("285.00"), "https://planetaklockow.pl/userdata/public/gfx/37164/LEGO-10330-Technic-McLaren-MP44-i-Ayrton-Senna.jpg"),
                new Item("10318 CONCORD - KLOCKI LEGO ICONS", new BigDecimal("870.00"), "https://a.allegroimg.com/original/118721/744100f04e2aaa08e9584dabb062/LEGO-ICONS-10318-CONCORD"),
                new Item("10313 BUKIET Z POLNYCH KWIATÓW (Wildflower Bouquet) KLOCKI LEGO ICONS", new BigDecimal("185.00"),"https://eurotoys.pl/images/magicznezabawk/177000-178000/Lego-ICONS-10313-Bukiet-z-polnych-kwiatow_%5B177925%5D_1200.jpg"),
                new Item("10341 Rakieta SLS NASA Artemis - KLOCKI LEGO ICONS", new BigDecimal("1090.00"), "https://promoklocki.pl/media/10341/lego-10341.jpg")
        ));
    }
}
