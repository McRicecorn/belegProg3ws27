package EventSystem;


public interface CakeEventListener <T extends EventObject> {
    void onCakeEvent(T cakeEvent);
}
