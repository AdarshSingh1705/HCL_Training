package Polymorphism.Question_02;

public class ICICIBank extends GeneralBank{

    private static final double SAVING_RATE = 4.0;
    private static final double FIXED_RATE = 8.5;

    @Override
    public double  getSavingInterestRate(){
        return SAVING_RATE;
    }

    @Override
    public double getFixedInterestRate(){
        return FIXED_RATE;
    }

}
