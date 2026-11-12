package cli.ObserverCollection;

import EventSystem.Observer;
import domainLogic.Kuchenoperation;
import kuchen.Allergen;

import java.util.Set;

public class AllergenenObserver implements Observer {
    private final Kuchenoperation kuchenoperation;
    private Set<Allergen> allergene;

    public AllergenenObserver(Kuchenoperation kuchenoperation) {
        this.kuchenoperation = kuchenoperation;
        allergene = kuchenoperation.auflistenAllergene('i');
    }

    public void update() {
        if (!allergene.equals(kuchenoperation.auflistenAllergene('i'))){
            allergene = kuchenoperation.auflistenAllergene('i');
            System.out.println("Allergene geändert");
        }
    }

}
