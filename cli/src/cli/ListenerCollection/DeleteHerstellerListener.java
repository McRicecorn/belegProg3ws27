package cli.ListenerCollection;

import EventSystem.CakeEventListener;
import EventSystem.Events.Hersteller.DeleteHerstellerEvent;
import domainLogic.Kuchenoperation;

public class DeleteHerstellerListener implements CakeEventListener<DeleteHerstellerEvent> {

    private final Kuchenoperation k;

    public DeleteHerstellerListener(Kuchenoperation k){
        this.k = k;
    }


    @Override
    public void onCakeEvent(DeleteHerstellerEvent event) {
        if (event == null || event.getClass() != DeleteHerstellerEvent.class){
            return;
        }
        boolean worked = k.loeschen(event.getHerstellerName());
        if (!worked){
            System.out.println("Hersteller konnte nicht gelöscht werden");
        }
        else{
            System.out.println("Hersteller wurde gelöscht");
        }

    }
}
