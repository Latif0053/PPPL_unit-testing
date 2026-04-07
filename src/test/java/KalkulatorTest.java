package org.example;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.Arguments;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class KalkulatorTest {

    @ParameterizedTest(name = "cekEven ke-{index}, nilai: {0}")
    @ValueSource(ints = {2, 4, 6, 8, 10})
    void testCekEven(int param) {
        Kalkulator kalk = new Kalkulator();
        assertTrue(kalk.cekEven(param));
    }

    @ParameterizedTest(name = "CsvSource: {0} + {1} = {2}")
    @CsvSource({
            "2, 4, 6",
            "1, 2, 3",
            "100, 500, 600"
    })
    void testPenjumlahanCsv(int a, int b, int expected) {
        Kalkulator kalk = new Kalkulator();
        kalk.setNumber1(a);
        kalk.setNumber2(b);

        int actual = kalk.penjumlahan();
        assertEquals(expected, actual);
    }

    static Stream<Arguments> provideParameters() {
        return Stream.of(
                Arguments.of(2, 4, 6),
                Arguments.of(1, 2, 3),
                Arguments.of(100, 500, 600)
        );
    }

    @ParameterizedTest(name = "MethodSource: {0} + {1} = {2}")
    @MethodSource("provideParameters")
    void testPenjumlahanMethodSource(int a, int b, int expected) {
        Kalkulator kalk = new Kalkulator();
        kalk.setNumber1(a);
        kalk.setNumber2(b);

        int actual = kalk.penjumlahan();
        assertEquals(expected, actual);
    }
}