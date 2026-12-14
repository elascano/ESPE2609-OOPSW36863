package espe.edu.ec.calculator.control;

/**
 *
 * @author Julian Olalla, 404 Founders, @ESPE
 */
public class Operations {

    public float add(float addend1, float addend2) {
        float sum;
        sum = addend1 + addend2;
        return sum;
    }

    public float subtract(float sustractor1, float sustractor2) {
        float sust;
        sust = sustractor1 - sustractor2;
        return sust;
    }

    public float multiply(float number1, float number2) {
        float product;
        product = number1 * number2;
        return product;
    }

    public float divide(float dividend, float divisor) {
        float resid;
        resid = dividend / divisor;
        return resid;
    }      

}
