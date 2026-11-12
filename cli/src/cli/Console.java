package cli;

import EventSystem.Events.AddHerstellerEvent;
import EventSystem.Events.AddKuchenEvent;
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
    private final Kuchenoperation model;
    private CakeEventHandler addHerstellerHandler, addKuchenHandler;

    public Console(Kuchenoperation model){ this.model=model; }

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
        switch (chosenList){
            case "1":
                list = model.auflisten2(Sorten.Kremkuchen);
                for (KuchenImpl k : list){
                    System.out.println(
                            """
                                    Fachnummer: %d
                                    Inspektionsdatum: %s
                                    Haltbarkeit in Sekunden: %se
                                    """.formatted(k.getFachnummer(),  k.getInspektionsdatum(),k.getHaltbarkeit().getSeconds())
                    );
                }
                break;
            case "2":
                list = model.auflisten2(Sorten.Obstkuchen);
                for (KuchenImpl k : list){
                    System.out.println(
                            """
                                    Fachnummer: %d
                                    Inspektionsdatum: %s
                                    Haltbarkeit in Sekunden: %se
                                    """.formatted(k.getFachnummer(),  k.getInspektionsdatum(),k.getHaltbarkeit().getSeconds())
                    );
                }
                break;
            case "3":
                list = model.auflisten2(Sorten.Obsttorte);
                for (KuchenImpl k : list){
                    System.out.println(
                            """
                                    Fachnummer: %d
                                    Inspektionsdatum: %s
                                    Haltbarkeit in Sekunden: %se
                                    """.formatted(k.getFachnummer(),  k.getInspektionsdatum(),k.getHaltbarkeit().getSeconds())
                    );
                }
                break;
            case "4":
                list = List.of(model.auflisten2());
                for (KuchenImpl k : list){
                    System.out.println(
                            """
                                    Fachnummer: %d
                                    Inspektionsdatum: %s
                                    Haltbarkeit in Sekunden: %se
                                    """.formatted(k.getFachnummer(),  k.getInspektionsdatum(),k.getHaltbarkeit().getSeconds())
                    );
                }
                break;
            case "5":
                List<Hersteller> listHersteller;
                listHersteller = List.of(model.auflistenHerstelller());
                list = List.of(model.auflisten2());
                for (Hersteller h : listHersteller){
                    long cakeNumber = 0;

                        for (KuchenImpl k : list){
                            if (k.getHersteller().equals(h)){
                                cakeNumber++;
                            }
                        }
                        System.out.println(h.getName() + ": " + cakeNumber + " Kuchen");

                }
                break;
            case "6":
                System.out.printf("Alle vorhandenen: i\n" +
                                "Alle nicht vorhandenen: e\n");
                char c = s.next().charAt(0);
                if (c == 'i' || c == 'e'){
                    Set<Allergen> allergen = model.auflistenAllergene(c);
                    System.out.println(allergen);
                }
                else {
                    System.out.println("Not a valid choice");
                }
                break;
            default:
                System.out.println("Not a valid choice");
        }


    }


    //input: id -> setInspektionsdatum(new Date())? | wie ohne setInspektionsdatum?
    //Eventuell unter anderen Namen: nextInspektion || lastInspection?
    public void update(Scanner s){

        System.out.println("Gib Fachnummer ein:");
        try {
            s.nextLine();
            int id = s.nextInt();
            boolean worked = model.bearbeiten(id);
            if (!worked){
                System.out.println("ID does not exist");
            }
            else {
                System.out.println("Inspection date updated");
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
                boolean worked = model.loeschen(id);
                if (!worked){
                    System.out.println("ID does not exist");
                }
                else {
                    System.out.println("Kuchen deleted");
                }
            } else if (input.matches("[a-zA-Z]+")) {
                boolean worked = model.loeschen(input);
                if (!worked){
                    System.out.println("Hersteller does not exist");
                }
                else {
                    System.out.println("Hersteller deleted");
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
