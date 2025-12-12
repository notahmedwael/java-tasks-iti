public class Complex <T extends Number> {
    private T real;
    private T imag;
    public Complex(T real, T imag) {
        this.real = real;
        this.imag = imag;
    }

    public T getReal() {
        return real;
    }
    public T getImag() {
        return imag;
    }

    public void setReal(T real) {
        this.real = real;
    }

    public void setImag(T imag) {
        this.imag = imag;
    }

    @Override
    public String toString() {
        return "(" + real + "," + imag + ")";
    }

    public Complex<Double> add(Complex <? extends Number> c) {
        double newReal = real.doubleValue() + c.real.doubleValue();
        double newImag = imag.doubleValue() + c.imag.doubleValue();
        return new Complex<>(newReal, newImag);
    }
    public Complex<Double> sub(Complex <? extends Number> c) {
        double newReal = real.doubleValue() - c.real.doubleValue();
        double newImag = imag.doubleValue() - c.imag.doubleValue();
        return new Complex<>(newReal, newImag);
    }

    public Complex<Double> multiply(Complex <? extends Number> c) {
        double newReal = real.doubleValue() * c.real.doubleValue();
        double newImag = imag.doubleValue() * c.imag.doubleValue();
        return new Complex<>(newReal, newImag);
    }
    public Complex<Double> divide(Complex <? extends Number> c) {
        double newReal = real.doubleValue() / c.real.doubleValue();
        double newImag = imag.doubleValue() / c.imag.doubleValue();
        return new Complex<>(newReal, newImag);
    }

}
