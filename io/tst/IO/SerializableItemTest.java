package IO;

import static org.junit.jupiter.api.Assertions.*;


import domainLogic.Kuchenoperation;
import kuchen.Allergen;
import kuchen.Sorten;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.math.BigDecimal;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import static org.mockito.Mockito.*;

class SerializableItemTest {
    @Test void serialize() {
        ObjectOutput oos=mock(ObjectOutput.class);
        Kuchenoperation k=new Kuchenoperation();
        k.createHersteller("haha");
        Collection<Allergen> allergens= new ArrayList<>();
        allergens.add(Allergen.Erdnuss);
        Duration duration= mock(Duration.class);

        k.einfuegen(Sorten.Kremkuchen,"haha",new BigDecimal(12),3,duration,allergens,"Schoko",null);
        k.einfuegen(Sorten.Kremkuchen,"haha",new BigDecimal(12),3,duration,allergens,"Schoko",null);
        k.einfuegen(Sorten.Kremkuchen,"haha",new BigDecimal(12),3,duration,allergens,"Schoko",null);

        try {
            SerializableItem.serialize(oos,k);
        } catch (IOException e) {
            fail("serialize", e);
        }
        try {
            verify(oos).writeObject(k);
        } catch (IOException e) {
            fail("verify", e);
        }
    }
    @Test void deserialize() {
        ObjectInput objectInput=mock(ObjectInput.class);
        try {
            SerializableItem.deserialize(objectInput);
        } catch (IOException | ClassNotFoundException e) {
            fail("deserialize", e);
        }
        try {
            verify(objectInput).readObject();
        } catch (IOException | ClassNotFoundException e) {
            fail("verify", e);
        }
    }
}
