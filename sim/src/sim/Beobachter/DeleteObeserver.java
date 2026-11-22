package sim.Beobachter;

import EventSystem.Observer;
import domainLogic.Kuchenoperation;

public class DeleteObeserver implements Observer {
    private Kuchenoperation kuchenoperation;
    int size;

    public DeleteObeserver(Kuchenoperation kuchenoperation) {
        this.kuchenoperation = kuchenoperation;
        this.size = kuchenoperation.auflisten2().length;
    }

    @Override
    public void update() {
        if(size > kuchenoperation.auflisten2().length){
            System.out.println("Kuchen wurde gelöscht");
        }
        if (size != kuchenoperation.auflisten2().length){
            size = kuchenoperation.auflisten2().length;
        }
    }




}
