package cli.HandlerCollection;

import EventSystem.EventObject;
import EventSystem.Events.AddHerstellerEvent;
import EventSystem.CakeEventListener;

import java.util.LinkedList;
import java.util.List;

public class CakeEventHandler {
    private final List<CakeEventListener> listenerList = new LinkedList<>();


    public void add(CakeEventListener listener) {
        this.listenerList.add(listener);
    }
    public void remove(CakeEventListener listener) {
        this.listenerList.remove(listener);
    }
    public void handle(EventObject event){
        System.out.println("got here");
        for (CakeEventListener listener : listenerList) listener.onCakeEvent(event);
    }
}
