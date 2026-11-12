package cli.ListenerCollection;

import EventSystem.CakeEventListener;
import EventSystem.Events.ReadKuchenEvent;
import EventSystem.ReadChoices;
import domainLogic.KuchenImpl;
import domainLogic.Kuchenoperation;
import kuchen.Allergen;
import kuchen.Sorten;
import verwaltung.Hersteller;

import java.util.List;
import java.util.Set;

public class ReadKuchenListener  implements CakeEventListener<ReadKuchenEvent> {
    private final Kuchenoperation k;

    public ReadKuchenListener(Kuchenoperation k) {
        this.k = k;
    }

    @Override
    public void onCakeEvent(ReadKuchenEvent event) {
        List<KuchenImpl> list;
        Set<Allergen> allergen;
        Sorten sorten;
        switch (event.getChoice()){
            case Kremkuchen:
                sorten = Sorten.Kremkuchen;
                list =k.auflisten2(sorten);
                kuchenAusgabe(list);
                break;
            case ReadChoices.Obsttorte:
                sorten = Sorten.Obsttorte;
                list =k.auflisten2(sorten);
                kuchenAusgabe(list);
                break;
            case ReadChoices.Obstkuchen:
                sorten = Sorten.Obstkuchen;
                list =k.auflisten2(sorten);
                kuchenAusgabe(list);
                break;
            case ReadChoices.AlleKuchen:
                list = List.of(k.auflisten2());
                kuchenAusgabe(list);
                break;
            case ReadChoices.Hersteller:
                List<Hersteller> listHersteller;
                listHersteller = List.of(k.auflistenHerstelller());
                list = List.of(k.auflisten2());
                for (Hersteller h : listHersteller){
                    long cakeNumber = 0;

                    for (KuchenImpl k : list){
                        if (k.getHersteller().equals(h)){
                            cakeNumber++;
                        }
                    }
                    System.out.println(h.getName() + ": " + cakeNumber + " Kuchen");

                }
                break;
            case ReadChoices.AlleregeneI:

                    allergen = k.auflistenAllergene('i');
                    System.out.println(allergen);
                break;
            case ReadChoices.AllergeneE:

                    allergen = k.auflistenAllergene('e');
                    System.out.println(allergen);
                break;

        }
    }

    private void kuchenAusgabe(List<KuchenImpl> list) {
        for (KuchenImpl k : list){
            System.out.println(
                    """
                            Fachnummer: %d
                            Inspektionsdatum: %s
                            Haltbarkeit in Sekunden: %se
                            """.formatted(k.getFachnummer(),  k.getInspektionsdatum(),k.getHaltbarkeit().getSeconds())
            );
        }
    }

}
