package EventSystem.Events.Hersteller;

import EventSystem.EventObject;

public class DeleteHerstellerEvent extends EventObject {
    private String herstellerName;

    public DeleteHerstellerEvent(final Object source,String herstellerName){
        super(source);
        this.herstellerName = herstellerName;
    }

    public String getHerstellerName(){
        return herstellerName;
    }
}
