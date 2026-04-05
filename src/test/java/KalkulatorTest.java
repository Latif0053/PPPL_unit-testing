//import org.example.Kalkulator;
//import org.junit.jupiter.api.Assertions;
//import org.junit.jupiter.api.Test;
//
//public class KalkulatorTest {
//    @Test
//    public void testPenjumlahan(){
//        Kalkulator calc= new Kalkulator();
//        calc.setNumber1(1);
//        calc.setNumber2(3);
//
//        Assertions.assertEquals(4,calc.penjumlahan());
//    }
//}
import org.example.Kalkulator;
import org.junit.jupiter.api.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class KalkulatorTest {

    Kalkulator kalkulator;

    @BeforeAll
    void beforeAll(){
        System.out.println(">> Before All dijalankan");
    }

    @BeforeEach
    void beforeEach(){
        System.out.println(">> Before Each dijalankan");
        kalkulator = new Kalkulator(); // inisialisasi dipindah ke sini
    }

    @AfterEach
    void afterEach(){
        System.out.println(">> After Each dijalankan");
    }

    @AfterAll
    void afterAll(){
        System.out.println(">> After All dijalankan");
    }

    @Test
    void testPenjumlahan(){
        System.out.println(">> Test Penjumlahan");

        kalkulator.setNumber1(1);
        kalkulator.setNumber2(3);

        Assertions.assertEquals(4, kalkulator.penjumlahan());
    }

    @Test
    void testPenjumlahanLain(){
        System.out.println(">> Test Penjumlahan Lain");

        kalkulator.setNumber1(5);
        kalkulator.setNumber2(2);

        Assertions.assertEquals(7, kalkulator.penjumlahan());
    }

    @Test
    void testPenjumlahanNegatif(){
        System.out.println(">> Test Penjumlahan Negatif");

        kalkulator.setNumber1(-1);
        kalkulator.setNumber2(-3);

        Assertions.assertEquals(-4, kalkulator.penjumlahan());
    }
}