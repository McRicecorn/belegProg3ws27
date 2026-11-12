package cli.ListenerCollection;

import EventSystem.CakeEventListener;
import EventSystem.Events.DeleteKuchenEvent;
import domainLogic.Kuchenoperation;

public class DeleteKuchenListener implements CakeEventListener<DeleteKuchenEvent> {
    private final Kuchenoperation k;

    public DeleteKuchenListener(Kuchenoperation k) {
        this.k = k;
    }

    @Override
    public void onCakeEvent(DeleteKuchenEvent event) {

        if (event == null || event.getClass() != DeleteKuchenEvent.class) {
            return;
        }
        boolean worked = k.loeschen(event.getFachnummer());
        if (!worked) {
            System.out.println("Deletion failed");
        }
        else {
            System.out.println("Deletion successful");
        }


    }
}
