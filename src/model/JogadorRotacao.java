package model;

/**
 *
 * @author Matheus e Lucas
 */
public class JogadorRotacao {

    public String x;
    public String y;
    public String z;
    public String w;

    public JogadorRotacao() {
        x = "0";
        y = "0";
        z = "0";
        w = "0";
    }

    public JogadorRotacao(String x, String y, String z, String w) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.w = w;
    }
}
