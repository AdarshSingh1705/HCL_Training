package Polymorphism.Question_02;

/*
1.1 Create an abstract class GeneralBank with the methods:
    - getSavingInterestRate()
    - getFixedInterestRate()

1.2 Create subclasses ICICIBank and KotMBank.
Override both methods with these rates:
    - ICICIBank: Savings = 4%, Fixed = 8.5%
    - KotMBank: Savings = 6%, Fixed = 9%

1.3 Test the classes using:
    a) ICICIBank reference pointing to an ICICIBank object
    b) KotMBank reference pointing to a KotMBank object
    c) GeneralBank reference pointing to a KotMBank object
    d) GeneralBank reference pointing to an ICICIBank object
*/


public class BankTest {
    public static void main(String[] args) {
        ICICIBank icici = new ICICIBank();
        KotMBank kotm = new KotMBank();
        GeneralBank generalKotm = new KotMBank();
        GeneralBank generalIcici = new ICICIBank();

        displayRates("ICICIBank reference → ICICIBank object", icici);
        displayRates("KotMBank reference → KotMBank object", kotm);
        displayRates("GeneralBank reference → KotMBank object", generalKotm);
        displayRates("GeneralBank reference → ICICIBank object", generalIcici);
    }

    public static void displayRates(String label, GeneralBank  bank){
        System.out.println("=".repeat(40));
        System.out.println(label);
        System.out.println("Savings interest rate: " + bank.getSavingInterestRate() + "%");
        System.out.println("Fixed interest rate: " + bank.getFixedInterestRate() + "%");
        System.out.println("=".repeat(40));
    }
}
