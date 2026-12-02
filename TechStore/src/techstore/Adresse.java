
package techstore;

public class Adresse {

    private String ville;
    private int codePostal;

    public Adresse(String ville, int codePostal) {
        this.ville = ville;
        this.codePostal = codePostal;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public int getCodePostal() {
        return codePostal;
    }

    public void setCodePostal(int codePostal) {
        this.codePostal = codePostal;
    }

    @Override
    public String toString() {
        return ville + " " + codePostal;
    }
}
