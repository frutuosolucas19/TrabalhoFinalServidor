package model;

/**
 *
 * @author Matheus e Lucas
 */
public class JogadorPosicao {

    public String x;
    public String y;
    public String z;

    public JogadorPosicao() {
        x = "-30";
        y = "0";
        z = "60";
    }

    public JogadorPosicao(String x, String y, String z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
}
