public class CachedFraction implements Fraction_pattern{
    private final Fraction original;
    private Double  caсhValue;

    public CachedFraction(Fraction original) {
        this.original = original;
    }

    @Override
    public double getRealValue() {
        if (caсhValue == null) {
            caсhValue = original.getRealValue();
        }
        return caсhValue;
    }

    @Override
    public void setNumerator(int numerator) {
        original.setNumerator(numerator);
        caсhValue = null;
    }

    @Override
    public void setDenominator(int denominator) {
        original.setDenominator(denominator);
        caсhValue = null;
    }

}
