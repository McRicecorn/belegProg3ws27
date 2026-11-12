package EventSystem;


import EventSystem.Events.AddHerstellerEvent;

public interface CakeEventListener <T extends EventObject> {
    void onCakeEvent(T cakeEvent);
}
