import cli.Console;
import cli.HandlerCollection.DeleteKuchenEventHandler;
import cli.HandlerCollection.Hersteller.AddHerstellerEventHandler;
import cli.HandlerCollection.AddKuchenEventHandler;
import cli.HandlerCollection.Hersteller.DeleteHerstellerEventHandler;
import cli.HandlerCollection.ReadKuchenEventHandler;
import cli.HandlerCollection.UpdateKuchenEventHandler;
import cli.ListenerCollection.*;
import cli.ObserverCollection.AllergenenObserver;
import cli.ObserverCollection.CapacityObserver;
import domainLogic.Kuchenoperation;

public class MainCLI {

    static void main() {
        Kuchenoperation model = new Kuchenoperation(2);
        Console console = new Console();

        AllergenenObserver allergenenObserver = new AllergenenObserver(model);
        CapacityObserver capacityObserver = new CapacityObserver(model);
        model.attach(capacityObserver);
        model.attach(allergenenObserver);

        AddCakeListener addCakeListener = new AddCakeListener(model);
        AddHerstellerListener addHerstellerListener = new AddHerstellerListener(model);

        AddHerstellerEventHandler addHandler = new AddHerstellerEventHandler();
        addHandler.add(addHerstellerListener);

        AddKuchenEventHandler addCakeHandler = new AddKuchenEventHandler();
        addCakeHandler.add(addCakeListener);

        DeleteHerstellerEventHandler deleteHerstellerEventHandler = new DeleteHerstellerEventHandler();

        DeleteHerstellerListener deleteHerstellerListener = new DeleteHerstellerListener(model);
        deleteHerstellerEventHandler.add(deleteHerstellerListener);

        DeleteKuchenEventHandler deleteKuchenEventHandler = new DeleteKuchenEventHandler();
        DeleteKuchenListener deleteKuchenListener = new DeleteKuchenListener(model);
        deleteKuchenEventHandler.add(deleteKuchenListener);

        UpdateKuchenEventHandler updateKuchenEventHandler = new UpdateKuchenEventHandler();
        UpdateKuchenListener updateKuchenListener = new UpdateKuchenListener(model);
        updateKuchenEventHandler.add(updateKuchenListener);

        ReadKuchenEventHandler readKuchenEventHandler = new ReadKuchenEventHandler();
        ReadKuchenListener readKuchenListener = new ReadKuchenListener(model);
        readKuchenEventHandler.add(readKuchenListener);


        console.setReadKuchenHandler(readKuchenEventHandler);
        console.setUpdateKuchenHandler(updateKuchenEventHandler);
        console.setDeleteKuchenHandler(deleteKuchenEventHandler);
        console.setDeleteHerstellerHandler(deleteHerstellerEventHandler);
        console.setAddKuchenHandler(addCakeHandler);
        console.setAddHerstellerHandler(addHandler);


        console.execute();

    }

}
