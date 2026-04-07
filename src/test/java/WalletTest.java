package org.example;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class WalletTest {

    @ParameterizedTest(name = "Valid -> deposit={0}, withdraw={1}, expected={2}")
    @CsvFileSource(resources = "/withdraw_valid.csv", numLinesToSkip = 1)
    void testWithdrawValid(double deposit, double withdraw, double expectedTotal) {
        Wallet wallet = new Wallet("Budi");

        wallet.deposit(deposit);
        wallet.withdraw(withdraw);

        assertEquals(expectedTotal, wallet.getCash());
    }

    @ParameterizedTest(name = "Invalid -> deposit={0}, withdraw={1}, exception={2}")
    @CsvFileSource(resources = "/withdraw_invalid.csv", numLinesToSkip = 1)
    void testWithdrawInvalid(double initialDeposit, double withdraw, String exceptionType) {
        Wallet wallet = new Wallet("Budi");

        if (initialDeposit > 0) {
            wallet.deposit(initialDeposit);
        }

        if (exceptionType.equals("InsufficientFundsException")) {
            assertThrows(InsufficientFundsException.class, () -> wallet.withdraw(withdraw));
        } else if (exceptionType.equals("IllegalArgumentException")) {
            assertThrows(IllegalArgumentException.class, () -> wallet.withdraw(withdraw));
        }
    }
}