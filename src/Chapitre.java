public class Chapitre {

    private String titre;
    private int page_debut;
    private int page_fin;
    private int numero;

    public Chapitre(String titre,int page_debut,int page_fin,int numero){

        this.titre = titre;
        this.page_debut = page_debut;
        this.page_fin = page_fin;
        this.numero = numero;
    }
    public String getTitre() {
        return titre;
    }
    public void setTitre(String titre) {
        this.titre = titre;
    }
    public int getPage_debut() {
        return page_debut;
    }
    public void setPage_debut(int page_debut) {
        this.page_debut = page_debut;
    }
    public int getPage_fin() {
        return page_fin;
    }
    public void setPage_fin(int page_fin) {
        this.page_fin = page_fin;
    }
    public int getNumero() {

        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }
}


