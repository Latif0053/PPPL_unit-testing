package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class WalletTest {

    @Test
    void testConstructorNormal() {
        Wallet wallet = new Wallet("Al");

        assertEquals("Al", wallet.getOwner());
        assertEquals(0.0, wallet.getCash());
        assertNotNull(wallet.getCards());
        assertTrue(wallet.getCards().isEmpty());
    }

    @Test
    void testConstructorNullOwner() {
        Wallet wallet = new Wallet(null);

        assertEquals("Unknown", wallet.getOwner());
    }

    @Test
    void testDepositValid() {
        Wallet wallet = new Wallet("Al");

        wallet.deposit(50000);

        assertEquals(50000, wallet.getCash());
        assertTrue(wallet.getCash() > 0);
    }

    @Test
    void testDepositZero() {
        Wallet wallet = new Wallet("Al");

        wallet.deposit(0);

        assertEquals(0, wallet.getCash());
    }

    @Test
    void testDepositNegative() {
        Wallet wallet = new Wallet("Al");

        wallet.deposit(-1000);

        assertEquals(0, wallet.getCash());
    }

    @Test
    void testWithdrawSuccess() {
        Wallet wallet = new Wallet("Al");

        wallet.deposit(100000);
        boolean result = wallet.withdraw(50000);

        assertTrue(result);
        assertEquals(50000, wallet.getCash());
    }

    @Test
    void testWithdrawMoreThanBalance() {
        Wallet wallet = new Wallet("Al");

        wallet.deposit(30000);
        boolean result = wallet.withdraw(50000);

        assertFalse(result);
        assertEquals(30000, wallet.getCash());
    }

    @Test
    void testWithdrawZero() {
        Wallet wallet = new Wallet("Al");
        wallet.deposit(10000);

        boolean result = wallet.withdraw(0);

        assertFalse(result);
        assertEquals(10000, wallet.getCash());
    }

    @Test
    void testWithdrawNegative() {
        Wallet wallet = new Wallet("Al");
        wallet.deposit(10000);

        boolean result = wallet.withdraw(-1000);

        assertFalse(result);
        assertEquals(10000, wallet.getCash());
    }

    @Test
    void testAddCardValid() {
        Wallet wallet = new Wallet("Al");

        wallet.addCard("BCA", 123456);

        assertEquals(1, wallet.getCards().size());
        assertTrue(wallet.getCards().get(0).contains("BCA"));
    }

    @Test
    void testAddCardNullBank() {
        Wallet wallet = new Wallet("Al");

        wallet.addCard(null, 123456);

        assertTrue(wallet.getCards().isEmpty());
    }

    @Test
    void testRemoveCardSuccess() {
        Wallet wallet = new Wallet("Al");

        wallet.addCard("BCA", 123456);
        String removed = wallet.removeCard(0);

        assertNotNull(removed);
        assertTrue(wallet.getCards().isEmpty());
    }

    @Test
    void testRemoveCardInvalidIndex() {
        Wallet wallet = new Wallet("Al");

        String removed = wallet.removeCard(0);

        assertNull(removed);
    }
}
