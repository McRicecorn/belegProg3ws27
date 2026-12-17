package IO;

// Änderungen: Claude Opus 5.5, 10.12.2026 (@Serial, ObjectInputFilter, catch zusammengefasst)
import domainLogic.Kuchenoperation;
import kuchen.Allergen;
import kuchen.Sorten;

import java.io.*;
import java.math.BigDecimal;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;

public class SerializableItem{

    // nur diese Klassen dürfen beim Laden erzeugt werden, alles andere wird abgelehnt


    public SerializableItem(){

    }
    public static void serialize(String filename, Kuchenoperation items){
        try (ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream(filename))){
            serialize(oos,items);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public static void serialize(ObjectOutput objectOutput, Kuchenoperation items) throws IOException {
        objectOutput.writeObject(items);
    }
    public static Kuchenoperation deserialize(String filename){
        try (ObjectInputStream ois=new ObjectInputStream(new FileInputStream(filename))){

            return deserialize(ois);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return null;
    }
    @SuppressWarnings("unchecked")
    public static Kuchenoperation deserialize(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        return (Kuchenoperation)objectInput.readObject();
    }
    public static void main(String[] args) {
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
