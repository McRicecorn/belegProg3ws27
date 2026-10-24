package domainLogic;

import kuchen.Allergen;
import kuchen.Kuchen;
import verwaltung.Hersteller;
import verwaltung.Verkaufsobjekt;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.Collection;
import java.util.Date;

public class KuchenImpl implements Kuchen, Verkaufsobjekt {


    private Hersteller hersteller;
    private Collection<Allergen> allergene;
    private int naehrwert;
    private Duration Haltbarkeit;
    private BigDecimal preis;
    private Date inspektionsdatum;
    private int fachnummer;


    public void setInspektionsdatum(Date inspektionsdatum) {
        this.inspektionsdatum = inspektionsdatum;
    }

    public KuchenImpl(){

    }
    public KuchenImpl(Hersteller hersteller, Collection<Allergen> allergene, int naehrwert, Duration Haltbarkeit) {

        this.hersteller = hersteller;
        this.allergene = allergene;
        this.naehrwert = naehrwert;
        this.Haltbarkeit = Haltbarkeit;
    }


    @Override
    public BigDecimal getPreis() {
        return preis;
    }

    @Override
    public Date getInspektionsdatum() {
        return inspektionsdatum;
    }

    @Override
    public int getFachnummer() {
        return fachnummer;
    }
    @Override
    public Collection<Allergen> getAllergene() {
        return allergene;
    }

    @Override
    public Hersteller getHersteller() {
        return hersteller;
    }

    @Override
    public int getNaehrwert() {
        return naehrwert;
    }

    @Override
    public Duration getHaltbarkeit() {
        return Haltbarkeit;
    }


}
