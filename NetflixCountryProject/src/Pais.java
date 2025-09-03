/**
 *
 * @author Rafael Riki Nacimento de Oliveira
 */

public class Pais {
    private String sigla;
    private String pais;
    private int qtdeTitulos;
    private int qtdeShows;
    private int qtdeFilmes;
    private double tarifaBasica;
    private double tarifaStandard;
    private double tarifaPremium;

    public Pais(String sigla, String pais, int qtdeTitulos, int qtdeShows, int qtdeFilmes, double tarifaBasica,
            double tarifaStandard, double tarifaPremium) {
        this.sigla = sigla;
        this.pais = pais;
        this.qtdeTitulos = qtdeTitulos;
        this.qtdeShows = qtdeShows;
        this.qtdeFilmes = qtdeFilmes;
        this.tarifaBasica = tarifaBasica;
        this.tarifaStandard = tarifaStandard;
        this.tarifaPremium = tarifaPremium;
    }

    // Getters
    public String getSigla() {
        return sigla;
    }

    public String getPais() {
        return pais;
    }

    public int getQtdeTitulos() {
        return qtdeTitulos;
    }

    public int getQtdeShows() {
        return qtdeShows;
    }

    public int getQtdeFilmes() {
        return qtdeFilmes;
    }

    public double getTarifaBasica() {
        return tarifaBasica;
    }

    public double getTarifaStandard() {
        return tarifaStandard;
    }

    public double getTarifaPremium() {
        return tarifaPremium;
    }

    // Setters
    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public void setQtdeTitulos(int qtdeTitulos) {
        this.qtdeTitulos = qtdeTitulos;
    }

    public void setQtdeShows(int qtdeShows) {
        this.qtdeShows = qtdeShows;
    }

    public void setQtdeFilmes(int qtdeFilmes) {
        this.qtdeFilmes = qtdeFilmes;
    }

    public void setTarifaBasica(double tarifaBasica) {
        this.tarifaBasica = tarifaBasica;
    }

    public void setTarifaStandard(double tarifaStandard) {
        this.tarifaStandard = tarifaStandard;
    }

    public void setTarifaPremium(double tarifaPremium) {
        this.tarifaPremium = tarifaPremium;
    }

    @Override
    public String toString() {
        return "País: " + pais + " (" + sigla + ")\n" +
                "Quantidade de Títulos: " + qtdeTitulos + "\n" +
                "Quantidade de Shows: " + qtdeShows + "\n" +
                "Quantidade de Filmes: " + qtdeFilmes + "\n" +
                "Tarifa Básica: R$ " + tarifaBasica + "\n" +
                "Tarifa Standard: R$ " + tarifaStandard + "\n" +
                "Tarifa Premium: R$ " + tarifaPremium + "\n"; 
    }
}
