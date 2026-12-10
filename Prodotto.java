class Prodotto{

    private String codice;
    private String nome;
    private double prezzo;
    private int quantita;

    Prodotto(String codice, String nome, double prezzo, int quantita){
        this.codice = codice;
        this.nome = nome;
        this.prezzo = prezzo;
        this.quantita = quantita;
    }


    /* SETTER */
    void setCodice(String codice){
        this.codice = codice;
    }

    void setNome(String nome){
        this.nome = nome;
    }

    void setPrezzo(double prezzo){
        this.prezzo = prezzo;
    }

    void setQuantita(int quantita){
        this.quantita = quantita;
    }

    /* GETTER */
    String getCodice(){
        return codice;
    }

    String getNome(){
        return nome;
    }

    double getPrezzo(){
        return prezzo;
    }

    int getQuantita(){
        return quantita;
    }

    /* TO STRING */
    @Override
    public String toString(){
        return "Codice prodotto: " + codice + "\nNome: " + nome + "\nPrezzo: " + prezzo + "\nQuantita': " + quantita;
    }
}
