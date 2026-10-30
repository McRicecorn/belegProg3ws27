import domainLogic.Kuchenoperation;

public class MainCLI {

    static void main() {
        Kuchenoperation model = new Kuchenoperation();
        Console console = new Console(model);
        console.execute();

    }

}
