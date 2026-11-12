package EventSystem.Events.Hersteller;


import EventSystem.EventObject;

public class AddHerstellerEvent extends EventObject {

    final String herstellerName;

    public AddHerstellerEvent(final Object source, String herstellerName) {
        super(source);
        this.herstellerName = herstellerName;

    }

    public String getHerstellerName() {
        return herstellerName;
    }

}
