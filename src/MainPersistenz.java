import domainLogic.Kuchenoperation;
import kuchen.Allergen;
import kuchen.Sorten;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import IO.SerializableItem;

public class MainPersistenz {
    static void main() {
        Kuchenoperation k=new Kuchenoperation();



        k.createHersteller("haha");
        Collection<Allergen> allergens= new ArrayList<>();
        allergens.add(Allergen.Erdnuss);
        Duration duration=Duration.ofHours(1);

        k.einfuegen(Sorten.Kremkuchen,"haha",new BigDecimal(12),3,duration,allergens,"Schoko",null);
        k.einfuegen(Sorten.Kremkuchen,"haha",new BigDecimal(12),3,duration,allergens,"Schoko",null);
        k.einfuegen(Sorten.Kremkuchen,"haha",new BigDecimal(12),3,duration,allergens,"Schoko",null);
        int lang = k.auflisten2().length;
        System.out.println("Vorher: " + lang);
        SerializableItem.serialize("KuchenOp.ser",k);


        System.out.println("--------------");
        Kuchenoperation loadedItems= SerializableItem.deserialize("KuchenOp.ser");
        int l = loadedItems.auflisten2().length;
        System.out.println("Nachher: " + l);

    }


}
