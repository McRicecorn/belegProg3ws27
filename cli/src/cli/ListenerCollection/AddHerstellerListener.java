package cli.ListenerCollection;

import EventSystem.CakeEventListener;
import EventSystem.Events.Hersteller.AddHerstellerEvent;
import domainLogic.Kuchenoperation;

public class AddHerstellerListener implements CakeEventListener<AddHerstellerEvent> {
    private final Kuchenoperation k;
    public AddHerstellerListener(Kuchenoperation k){
        this.k = k;
    }

    public void onCakeEvent(AddHerstellerEvent event) {
        if(event == null)
            return;
        boolean worked = k.createHersteller(event.getHerstellerName());
        if(!worked){
            System.out.println("Hersteller konnte nicht angelegt werden");
        }
        else{
            System.out.println("Hersteller wurde angelegt: " + event.getHerstellerName());
        }
    }
}
