package cli;

import EventSystem.Events.DeleteKuchenEvent;
import EventSystem.Events.Hersteller.AddHerstellerEvent;
import EventSystem.Events.AddKuchenEvent;
import EventSystem.Events.Hersteller.DeleteHerstellerEvent;
import EventSystem.Events.ReadKuchenEvent;
import EventSystem.Events.UpdateKuchenEvent;
import EventSystem.ReadChoices;
import cli.HandlerCollection.CakeEventHandler;
import domainLogic.KuchenImpl;
import domainLogic.Kuchenoperation;
import kuchen.Sorten;
import kuchen.Allergen;
import verwaltung.Hersteller;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.*;


public class Console {
    private CakeEventHandler addHerstellerHandler, addKuchenHandler, deleteHerstellerHandler, deleteKuchenHandler, updateKuchenHandler, readKuchenHandler;

    public Console(){ }

    public void execute(){
        try(Scanner s=new Scanner(System.in)){
            do{
                System.out.println("enter command:");//view-Funktionalität
                String command = s.hasNext() ? s.next() : "x";
                switch (command.toLowerCase()){
                    case "c" -> add(s);
                    case "r" -> read(s);
                    case "x" -> System.exit(0);
                    case "u" -> update(s);
                    case "d" -> delete(s);
                    default -> System.out.println("incorrect command syntax");
                }
            }while(true);
        }
    }



    public void setAddHerstellerHandler(CakeEventHandler addhandler){
        this.addHerstellerHandler = addhandler;
    }

    public void setAddKuchenHandler(CakeEventHandler addKuchenHandler) {
        this.addKuchenHandler = addKuchenHandler;
    }

    public void setDeleteHerstellerHandler(CakeEventHandler deleteHerstellerHandler) {
        this.deleteHerstellerHandler = deleteHerstellerHandler;
    }

    public void setDeleteKuchenHandler(CakeEventHandler deleteKuchenHandler) {
        this.deleteKuchenHandler = deleteKuchenHandler;
    }

    public void setUpdateKuchenHandler(CakeEventHandler updateKuchenHandler) {
        this.updateKuchenHandler = updateKuchenHandler;
    }

    public void setReadKuchenHandler(CakeEventHandler readKuchenHandler) {
        this.readKuchenHandler = readKuchenHandler;
    }

    // Herstellername - Hersteller wird erstellt
    // bei mehreren Input - Kuchen wird erstellt
    public void add(Scanner s){
        s.nextLine();
        System.out.println("Was möchtest du einfügen?");

        String input = s.nextLine();

        String[] chosenAdd = input.split(" ");

        if (chosenAdd.length == 1){

            if (addHerstellerHandler != null){
                AddHerstellerEvent  addHerstellerEvent = new AddHerstellerEvent(this,chosenAdd[0]);
                addHerstellerHandler.handle(addHerstellerEvent);
            }
            else{
                System.out.println("No handler for adding a hersteller");
            }


        }
        else if  (chosenAdd.length == 8 || chosenAdd.length == 7){
            if (addKuchenHandler != null){
                String[] allergenenString = chosenAdd[5].split(",");
                Collection<Allergen> allergene = new ArrayList<Allergen>();
                for(String allergen : allergenenString){
                    allergene.add(Allergen.valueOf(allergen));
                }

                Sorten sorte = Sorten.valueOf(chosenAdd[0].trim().substring(0,1).toUpperCase() + chosenAdd[0].substring(1).toLowerCase());
                AddKuchenEvent event = new AddKuchenEvent(this, sorte, chosenAdd[1], new BigDecimal(chosenAdd[2].replace(",",".")), Integer.parseInt(chosenAdd[3]), Duration.ofDays(Long.parseLong(chosenAdd[4])), allergene, chosenAdd[6], chosenAdd.length == 8 ? chosenAdd[7] : null);
                addKuchenHandler.handle(event);
            }


        }
        else {
            System.out.println("Invalide eingabe");
        }

    }

    public void read(Scanner s) {


        if (readKuchenHandler != null) {

        System.out.println("""
                Welche Liste möchtest du bekommen?
                1. Kremkuchenliste
                2. Obstkuchenliste
                3. Obsttortenliste
                4. Alle Kuchen
                5. Herstellerliste
                6. Allergene""");
        String chosenList = s.next();

        List<KuchenImpl> list;
        ReadKuchenEvent event;
        switch (chosenList){
            case "1":
                event = new ReadKuchenEvent(this, ReadChoices.Kremkuchen);
                readKuchenHandler.handle(event);

                break;
            case "2":
                event = new ReadKuchenEvent(this, ReadChoices.Obstkuchen);
                readKuchenHandler.handle(event);
                break;
            case "3":
                event = new ReadKuchenEvent(this, ReadChoices.Obsttorte);
                readKuchenHandler.handle(event);
                break;
            case "4":
                event = new ReadKuchenEvent(this, ReadChoices.AlleKuchen);
                readKuchenHandler.handle(event);
                break;
            case "5":
                event = new ReadKuchenEvent(this, ReadChoices.Hersteller);
                readKuchenHandler.handle(event);
                break;
            case "6":
                System.out.println("Alle vorhandenen: i\n" +
                                "Alle nicht vorhandenen: e\n");
                char c = s.next().charAt(0);
                if (c == 'i' ){
                    event = new ReadKuchenEvent(this, ReadChoices.AlleregeneI);
                    readKuchenHandler.handle(event);
                }
                else if (c == 'e'){
                    event = new ReadKuchenEvent(this, ReadChoices.AllergeneE);
                    readKuchenHandler.handle(event);
                }
                else {
                    System.out.println("Not a valid choice");
                }
                break;
            default:
                System.out.println("Not a valid choice");
        }
        }else {
            System.out.println("Handler is null");
        }

    }



    public void update(Scanner s){

        System.out.println("Gib Fachnummer ein:");
        try {
            s.nextLine();
            int id = s.nextInt();
            if (updateKuchenHandler != null){
                UpdateKuchenEvent event = new UpdateKuchenEvent(this,id);
                updateKuchenHandler.handle(event);
            }
        }catch (InputMismatchException e){
            System.out.println("Input was not an integer");
        }

    }

    //input = Integer: Kuchen löschen, = Name: Hersteller löschen
    public void delete(Scanner s){

        System.out.println("Gib Hersteller oder Fachnummer ein:");
        
        try {
            s.nextLine();
            var input = s.nextLine();
            if (input.matches("[0-9]+")){
                int id = Integer.parseInt(input);

                if (deleteKuchenHandler != null){
                DeleteKuchenEvent event = new DeleteKuchenEvent(this,id);
                deleteKuchenHandler.handle(event);
                }

            } else if (input.matches("[a-zA-Z]+")) {
                if (deleteHerstellerHandler != null){
                    DeleteHerstellerEvent event = new DeleteHerstellerEvent(this,input);
                    deleteHerstellerHandler.handle(event);
                }

                
            }
            else {
                System.out.println("Not a valid choice");
            }


        }catch (NumberFormatException e){
            System.out.println("Not a valid choice");
        }

    }
}
