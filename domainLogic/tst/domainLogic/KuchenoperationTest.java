package domainLogic;

import kuchen.Allergen;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class KuchenoperationTest {
    Kuchenoperation kuchenoperation;
    Kuchenoperation.Sorten sorte;
    HerstellerImpl hersteller;
    Collection<Allergen> allergenen;
    int naehrwert;
    Duration haltbarkeit;
    BigDecimal preis;
    Date inspektionsdatum;
    String kremsorte;
    String obstsorte;

    @BeforeEach
    void setup(){
        kuchenoperation = new Kuchenoperation();
        sorte = Kuchenoperation.Sorten.Kremkuchen;
        hersteller = mock(HerstellerImpl.class);
        allergenen = new ArrayList<>();
        allergenen.add(Allergen.Erdnuss);
        naehrwert = 100;
        haltbarkeit = Duration.ofDays(7);
        preis = new BigDecimal(10.0);
        inspektionsdatum = new Date();
        kremsorte = mock().toString();
        obstsorte = mock().toString();

    }

    @Nested
    class einfuegenTest {

        @Nested
        class invalidTests {


            @Test
            void einfuegen_nullValue_all() {

                Kuchenoperation kuchenoperation = new Kuchenoperation();

                Integer wahr = kuchenoperation.einfuegen(null, null, null, 0, Duration.ZERO, BigDecimal.ZERO, null,  null, null);

                assertNull(wahr);
            }
            @Test
            void einfuegen_Krem_nullKremsorte_all() {

                Kuchenoperation kuchenoperation = new Kuchenoperation();

                Integer wahr = kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum,  null, obstsorte);

                assertNull(wahr);
            }
            @Test
            void einfuegen_Krem_nullObstsorte_all() {

                Kuchenoperation kuchenoperation = new Kuchenoperation();

                Integer wahr = kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum,  kremsorte, null);

                assertNotNull(wahr);
            } @Test
            void einfuegen_obstkuchen_nullKremsorte_all() {

                Kuchenoperation kuchenoperation = new Kuchenoperation();

                Integer wahr = kuchenoperation.einfuegen(Kuchenoperation.Sorten.Obstkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum,  null, obstsorte);

                assertNotNull(wahr);
            }
            @Test
            void einfuegen_Obstkuchen_nullObstsorte_all() {

                Kuchenoperation kuchenoperation = new Kuchenoperation();

                Integer wahr = kuchenoperation.einfuegen(Kuchenoperation.Sorten.Obstkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum,  kremsorte, null);

                assertNull(wahr);
            } @Test
            void einfuegen_torte_nullKremsorte_all() {

                Integer wahr = kuchenoperation.einfuegen(Kuchenoperation.Sorten.Obsttorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum,  null, obstsorte);

                assertNull(wahr);
            }
            @Test
            void einfuegen_torte_nullObstsorte_all() {


                Integer wahr = kuchenoperation.einfuegen(Kuchenoperation.Sorten.Obsttorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum,  kremsorte, null);

                assertNull(wahr);
            }
            @ParameterizedTest
            @ValueSource(ints = {-1, 0})
            void einfuegen_naehrwertLessThanOrEqualsZero(int input) {

                naehrwert = input;
                Integer wahr = kuchenoperation.einfuegen(Kuchenoperation.Sorten.Obsttorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum,  kremsorte, null);

                assertNull(wahr);

            }



            @Test
            void einfuegen_nullValue_torte() {


                Integer wahr = kuchenoperation.einfuegen(null, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);

                assertNull(wahr);
            }
            @Test
            void einfuegen_nullValue_hersteller() {

                Integer wahr = kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, null, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);

                assertNull(wahr);
            }
            @Test
            void einfuegen_nullValue_allergene() {


                Integer wahr = kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, null, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);

                assertNull(wahr);
            }
            @ParameterizedTest
            @ValueSource(ints = {0, -1})
            void einfuegen_invalidValue_naehrwert(int input) {

                int naehrwert = input;


                Integer wahr = kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);

                assertNull(wahr);
            }

            @ParameterizedTest
            @ValueSource(ints = {0, -1})
            void einfuegen_invalidValue_haltbarkeit(int input) {
                Duration haltbarkeit = Duration.ofDays(input);


                Integer wahr = kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);

                assertNull(wahr);
            }

            @ParameterizedTest
            @ValueSource(doubles = {0.0, -1.0, 0, -1})
            void einfuegen_invalidValue_preis(double input) {

                preis = BigDecimal.valueOf(input);

                Integer wahr = kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);

                assertNull(wahr);
            }

            @Test
            void einfuegen_nullValue_inspektionsdatum() {

                Integer wahr = kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, null, kremsorte, obstsorte);

                assertNull(wahr);
            }

            @Test
            void einfuegen_nullValue_haltbarkeit(){

                Integer wahr = kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, allergenen, naehrwert, null, preis, inspektionsdatum, kremsorte, obstsorte);

                assertNull(wahr);
            }


        }

        @Nested
        class validTests {


            @ParameterizedTest
            @ValueSource(ints = {0,1,2})
            void einfuegen_oneCake(int sortenIndex) {


                Integer wahr = kuchenoperation.einfuegen(sorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);

                assertEquals(1, wahr);
            }

            @Test
            void  einfuegen_multiple_and_duplicate_Cakes() {



                kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);
                kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);
                Integer wahr = kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);

                assertEquals(3, wahr);
            }

            @ParameterizedTest
            @ValueSource(ints = {0, 1, 2})
            void einfuegen_useOpenId(int i){
                Kuchenoperation.Sorten[] specificCakeList = Kuchenoperation.Sorten.values();
                Kuchenoperation.Sorten sorte = specificCakeList[i];


                Integer id1 = kuchenoperation.einfuegen(sorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);
                kuchenoperation.einfuegen(sorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);
                kuchenoperation.loeschen(id1);
                kuchenoperation.einfuegen(sorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);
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

                HerstellerImpl hersteller = mock(HerstellerImpl.class);
                Collection<Allergen> allergenen = new ArrayList<>();
                allergenen.add(Allergen.Erdnuss);
                int naehrwert = 100;
                Duration haltbarkeit = Duration.ofDays(7);
                BigDecimal preis = BigDecimal.valueOf(10.0) ;
                Date inspektionsdatum = new Date();
                String kremsorte = mock().toString();
                String obstsorte = mock().toString();

                kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);


                KuchenImpl[] allCakeList = kuchenoperation.auflisten2();
                assertEquals(1, allCakeList.length);
            }
            @Test
            void auflisten_allCake_multipleCakeList() {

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

                kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);


                ArrayList<KuchenImpl> specificCakeList = kuchenoperation.auflisten2(Kuchenoperation.Sorten.Kremkuchen);
                assertEquals(1, specificCakeList.size());
            }
            @Test
            void auflisten_twoValueList_creme() {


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


                kuchenoperation.einfuegen(Kuchenoperation.Sorten.Obstkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum,  kremsorte, obstsorte);


                ArrayList<KuchenImpl> specificCakeList = kuchenoperation.auflisten2(Kuchenoperation.Sorten.Obstkuchen);
                assertEquals(1, specificCakeList.size());
            }
            @Test
            void auflisten_twoValueList_obst() {


                kuchenoperation.einfuegen(Kuchenoperation.Sorten.Obstkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum,  kremsorte, obstsorte);
                kuchenoperation.einfuegen(Kuchenoperation.Sorten.Obstkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum,  kremsorte, obstsorte);
                kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum,  kremsorte, obstsorte);


                ArrayList<KuchenImpl> specificCakeList = kuchenoperation.auflisten2(Kuchenoperation.Sorten.Obstkuchen);
                assertEquals(2, specificCakeList.size());
            }
            @Test
             void auflisten_emptyList_torte() {
            Kuchenoperation kuchenoperation = new Kuchenoperation();
            ArrayList<KuchenImpl> specificCakeList = kuchenoperation.auflisten2(Kuchenoperation.Sorten.Obsttorte);
            assertEquals(0, specificCakeList.size());
            }

            @Test
            void auflisten_oneValueList_torte() {
                Kuchenoperation kuchenoperation = new Kuchenoperation();



                kuchenoperation.einfuegen(Kuchenoperation.Sorten.Obsttorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);


                ArrayList<KuchenImpl> specificCakeList = kuchenoperation.auflisten2(Kuchenoperation.Sorten.Obsttorte);
                assertEquals(1, specificCakeList.size());
            }
            @Test
            void auflisten_twoValueList_torte() {


                kuchenoperation.einfuegen(Kuchenoperation.Sorten.Obsttorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);
                kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);
                kuchenoperation.einfuegen(Kuchenoperation.Sorten.Obsttorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);


                ArrayList<KuchenImpl> specificCakeList = kuchenoperation.auflisten2(Kuchenoperation.Sorten.Obsttorte);
                assertEquals(2, specificCakeList.size());
            }

            @Test
            void auflisten_nullValue(){

                ArrayList<KuchenImpl> specificCakeList = kuchenoperation.auflisten2(null);
                assertNull(specificCakeList);
            }

        }



    }

    @Nested
    class bearbeitenTest{

        @Test
        void bearbeiten_datumNull(){
            Kuchenoperation kuchenoperation = new Kuchenoperation();
            KuchenImpl kuchen = mock(KuchenImpl.class);

            when(kuchen.getFachnummer()).thenReturn(1);
            when(kuchen.getInspektionsdatum()).thenReturn(new Date());



            boolean worked = kuchenoperation.bearbeiten(kuchen.getFachnummer(), null);

            assertFalse(worked);
        }

        @ParameterizedTest
        @ValueSource(ints = {-1, 999,-999})
        void bearbeiten_idLNotValid(int value){
            Kuchenoperation kuchenoperation = new Kuchenoperation();
            KuchenImpl kuchen = mock(KuchenImpl.class);
            when(kuchen.getFachnummer()).thenReturn(1);



            boolean worked = kuchenoperation.bearbeiten(value, new Date());

            assertFalse(worked);
        }
        @Test
        void bearbeiten_idNotValid(){
            Kuchenoperation kuchenoperation = new Kuchenoperation();
            KuchenImpl kuchen = mock(KuchenImpl.class);
            when(kuchen.getFachnummer()).thenReturn(1);
            boolean worked = kuchenoperation.bearbeiten(-1, new Date());

            assertFalse(worked);
        }

        @Test
        void bearbeiten_datumValid(){



            Integer fach = kuchenoperation.einfuegen(Kuchenoperation.Sorten.Kremkuchen, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);


            boolean worked = kuchenoperation.bearbeiten(fach, new Date());

            assertTrue(worked);
        }

        @Test
        void bearbeiten_nullValue(){
            Kuchenoperation kuchenoperation = new Kuchenoperation();

            boolean worked = kuchenoperation.bearbeiten(1, new Date());

            assertFalse(worked);
        }

    }

    @Nested
    class loeschen{

        @ParameterizedTest
        @ValueSource(ints = {-1, 0,999,-999})
        void loeschen_idInvalid(int id){


            kuchenoperation.einfuegen(sorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);
            boolean worked = kuchenoperation.loeschen(id);

            assertFalse(worked);
        }

        @Test
        void loeschen_idValid(){


            Integer kuchen = kuchenoperation.einfuegen(sorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);
            boolean worked = kuchenoperation.loeschen(kuchen);

            assertTrue(worked);
        }
        @Test
        void loeschen_openId(){


            Integer kuchen = kuchenoperation.einfuegen(sorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);
            Integer kuchen2 = kuchenoperation.einfuegen(sorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);
            kuchenoperation.loeschen(kuchen);
            Integer kuchen3 = kuchenoperation.einfuegen(sorte, hersteller, allergenen, naehrwert, haltbarkeit, preis, inspektionsdatum, kremsorte, obstsorte);


            assertEquals(kuchen, kuchen3);
        }

    }
}