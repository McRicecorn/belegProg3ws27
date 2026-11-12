package EventSystem.Events;

import EventSystem.EventObject;

public class DeleteKuchenEvent extends EventObject {

    private final int fachnummer;

    public DeleteKuchenEvent(final Object source, int fachnummer){
        super(source);
        this.fachnummer = fachnummer;
    }

    public int getFachnummer(){
        return fachnummer;
    }
}
