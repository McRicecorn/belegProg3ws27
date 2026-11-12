package EventSystem.Events;

import EventSystem.EventObject;

public class UpdateKuchenEvent extends EventObject {

    int fachnummer;
    public UpdateKuchenEvent(final Object source, int fachnummer) {
        super(source);
        this.fachnummer = fachnummer;
    }

    public int getFachnummer() {
        return fachnummer;
    }
}
