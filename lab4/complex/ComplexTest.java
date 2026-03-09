package complex;

// Generic Interface
interface Complex<T> {

    T getReal();
    T getImaginary();

    Complex<T> add(Complex<T> z);
    Complex<T> subtract(Complex<T> z);
    Complex<T> multiply(Complex<T> z);
    Complex<T> divide(Complex<T> z);
}


// Implementation using Double
class DoubleComplex implements Complex<Double> {

    private Double real;
    private Double imaginary;

    public DoubleComplex(Double real, Double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    @Override
    public Double getReal() {
        return real;
    }

    @Override
    public Double getImaginary() {
        return imaginary;
    }

// instance method
    @Override
    public Complex<Double> add(Complex<Double> z) {

        Double newReal = this.real + z.getReal();
        Double newImag = this.imaginary + z.getImaginary();

        return new DoubleComplex(newReal, newImag);
    }

    @Override
    public Complex<Double> subtract(Complex<Double> z) {

        Double newReal = this.real - z.getReal();
        Double newImag = this.imaginary - z.getImaginary();

        return new DoubleComplex(newReal, newImag);
    }

    @Override
    public Complex<Double> multiply(Complex<Double> z) {
// z1 × z2 = (ac − bd) + (ad + bc)i

        Double newReal = (this.real * z.getReal()) - (this.imaginary * z.getImaginary());
        Double newImag = (this.real * z.getImaginary()) + (this.imaginary * z.getReal());

        return new DoubleComplex(newReal, newImag);
    }

    @Override
    public Complex<Double> divide(Complex<Double> z) {
// z1 / z2 =
// [(ac + bd) / (c² + d²)]
// +
// [(bc - ad) / (c² + d²)] i

        Double denominator = (z.getReal() * z.getReal()) +
                             (z.getImaginary() * z.getImaginary());

        Double newReal = ((this.real * z.getReal()) +
                         (this.imaginary * z.getImaginary())) / denominator;

        Double newImag = ((this.imaginary * z.getReal()) -
                         (this.real * z.getImaginary())) / denominator;

        return new DoubleComplex(newReal, newImag);
    }

    public void print() {
        System.out.println(real + " + " + imaginary + "i");
    }
}


// Test Class
public class ComplexTest {

    public static void main(String[] args) {

        DoubleComplex z1 = new DoubleComplex(4.0, 3.0);
        DoubleComplex z2 = new DoubleComplex(2.0, 1.0);

        System.out.print("z1 = ");
        z1.print();

        System.out.print("z2 = ");
        z2.print();

        Complex<Double> sum = z1.add(z2);
        System.out.print("Addition = ");
        ((DoubleComplex) sum).print();

        Complex<Double> sub = z1.subtract(z2);
        System.out.print("Subtraction = ");
        ((DoubleComplex) sub).print();

        Complex<Double> mul = z1.multiply(z2);
        System.out.print("Multiplication = ");
        ((DoubleComplex) mul).print();

        Complex<Double> div = z1.divide(z2);
        System.out.print("Division = ");
        ((DoubleComplex) div).print();
    }
}
