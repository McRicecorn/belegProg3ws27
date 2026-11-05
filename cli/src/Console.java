import domainLogic.KuchenImpl;
import domainLogic.Kuchenoperation;
import domainLogic.Sorten;
import kuchen.Allergen;
import kuchen.Kuchen;
import verwaltung.Hersteller;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.*;

public class Console {
    private final Kuchenoperation model;
    public Console(Kuchenoperation model){ this.model=model; }

    public void execute(){
        try(Scanner s=new Scanner(System.in)){
            do{
                System.out.println("enter command:");//view-Funktionalität
                String command = s.hasNext() ? s.next() : "x";
                switch (command.toUpperCase()){
                    case "ADD" -> add(s);
                    case "READ" -> read(s);
                    case "EXIT" -> System.exit(0);
                    case "ERROR" -> System.out.println("incorrect command syntax");
                    case "UPDATE" -> System.out.println();
                    case "DELETE" -> System.out.println();
                }
            }while(true);
        }
    }




    // Herstellername - Hersteller wird erstellt
    // bei mehreren Input - Kuchen wird erstellt
    public void add(Scanner s){
        s.nextLine();
        System.out.println("Was möchtest du einfügen?");

        String input = s.nextLine();

        String[] chosenAdd = input.split(" ");

        if (chosenAdd.length == 1){


           boolean worked = model.createHersteller(chosenAdd[0]);
           if (worked){
               System.out.println("Hersteller: " + chosenAdd[0] + " erstellt");
           }
           else {
               System.out.println("Neuer Hersteller konnte nicht erstellt werden");
           };
        }
        else if  (chosenAdd.length <= 8){

            //Wie mach ich die Collection?
            String[] allergenenString = chosenAdd[5].split(",");
            Collection<Allergen> allergene = new ArrayList<Allergen>();
            for(String allergen : allergenenString){
                allergene.add(Allergen.valueOf(allergen));
            }

            Sorten sorte = chosenAdd[0].equalsIgnoreCase("KREMKUCHEN") ? Sorten.Kremkuchen :
                    chosenAdd[0].equalsIgnoreCase("OBSTKUCHEN") ? Sorten.Obstkuchen :
                    chosenAdd[0].equalsIgnoreCase("OBSTTORTE") ? Sorten.Obsttorte :
                    null;
            Integer worked = model.einfuegen(sorte,chosenAdd[1],new BigDecimal(chosenAdd[2].replace(",",".")),Integer.parseInt(chosenAdd[3]), Duration.ofDays(Long.parseLong(chosenAdd[4])),allergene ,  new Date(),chosenAdd[6], chosenAdd.length == 8 ? chosenAdd[7] : null);
            System.out.println(worked == null ? "Neuer Kuchen konnte nicht erstellt werden" : worked);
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
                break;
            default:
                System.out.println("Not a valid choice");
        }


    }


    //input: id -> setInspektionsdatum(new Date())?
    public void update(Scanner s){

    }

    //input = Integer: Kuchen löschen, = Name: Hersteller löschen
    public void delete(Scanner s){

    }
}
