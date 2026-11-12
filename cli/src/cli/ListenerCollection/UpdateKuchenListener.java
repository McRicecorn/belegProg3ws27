package cli.ListenerCollection;

import EventSystem.CakeEventListener;
import EventSystem.Events.UpdateKuchenEvent;
import domainLogic.Kuchenoperation;

public class UpdateKuchenListener implements CakeEventListener<UpdateKuchenEvent> {

    private final Kuchenoperation k;

    public UpdateKuchenListener(Kuchenoperation k) {
        this.k = k;
    }

    @Override
    public void onCakeEvent(UpdateKuchenEvent event) {
        boolean worked = k.bearbeiten(event.getFachnummer());
        if (!worked) {
            System.out.println("Kuchen konnte nicht bearbeitet werden");
        }
        else {
            System.out.println("Kuchen wurde bearbeitet");
        }
    }
}
