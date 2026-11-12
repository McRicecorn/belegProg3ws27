import cli.Console;
import cli.HandlerCollection.AddHerstellerEventHandler;
import cli.HandlerCollection.AddKuchenEventHandler;
import cli.ListenerCollection.AddCakeListener;
import cli.ListenerCollection.AddHerstellerListener;
import domainLogic.Kuchenoperation;

public class MainCLI {

    static void main() {
        Kuchenoperation model = new Kuchenoperation();
        Console console = new Console(model);

        AddCakeListener addCakeListener = new AddCakeListener(model);
        AddHerstellerListener addHerstellerListener = new AddHerstellerListener(model);

        AddHerstellerEventHandler addHandler = new AddHerstellerEventHandler();
        addHandler.add(addHerstellerListener);

        AddKuchenEventHandler addCakeHandler = new AddKuchenEventHandler();
        addCakeHandler.add(addCakeListener);

        console.setAddKuchenHandler(addCakeHandler);

        console.setAddHerstellerHandler(addHandler);


        console.execute();

    }

}
