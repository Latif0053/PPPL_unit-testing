package org.example;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.Arguments;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class WalletOwnerTest {

    static Stream<Arguments> ownerProvider() {
        return Stream.of(
                Arguments.of(new Owner("1", "Budi", "budi@mail.com")),
                Arguments.of(new Owner("2", "Siti", "siti@mail.com")),
                Arguments.of(new Owner("3", "Andi", "andi@mail.com"))
        );
    }

    @ParameterizedTest(name = "Owner object: {0}")
    @MethodSource("ownerProvider")
    void testSetOwnerObject(Owner owner) {
        Wallet wallet = new Wallet("Default Owner");

        wallet.setOwner(owner);

        assertEquals(owner.getId(), wallet.getOwnerData().getId());
        assertEquals(owner.getName(), wallet.getOwnerData().getName());
        assertEquals(owner.getEmail(), wallet.getOwnerData().getEmail());
    }
}