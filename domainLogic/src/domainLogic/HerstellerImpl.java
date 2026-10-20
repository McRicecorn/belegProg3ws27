package domainLogic;

public class HerstellerImpl implements verwaltung.Hersteller{
    private String name;

    public HerstellerImpl(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }
}
