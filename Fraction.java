public class Fraction implements Fraction_pattern {

    private int numerator;
    private int denominator;

    public Fraction(int numerator, int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("Знаменатель должен быть не равен нулю.");
        }
        if (denominator < 0) {
            numerator = -numerator;
            denominator = -denominator;
        }
        this.numerator = numerator;
        this.denominator = denominator;
    }

    @Override
    public double getRealValue() {
        return (double) numerator / denominator;
    }

    @Override
    public void setNumerator(int value) {
        numerator = value;
    }


    @Override
    public void setDenominator(int value) {
        if (value == 0) {
            throw new IllegalArgumentException("Знаменатель должен быть не равен нулю.");
        }
        if (value < 0) {
            numerator = -numerator;
            value = -value;
        }

        denominator = value;
    }

    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Fraction other = (Fraction) obj;
        return this.numerator == other.numerator && this.denominator == other.denominator;
    }

    @Override
    public int hashCode() {
        return numerator * 31 + denominator;
    }


}
























