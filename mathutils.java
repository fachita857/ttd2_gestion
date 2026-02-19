
package sn.thiane.l2gl.app.model;

public class MathUtils {

    public static double arrondir(double valeur) {
        return Math.round(valeur * 100.0) / 100.0;
    }
}
