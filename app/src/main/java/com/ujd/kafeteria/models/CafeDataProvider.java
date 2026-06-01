package com.ujd.kafeteria.models;

import com.ujd.kafeteria.R;
import java.util.ArrayList;
import java.util.List;

public class CafeDataProvider {
    public static List<Cafe> getCafes() {
        List<Cafe> cafes = new ArrayList<>();

        // Kofeina Cafe
        List<Drink> kofeinaDrinks = new ArrayList<>();
        kofeinaDrinks.add(new Drink("k_d1", "Espresso", 8.50, "Klasyczne włoskie espresso przygotowywane z mieszanki starannie wyselekcjonowanych ziaren Arabiki i Robusty. Intensywny smak i wyrazisty aromat.", R.drawable.coffe_icon_2));
        kofeinaDrinks.add(new Drink("k_d2", "Cappuccino", 14.00, "Połączenie espresso, spienionego mleka i delikatnej mlecznej pianki. Klasyka w najlepszym wydaniu.", R.drawable.coffe_icon_2));
        kofeinaDrinks.add(new Drink("k_d3", "Latte macchiato", 17.00, "Warstwowa kawa mleczna z aksamitną pianką i subtelnym smakiem espresso.", R.drawable.coffe_icon_2));
        kofeinaDrinks.add(new Drink("k_d4", "Mocha", 19.00, "Połączenie espresso, gorącej czekolady i mleka, wykończone bitą śmietaną.", R.drawable.coffe_icon_2));
        kofeinaDrinks.add(new Drink("k_d5", "Herbata owocowa", 10.00, "Kompozycja suszonych owoców i hibiskusa o przyjemnym, naturalnym aromacie.", R.drawable.coffe_icon_2));

        List<Snack> kofeinaSnacks = new ArrayList<>();
        kofeinaSnacks.add(new Snack("k_s1", "Croissant z czekoladą", 7.00, "Świeżo wypiekany, tradycyjny francuski rogalik maślany z obfitym nadzieniem z gęstej czekolady belgijskiej.", R.drawable.food_icon));
        kofeinaSnacks.add(new Snack("k_s2", "Domowy sernik", 14, "Kremowy sernik na kruchym maślanym spodzie, przygotowywany według tradycyjnej, domowej receptury.", R.drawable.cookie_icon));
        kofeinaSnacks.add(new Snack("k_s3", "Muffin jagodowy", 8.00, "Tradycyjna puszysta babeczka z dodatkiem leśnych jagód, posypana chrupiącą kruszonką. Idealna przekąska do kawy.", R.drawable.cookie_icon));
        kofeinaSnacks.add(new Snack("k_s4", "Kanapka z łososiem", 17.00, "Wypiekana na miejscu bagietka wieloziarnista, wędzony łosoś, serek śmietankowy, świeży koperek oraz chrupiący ogórek.", R.drawable.food_icon_2));

        Location kofeinaLocation = new Location("k_l1", "Kofeina Cafe", "ul. Jasnogórska 28, 42-202 Częstochowa", "Codziennie 08:00-20:00", 50.8159, 19.1172);

        cafes.add(new Cafe("c1", "Kofeina Cafe", "Kofeina Cafe to przytulna kawiarnia w centrum Częstochowy, stworzona z myślą o osobach, które lubią spokojną atmosferę, dobrą kawę i domowe przekąski.", kofeinaDrinks, kofeinaSnacks, kofeinaLocation, R.drawable.kofeina_cafe));

        // Aroma Corner
        List<Drink> aromaDrinks = new ArrayList<>();
        aromaDrinks.add(new Drink("a_d1", "Flat white", 16.00, "Podwójne espresso z aksamitnie spienionym mlekiem dla miłośników intensywnego smaku kawy.", R.drawable.coffe_icon_2));
        aromaDrinks.add(new Drink("a_d2", "Vanilla latte", 18.00, "Delikatne latte ze słodkim syropem waniliowym.", R.drawable.coffe_icon_2));
        aromaDrinks.add(new Drink("a_d3", "Caramel cappuccino", 17.00, "Klasyczne cappuccino z dodatkiem syropu karmelowego.", R.drawable.coffe_icon_2));
        aromaDrinks.add(new Drink("a_d4", "Gorąca czekolada", 18.00, "Gęsta czekolada przygotowywana na bazie prawdziwej czekolady deserowej.", R.drawable.glass_icon));
        aromaDrinks.add(new Drink("a_d5", "Herbata jaśminowa", 13.00, "Aromatyczna zielona herbata z kwiatową nutą jaśminu.", R.drawable.coffe_icon_2));

        List<Snack> aromaSnacks = new ArrayList<>();
        aromaSnacks.add(new Snack("a_s1", "Szarlotka", 13.00, "Domowe ciasto jabłkowe z cynamonem.", R.drawable.cookie_icon));
        aromaSnacks.add(new Snack("a_s2", "Wege wrap", 19.00, "Pełnoziarnista tortilla z grillowanymi warzywami i hummusem.", R.drawable.food_icon_2));
        aromaSnacks.add(new Snack("a_s3", "Tost z awokado", 18.50, "Chrupiący chleb na zakwasie, kremowe guacamole z dojrzałego awokado, jajko w koszulce, płatki chilli, kiełki rzodkiewki.", R.drawable.food_icon_2));

        Location aromaLocation = new Location("a_l1", "Aroma Corner", "Aleja Najświętszej Maryi Panny 47, 42-217 Częstochowa", "Codziennie 06:00-21:00", 50.8118, 19.1121);

        cafes.add(new Cafe("c2", "Aroma Corner", "Kameralna atmosfera, starannie dobrane menu oraz wysoka jakość składników sprawiają, że Aroma Corner to idealne miejsce na spokojne śniadanie lub popołudniową przerwę.", aromaDrinks, aromaSnacks, aromaLocation, R.drawable.aroma_corner));

        // Przystanek kawa
        List<Drink> przystanekDrinks = new ArrayList<>();
        przystanekDrinks.add(new Drink("p_d1", "Gorąca czekolada", 16.00, "Gęsta, aksamitna czekolada podawana na gorąco z dodatkiem puszystej bitej śmietany i posypką z mlecznej czekolady.", R.drawable.glass_icon));
        przystanekDrinks.add(new Drink("p_d2", "Herbata zimowa", 16.50, "Napar z czarnej liściastej herbaty z dodatkiem plastrów świeżej pomarańczy, cytryny, goździków, korzenia imbiru i miodu lipowego.", R.drawable.coffe_icon_2));
        przystanekDrinks.add(new Drink("p_d3", "Espresso doppio", 8.50, "Podwójna porcja espresso o intensywnym smaku i aromacie.", R.drawable.coffe_icon_2));
        przystanekDrinks.add(new Drink("p_d4", "Iced latte", 17.00, "Schłodzone latte podawane z kostkami lodu.", R.drawable.coffe_icon_2));
        przystanekDrinks.add(new Drink("p_d5", "Orzechowe latte", 18.00, "Kawa mleczna z dodatkiem syropu orzechowego.", R.drawable.coffe_icon_2));

        List<Snack> przystanekSnacks = new ArrayList<>();
        przystanekSnacks.add(new Snack("p_s1", "Szarlotka na ciepło z lodami", 13.00, "Pieczone jabkka z cynamonem pod chrupiącą kruszonką, serwowane na ciepło z gałką rzemieślniczych lodów waniliowych.", R.drawable.cookie_icon));
        przystanekSnacks.add(new Snack("p_s2", "Brownie czekoladowe", 12.00, "Mocno czekoladowe, wilgotne ciasto. Idealne dla miłośników intensywnej czekolady.", R.drawable.cookie_icon));
        przystanekSnacks.add(new Snack("p_s3", "Puszyste pancakes", 16.00, "Puszyste naleśniki podawane z syropem klonowym, bitą śmietaną oraz świeżymi owocami sezonowymi.", R.drawable.cookie_icon));
        przystanekSnacks.add(new Snack("p_s4", "Tosty z mozzarellą", 15.00, "Chrupiące tosty z mozzarellą i pomidorami.", R.drawable.food_icon_2));
        przystanekSnacks.add(new Snack("p_s5", "Muffin malinowy", 8.00, "Tradycyjna puszysta babeczka z dodatkiem malin, posypana chrupiącą kruszonką.", R.drawable.cookie_icon));

        Location przystanekLocation = new Location("p_l1", "Przystanek kawa", "ul. Dekabrystów 15, 42-218 Częstochowa", "Codziennie 07:00-20:00", 50.8174, 19.1105);

        cafes.add(new Cafe("c3", "Przystanek kawa", "Szybka obsługa, wysokiej jakości kawa oraz szeroki wybór przekąsek sprawiają, że to miejsce to idealny przystanek przed pracą, uczelnią lub podczas spaceru po mieście.", przystanekDrinks, przystanekSnacks, przystanekLocation, R.drawable.przystanek_kawa));

        return cafes;
    }
}
