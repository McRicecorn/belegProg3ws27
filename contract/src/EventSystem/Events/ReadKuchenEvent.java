package EventSystem.Events;

import EventSystem.EventObject;
import EventSystem.ReadChoices;

public class ReadKuchenEvent extends EventObject {
    ReadChoices choice;
    public ReadKuchenEvent(final Object source,  ReadChoices choice) {
        super(source);
        this.choice = choice;
    }

    public ReadChoices getChoice() {
        return choice;
    }





}
