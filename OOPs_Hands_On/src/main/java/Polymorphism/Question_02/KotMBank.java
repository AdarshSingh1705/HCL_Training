package Polymorphism.Question_02;

public class KotMBank extends GeneralBank {

    private final static double SAVING_RATE = 6.0;
    private final static double FIXED_RATE  = 9.0;

    @Override
    public double getSavingInterestRate(){
        return SAVING_RATE;
    }

    @Override
    public double getFixedInterestRate(){
        return FIXED_RATE;
    }

}
