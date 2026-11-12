package EventSystem.Events;

import EventSystem.EventObject;
import kuchen.Allergen;
import kuchen.Sorten;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class AddKuchenEvent extends EventObject {

    private final Sorten sorte;
    private final String herstellerName;
    private final BigDecimal preis;
    private final int naehrwert;
    private final Duration haltbarkeit;
    Collection<Allergen> allergene;
    private final String mainsorte;
    private final String extrasorte;

    public AddKuchenEvent(final Object source, Sorten sorte, String herstellerName, BigDecimal preis, int naehrwert, Duration haltbarkeit, Collection<Allergen> allergene, String mainsorte, String extrasorte) {
        super(source);
        this.sorte = sorte;
        this.herstellerName = herstellerName;
        this.preis = preis;
        this.naehrwert = naehrwert;
        this.haltbarkeit = haltbarkeit;
        this.allergene = allergene;
        this.mainsorte = mainsorte;
        this.extrasorte = extrasorte;
    }

    public Sorten getSorte() {
        return sorte;
    }

    public String getHerstellerName() {
        return herstellerName;
    }

    public BigDecimal getPreis() {
        return preis;
    }

    public int getNaehrwert() {
        return naehrwert;
    }

    public Duration getHaltbarkeit() {
        return haltbarkeit;
    }

    public Collection<Allergen> getAllergene() {
        return allergene;
    }

    public String getMainsorte() {
        return mainsorte;
    }

    public String getExtrasorte() {
        return extrasorte;
    }
}
