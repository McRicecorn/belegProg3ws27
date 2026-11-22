package sim.Beobachter;

import EventSystem.Observer;
import domainLogic.Kuchenoperation;

public class CreateObserver implements Observer {

    private Kuchenoperation kuchenoperation;
    int size;

    public CreateObserver(Kuchenoperation kuchenoperation) {
        this.kuchenoperation = kuchenoperation;
        size = kuchenoperation.auflisten2().length;
    }

    @Override
    public void update() {
        if (size<kuchenoperation.auflisten2().length){
            System.out.println("Kuchen wurde erstellt");

        }

        if (size != kuchenoperation.auflisten2().length){
            size = kuchenoperation.auflisten2().length;
        }
    }


}
