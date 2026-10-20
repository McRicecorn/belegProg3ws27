package domainLogic;

import kuchen.Allergen;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class KuchenoperationTest {
    //Test kommt vor der Implementierung
    //Setting, Test, Zusicherung

    @Nested
    class einfuegenTest {
        @Nested
        class invalidTests {
            @Test
            void einfuegen_nullValue_all() {

                Kuchenoperation kuchenoperation = new Kuchenoperation();

                Integer wahr = kuchenoperation.einfuegen(null, null, null, 0, 0, 0.0, null,  null, null);

                assertNull(wahr);
            }

            @Test
            void einfuegen_nullValue_horte() {
                Kuchenoperation kuchenoperation = new Kuchenoperation();
                HerstellerImpl hersteller = new HerstellerImpl("TestHersteller");
                Collection<Allergen> allergenen = new ArrayList<>();
                allergenen.add(Allergen.Erdnuss);
                int naehrwert = 100;
                int haltbarkeit = 7;
                double preis = 10.0;
                Date inspektionsdatum = new Date();
                String kremsorte = "Vanille";
                String obstsorte = "Erdbeere";

                Integer wahr = kuchenoperation.einfuegen(null, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);

                assertNull(wahr);
            }
            @Test
            void einfuegen_nullValue_hersteller() {
                Kuchenoperation kuchenoperation = new Kuchenoperation();
                HerstellerImpl hersteller = null;
                Collection<Allergen> allergenen = new ArrayList<>();
                allergenen.add(Allergen.Erdnuss);
                int naehrwert = 100;
                int haltbarkeit = 7;
                double preis = 10.0;
                Date inspektionsdatum = new Date();

                String kremsorte = "Vanille";
                String obstsorte = "Erdbeere";

                Integer wahr = kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);

                assertNull(wahr);
            }
            @Test
            void einfuegen_nullValue_allergene() {
                Kuchenoperation kuchenoperation = new Kuchenoperation();
                HerstellerImpl hersteller = new HerstellerImpl("TestHersteller");
                Collection<Allergen> allergenen = null;
                int naehrwert = 100;
                int haltbarkeit = 7;
                double preis = 10.0;
                Date inspektionsdatum = new Date();
                String kremsorte = "Vanille";
                String obstsorte = "Erdbeere";

                Integer wahr = kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);

                assertNull(wahr);
            }
            @ParameterizedTest
            @ValueSource(ints = {0, -1})
            void einfuegen_invalidValue_naehrwert(int input) {
                Kuchenoperation kuchenoperation = new Kuchenoperation();
                HerstellerImpl hersteller = new HerstellerImpl("TestHersteller");
                Collection<Allergen> allergenen = new ArrayList<>();
                allergenen.add(Allergen.Erdnuss);
                int naehrwert = input;
                int haltbarkeit = 7;
                double preis = 10.0;
                Date inspektionsdatum = new Date();
                String kremsorte = "Vanille";
                String obstsorte = "Erdbeere";

                Integer wahr = kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);

                assertNull(wahr);
            }

            @ParameterizedTest
            @ValueSource(ints = {0, -1})
            void einfuegen_invalidValue_haltbarkeit(int input) {
                Kuchenoperation kuchenoperation = new Kuchenoperation();
                HerstellerImpl hersteller = new HerstellerImpl("TestHersteller");
                Collection<Allergen> allergenen = new ArrayList<>();
                allergenen.add(Allergen.Erdnuss);
                int naehrwert = 100;
                int haltbarkeit = input;
                double preis = 10.0;
                Date inspektionsdatum = new Date();
                String kremsorte = "Vanille";
                String obstsorte = "Erdbeere";

                Integer wahr = kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);

                assertNull(wahr);
            }

            @ParameterizedTest
            @ValueSource(doubles = {0.0, -1.0, 0, -1})
            void einfuegen_invalidValue_preis(double input) {
                Kuchenoperation kuchenoperation = new Kuchenoperation();
                HerstellerImpl hersteller = new HerstellerImpl("TestHersteller");
                Collection<Allergen> allergenen = new ArrayList<>();
                allergenen.add(Allergen.Erdnuss);
                int naehrwert = 100;
                int haltbarkeit = 7;
                double preis = input;
                Date inspektionsdatum = new Date();
                String kremsorte = "Vanille";
                String obstsorte = "Erdbeere";

                Integer wahr = kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);

                assertNull(wahr);
            }

            @Test
            void einfuegen_nullValue_inspektionsdatum() {
                Kuchenoperation kuchenoperation = new Kuchenoperation();
                HerstellerImpl hersteller = new HerstellerImpl("TestHersteller");
                Collection<Allergen> allergenen = new ArrayList<>();
                allergenen.add(Allergen.Erdnuss);
                int naehrwert = 100;
                int haltbarkeit = 7;
                double preis = 10.0;
                Date inspektionsdatum = null;
                String kremsorte = "Vanille";
                String obstsorte = "Erdbeere";

                Integer wahr = kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);

                assertNull(wahr);
            }

            @Test
            void einfuegen_nullValue_kremsorte() {
                Kuchenoperation kuchenoperation = new Kuchenoperation();
                HerstellerImpl hersteller = new HerstellerImpl("TestHersteller");
                Collection<Allergen> allergenen = new ArrayList<>();
                allergenen.add(Allergen.Erdnuss);
                int naehrwert = 100;
                int haltbarkeit = 7;
                double preis = 10.0;
                Date inspektionsdatum = new Date();
                String kremsorte =null;
                String obstsorte = "Erdbeere";

                Integer wahr = kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);

                assertNull(wahr);
            }
            @Test
            void einfuegen_nullValue_obstsorte() {
                Kuchenoperation kuchenoperation = new Kuchenoperation();
                HerstellerImpl hersteller = new HerstellerImpl("TestHersteller");
                Collection<Allergen> allergenen = new ArrayList<>();
                allergenen.add(Allergen.Erdnuss);
                int naehrwert = 100;
                int haltbarkeit = 7;
                double preis = 10.0;
                Date inspektionsdatum = new Date();
                String kremsorte = "Vanille";
                String obstsorte = null;

                Integer wahr = kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);

                assertNull(wahr);
            }
        }

        @Nested
        class validTests {
            @ParameterizedTest
            @ValueSource(ints = {0,1,2})
            void einfuegen_oneCake(int sortenIndex) {
                Kuchenoperation kuchenoperation = new Kuchenoperation();
                List<Kuchenoperation.Sorten> sorten = Arrays.asList(Kuchenoperation.Sorten.values());
                Kuchenoperation.Sorten sorte = sorten.get(sortenIndex);
                HerstellerImpl hersteller = new HerstellerImpl("TestHersteller");
                Collection<Allergen> allergenen = new ArrayList<>();
                allergenen.add(Allergen.Erdnuss);
                int naehrwert = 100;
                int haltbarkeit = 7;
                double preis = 10.0;
                Date inspektionsdatum = new Date();
                String kremsorte = "Vanille";
                String obstsorte = "Erdbeere";

                Integer wahr = kuchenoperation.einfuegen(sorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);

                assertEquals(1, wahr);
            }

            @Test
            void  einfuegen_multiple_and_duplicate_Cakes() {
                Kuchenoperation kuchenoperation = new Kuchenoperation();
                HerstellerImpl hersteller = new HerstellerImpl("TestHersteller");
                Collection<Allergen> allergenen = new ArrayList<>();
                allergenen.add(Allergen.Erdnuss);
                int naehrwert = 100;
                int haltbarkeit = 7;
                double preis = 10.0;
                Date inspektionsdatum = new Date();
                String kremsorte = "Vanille";
                String obstsorte = "Erdbeere";


                kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);
                kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);
                Integer wahr = kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);

                assertEquals(3, wahr);
            }

            @ParameterizedTest
            @ValueSource(ints = {0, 1, 2})
            void einfuegen_useOpenId(int i){
                Kuchenoperation kuchenoperation = new Kuchenoperation();
                HerstellerImpl hersteller = new HerstellerImpl("TestHersteller");
                Kuchenoperation.Sorten[] specificCakeList = Kuchenoperation.Sorten.values();
                Kuchenoperation.Sorten sorte = specificCakeList[i];
                Collection<Allergen> allergenen = new ArrayList<>();
                allergenen.add(Allergen.Erdnuss);
                int naehrwert = 100;
                int haltbarkeit = 7;
                double preis = 10.0;
                Date inspektionsdatum = new Date();
                String kremsorte = "Vanille";
                String obstsorte = "Erdbeere";

                Integer id1 = kuchenoperation.einfuegen(sorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);
                Integer id2 = kuchenoperation.einfuegen(sorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);
                kuchenoperation.loeschen(id1);
                Integer id3 = kuchenoperation.einfuegen(sorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);
                Integer id4 = kuchenoperation.einfuegen(sorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);


                assertEquals(3,id4);
            }

            //Eventuelle Tests: EdgeCases, Nach löschen die befreite ID genutzt
    }

}

    @Nested
    class auflisten {
        @Nested
        class auflisten_allCake{

            @Test
            void auflisten_allCake_emptyList() {
                Kuchenoperation kuchenoperation = new Kuchenoperation();
                KuchenImpl[] allCakeList = kuchenoperation.auflisten2();
                assertEquals(0, allCakeList.length);
            }
            @Test
            void auflisten_allCake_oneCakeList() {
                Kuchenoperation kuchenoperation = new Kuchenoperation();

                HerstellerImpl hersteller = new HerstellerImpl("TestHersteller");
                Collection<Allergen> allergenen = new ArrayList<>();
                allergenen.add(Allergen.Erdnuss);
                int naehrwert = 100;
                int haltbarkeit = 7;
                double preis = 10.0;
                Date inspektionsdatum = new Date();
                int fachnummer = 1;
                String kremsorte = "Vanille";
                String obstsorte = "Erdbeere";

                kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);


                KuchenImpl[] allCakeList = kuchenoperation.auflisten2();
                assertEquals(1, allCakeList.length);
            }
            @Test
            void auflisten_allCake_multipleCakeList() {
                Kuchenoperation kuchenoperation = new Kuchenoperation();

                HerstellerImpl hersteller = new HerstellerImpl("TestHersteller");
                Collection<Allergen> allergenen = new ArrayList<>();
                allergenen.add(Allergen.Erdnuss);
                int naehrwert = 100;
                int haltbarkeit = 7;
                double preis = 10.0;
                Date inspektionsdatum = new Date();
                int fachnummer = 1;
                String kremsorte = "Vanille";
                String obstsorte = "Erdbeere";

                kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);
                kuchenoperation.einfuegen(Kuchenoperation.Sorten.Obstkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);
                kuchenoperation.einfuegen(Kuchenoperation.Sorten.Obstkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);
                kuchenoperation.einfuegen(Kuchenoperation.Sorten.Obsttorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);


                KuchenImpl[] allCakeList = kuchenoperation.auflisten2();
                assertEquals(4, allCakeList.length);
            }
        }
        @Nested
        class auflisten_specific{
            //Nested für alle Sorten ?
            @Test
             void auflisten_emptyList_creme() {
            Kuchenoperation kuchenoperation = new Kuchenoperation();
            ArrayList<KuchenImpl> specificCakeList = kuchenoperation.auflisten2(Kuchenoperation.Sorten.Kremkuchen);
            assertEquals(0, specificCakeList.size());
        }
            @Test
            void auflisten_oneValueList_creme() {
                Kuchenoperation kuchenoperation = new Kuchenoperation();

                HerstellerImpl hersteller = new HerstellerImpl("TestHersteller");
                Collection<Allergen> allergenen = new ArrayList<>();
                allergenen.add(Allergen.Erdnuss);
                int naehrwert = 100;
                int haltbarkeit = 7;
                double preis = 10.0;
                Date inspektionsdatum = new Date();
                int fachnummer = 1;
                String kremsorte = "Vanille";
                String obstsorte = "Erdbeere";

                kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);


                ArrayList<KuchenImpl> specificCakeList = kuchenoperation.auflisten2(Kuchenoperation.Sorten.Kremkuchen);
                assertEquals(1, specificCakeList.size());
            }
            @Test
            void auflisten_twoValueList_creme() {
                Kuchenoperation kuchenoperation = new Kuchenoperation();
                HerstellerImpl hersteller = new HerstellerImpl("TestHersteller");
                Collection<Allergen> allergenen = new ArrayList<>();
                allergenen.add(Allergen.Erdnuss);
                int naehrwert = 100;
                int haltbarkeit = 7;
                double preis = 10.0;
                Date inspektionsdatum = new Date();
                int fachnummer = 1;
                String kremsorte = "Vanille";
                String obstsorte = "Erdbeere";

                kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum,  kremsorte, obstsorte);
                kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum,  kremsorte, obstsorte);
                kuchenoperation.einfuegen(Kuchenoperation.Sorten.Obsttorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum,  kremsorte, obstsorte);


                ArrayList<KuchenImpl> specificCakeList = kuchenoperation.auflisten2(Kuchenoperation.Sorten.Kremkuchen);
                assertEquals(2, specificCakeList.size());
            }
            @Test
             void auflisten_emptyList_obst() {
            Kuchenoperation kuchenoperation = new Kuchenoperation();
            ArrayList<KuchenImpl> specificCakeList = kuchenoperation.auflisten2(Kuchenoperation.Sorten.Obstkuchen);
            assertEquals(0, specificCakeList.size());
        }
            @Test
            void auflisten_oneValueList_obst() {
                Kuchenoperation kuchenoperation = new Kuchenoperation();

                HerstellerImpl hersteller = new HerstellerImpl("TestHersteller");
                Collection<Allergen> allergenen = new ArrayList<>();
                allergenen.add(Allergen.Erdnuss);
                int naehrwert = 100;
                int haltbarkeit = 7;
                double preis = 10.0;
                Date inspektionsdatum = new Date();
                int fachnummer = 1;
                String kremsorte = "Vanille";
                String obstsorte = "Erdbeere";

                kuchenoperation.einfuegen(Kuchenoperation.Sorten.Obstkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum,  kremsorte, obstsorte);


                ArrayList<KuchenImpl> specificCakeList = kuchenoperation.auflisten2(Kuchenoperation.Sorten.Obstkuchen);
                assertEquals(1, specificCakeList.size());
            }
            @Test
            void auflisten_twoValueList_obst() {
                Kuchenoperation kuchenoperation = new Kuchenoperation();
                HerstellerImpl hersteller = new HerstellerImpl("TestHersteller");
                Collection<Allergen> allergenen = new ArrayList<>();
                allergenen.add(Allergen.Erdnuss);
                int naehrwert = 100;
                int haltbarkeit = 7;
                double preis = 10.0;
                Date inspektionsdatum = new Date();
                int fachnummer = 1;
                String kremsorte = "Vanille";
                String obstsorte = "Erdbeere";

                kuchenoperation.einfuegen(Kuchenoperation.Sorten.Obstkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum,  kremsorte, obstsorte);
                kuchenoperation.einfuegen(Kuchenoperation.Sorten.Obstkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum,  kremsorte, obstsorte);
                kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum,  kremsorte, obstsorte);


                ArrayList<KuchenImpl> specificCakeList = kuchenoperation.auflisten2(Kuchenoperation.Sorten.Obstkuchen);
                assertEquals(2, specificCakeList.size());
            }@Test
             void auflisten_emptyList_torte() {
            Kuchenoperation kuchenoperation = new Kuchenoperation();
            ArrayList<KuchenImpl> specificCakeList = kuchenoperation.auflisten2(Kuchenoperation.Sorten.Obsttorte);
            assertEquals(0, specificCakeList.size());
        }
            @Test
            void auflisten_oneValueList_torte() {
                Kuchenoperation kuchenoperation = new Kuchenoperation();

                HerstellerImpl hersteller = new HerstellerImpl("TestHersteller");
                Collection<Allergen> allergenen = new ArrayList<>();
                allergenen.add(Allergen.Erdnuss);
                int naehrwert = 100;
                int haltbarkeit = 7;
                double preis = 10.0;
                Date inspektionsdatum = new Date();
                int fachnummer = 1;
                String kremsorte = "Vanille";
                String obstsorte = "Erdbeere";

                kuchenoperation.einfuegen(Kuchenoperation.Sorten.Obsttorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);


                ArrayList<KuchenImpl> specificCakeList = kuchenoperation.auflisten2(Kuchenoperation.Sorten.Obsttorte);
                assertEquals(1, specificCakeList.size());
            }
            @Test
            void auflisten_twoValueList_torte() {
                Kuchenoperation kuchenoperation = new Kuchenoperation();
                HerstellerImpl hersteller = new HerstellerImpl("TestHersteller");
                Collection<Allergen> allergenen = new ArrayList<>();
                allergenen.add(Allergen.Erdnuss);
                int naehrwert = 100;
                int haltbarkeit = 7;
                double preis = 10.0;
                Date inspektionsdatum = new Date();
                int fachnummer = 1;
                String kremsorte = "Vanille";
                String obstsorte = "Erdbeere";

                kuchenoperation.einfuegen(Kuchenoperation.Sorten.Obsttorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);
                kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);
                kuchenoperation.einfuegen(Kuchenoperation.Sorten.Obsttorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);


                ArrayList<KuchenImpl> specificCakeList = kuchenoperation.auflisten2(Kuchenoperation.Sorten.Obsttorte);
                assertEquals(2, specificCakeList.size());
            }


        }



    }

    @Nested
    class bearbeitenTest{

        @Test
        void bearbeiten_datumNull(){
            Kuchenoperation kuchenoperation = new Kuchenoperation();
            List<Kuchenoperation.Sorten> sorten = Arrays.asList(Kuchenoperation.Sorten.values());
            Kuchenoperation.Sorten sorte = Kuchenoperation.Sorten.Kremkuchen;
            HerstellerImpl hersteller = new HerstellerImpl("TestHersteller");
            Collection<Allergen> allergenen = new ArrayList<>();
            allergenen.add(Allergen.Erdnuss);
            int naehrwert = 100;
            int haltbarkeit = 7;
            double preis = 10.0;
            Date inspektionsdatum = new Date();
            String kremsorte = "Vanille";
            String obstsorte = "Erdbeere";

            Integer kuchen = kuchenoperation.einfuegen(sorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);
            boolean worked = kuchenoperation.bearbeiten(kuchen, null);

            assertFalse(worked);
        }

        @ParameterizedTest
        @ValueSource(ints = {-1, 999,-999})
        void bearbeiten_idLNotValid(int value){
            Kuchenoperation kuchenoperation = new Kuchenoperation();
            List<Kuchenoperation.Sorten> sorten = Arrays.asList(Kuchenoperation.Sorten.values());
            Kuchenoperation.Sorten sorte = Kuchenoperation.Sorten.Kremkuchen;
            HerstellerImpl hersteller = new HerstellerImpl("TestHersteller");
            Collection<Allergen> allergenen = new ArrayList<>();
            allergenen.add(Allergen.Erdnuss);
            int naehrwert = 100;
            int haltbarkeit = 7;
            double preis = 10.0;
            Date inspektionsdatum = new Date();
            String kremsorte = "Vanille";
            String obstsorte = "Erdbeere";

            kuchenoperation.einfuegen(sorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);
            boolean worked = kuchenoperation.bearbeiten(value, inspektionsdatum);

            assertFalse(worked);
        }
        @Test
        void bearbeiten_idNotValid(){
            Kuchenoperation kuchenoperation = new Kuchenoperation();
            List<Kuchenoperation.Sorten> sorten = Arrays.asList(Kuchenoperation.Sorten.values());
            Kuchenoperation.Sorten sorte = Kuchenoperation.Sorten.Kremkuchen;
            HerstellerImpl hersteller = new HerstellerImpl("TestHersteller");
            Collection<Allergen> allergenen = new ArrayList<>();
            allergenen.add(Allergen.Erdnuss);
            int naehrwert = 100;
            int haltbarkeit = 7;
            double preis = 10.0;
            Date inspektionsdatum = new Date();
            String kremsorte = "Vanille";
            String obstsorte = "Erdbeere";

            kuchenoperation.einfuegen(sorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);
            boolean worked = kuchenoperation.bearbeiten(-1, inspektionsdatum);

            assertFalse(worked);
        }

        @Test
        void bearbeiten_datumValid(){
            Kuchenoperation kuchenoperation = new Kuchenoperation();
            List<Kuchenoperation.Sorten> sorten = Arrays.asList(Kuchenoperation.Sorten.values());
            Kuchenoperation.Sorten sorte = Kuchenoperation.Sorten.Kremkuchen;
            HerstellerImpl hersteller = new HerstellerImpl("TestHersteller");
            Collection<Allergen> allergenen = new ArrayList<>();
            allergenen.add(Allergen.Erdnuss);
            int naehrwert = 100;
            int haltbarkeit = 7;
            double preis = 10.0;
            Date inspektionsdatum = new Date();
            String kremsorte = "Vanille";
            String obstsorte = "Erdbeere";

            Integer kuchen = kuchenoperation.einfuegen(sorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);
            boolean worked = kuchenoperation.bearbeiten(kuchen, new Date());

            assertTrue(worked);
        }

    }

    @Nested
    class loeschen{
        @ParameterizedTest
        @ValueSource(ints = {-1, 0,999,-999})
        void loeschen_idInvalid(int id){
            Kuchenoperation kuchenoperation = new Kuchenoperation();
            List<Kuchenoperation.Sorten> sorten = Arrays.asList(Kuchenoperation.Sorten.values());
            Kuchenoperation.Sorten sorte = Kuchenoperation.Sorten.Kremkuchen;
            HerstellerImpl hersteller = new HerstellerImpl("TestHersteller");
            Collection<Allergen> allergenen = new ArrayList<>();
            allergenen.add(Allergen.Erdnuss);
            int naehrwert = 100;
            int haltbarkeit = 7;
            double preis = 10.0;
            Date inspektionsdatum = new Date();
            String kremsorte = "Vanille";
            String obstsorte = "Erdbeere";

            Integer kuchen = kuchenoperation.einfuegen(sorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);
            boolean worked = kuchenoperation.loeschen(id);

            assertFalse(worked);
        }

        @Test
        void loeschen_idValid(){
            Kuchenoperation kuchenoperation = new Kuchenoperation();
            List<Kuchenoperation.Sorten> sorten = Arrays.asList(Kuchenoperation.Sorten.values());
            Kuchenoperation.Sorten sorte = Kuchenoperation.Sorten.Kremkuchen;
            HerstellerImpl hersteller = new HerstellerImpl("TestHersteller");
            Collection<Allergen> allergenen = new ArrayList<>();
            allergenen.add(Allergen.Erdnuss);
            int naehrwert = 100;
            int haltbarkeit = 7;
            double preis = 10.0;
            Date inspektionsdatum = new Date();
            String kremsorte = "Vanille";
            String obstsorte = "Erdbeere";

            Integer kuchen = kuchenoperation.einfuegen(sorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);
            boolean worked = kuchenoperation.loeschen(kuchen);

            assertTrue(worked);
        }
        @Test
        void loeschen_openId(){
            Kuchenoperation kuchenoperation = new Kuchenoperation();
            List<Kuchenoperation.Sorten> sorten = Arrays.asList(Kuchenoperation.Sorten.values());
            Kuchenoperation.Sorten sorte = Kuchenoperation.Sorten.Kremkuchen;
            HerstellerImpl hersteller = new HerstellerImpl("TestHersteller");
            Collection<Allergen> allergenen = new ArrayList<>();
            allergenen.add(Allergen.Erdnuss);
            int naehrwert = 100;
            int haltbarkeit = 7;
            double preis = 10.0;
            Date inspektionsdatum = new Date();
            String kremsorte = "Vanille";
            String obstsorte = "Erdbeere";

            Integer kuchen = kuchenoperation.einfuegen(sorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);
            Integer kuchen2 = kuchenoperation.einfuegen(sorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);
            kuchenoperation.loeschen(kuchen);
            Integer kuchen3 = kuchenoperation.einfuegen(sorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);


            assertEquals(kuchen, kuchen3);
        }

    }
}