package cli.ListenerCollection;

import EventSystem.CakeEventListener;
import EventSystem.EventObject;
import EventSystem.Events.AddKuchenEvent;
import domainLogic.Kuchenoperation;
import EventSystem.Events.AddHerstellerEvent;

public class AddCakeListener implements CakeEventListener<AddKuchenEvent> {
    private Kuchenoperation kuchenoperation;

    public AddCakeListener(Kuchenoperation kuchenoperation) {
        this.kuchenoperation = kuchenoperation;
    }

    //Eventuell bei if(!Addkuchen){Null} ?
    public void onCakeEvent(AddKuchenEvent k) {
        if(k == null)
            return;
        Integer worked = this.kuchenoperation.einfuegen(k.getSorte(),k.getHerstellerName(),k.getPreis(),k.getNaehrwert(),k.getHaltbarkeit(),k.getAllergene(),k.getMainsorte(),k.getExtrasorte());
        System.out.println(worked == null ? "Neuer Kuchen konnte nicht erstellt werden" : "Kuchen wurde erstellt: " + worked);

    }
}
