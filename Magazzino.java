class Magazzino {
    private Prodotto elencoProdotti[];
    private int numeroProdotti; //indice

    Magazzino(int capienzaMassima){
        numeroProdotti = 0;
        elencoProdotti = new Prodotto[capienzaMassima];
    }

    boolean aggiungiProdotto(Prodotto p){
        //Magazino pieno return TRUE
        if(numeroProdotti < elencoProdotti.length){
            //AGGIUNGI
            elencoProdotti[numeroProdotti] = p;
            numeroProdotti++;
            return true;
        }else{
            return false;
        }
    } 
 
    void stampaInventario(){

        if(numeroProdotti > 0){
            for(int i = 0; i < numeroProdotti; i++){
                System.out.println("--------"  + "Prodotto " + i + "--------\n" + elencoProdotti[i].toString() + "\n");
            }
        }else{
            System.out.println("Nessun prodotto inserito!");
        }   
    }

    Prodotto cercaPerCodice(String codice){
        int i = 0;
        boolean trovato = false;

        while(i < elencoProdotti.length && !elencoProdotti[i].getCodice().equalsIgnoreCase(codice)){
            i++;
            if(elencoProdotti[i].getCodice().equalsIgnoreCase(codice)){
                trovato = true;
            }
        }

        if(trovato){
            return elencoProdotti[i];
        }else{
            return null;
        }
    }

}
