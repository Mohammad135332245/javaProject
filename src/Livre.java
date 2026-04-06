import java.util.ArrayList;

public class Livre {

    private String nom;
    private int nb_pages;
    private int nb_copie_vendu;
    private ArrayList<String> co_auteurs;
    private String auteur;
    private ArrayList<Chapitre> chapitres;
    private String genre;

    public Livre(String nom,int nb_pages,String genre,String auteur){

        this.nom = nom;
        this.nb_pages = nb_pages;
        this.genre = genre;
        this.auteur = auteur;

        this.nb_copie_vendu = 0;
        this.co_auteurs = new ArrayList<>();
        this.chapitres = new ArrayList<>();
    }
    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public int getNb_pages() {
        return nb_pages;
    }
    public void setNb_pages(int nb_pages) {
        this.nb_pages = nb_pages;
    }
    public int getNb_copie_vendu() {
        return nb_copie_vendu;
    }
    public ArrayList<Chapitre> getchapitres(){
        return chapitres;
    }
    public void setNb_copie_vendu(int nb_copie_vendu) {
        this.nb_copie_vendu = nb_copie_vendu;
    }
    public ArrayList<String> getCo_auteurs() {
        return co_auteurs;
    }
    public void setCo_auteurs(ArrayList<String> co_auteurs) {

        this.co_auteurs = co_auteurs;
    }
    public String getauteur() {

        return auteur;
    }
    public void setauteur(String auteur){
        this.auteur = auteur;
    }
    public String getGenre() {
        return genre;
    }
    public String getAuteur() {
        return auteur;
    }
    public Livre(ArrayList<Chapitre>  chapitres) {
        this.chapitres = chapitres;
    }

    public ArrayList<Chapitre>  getChapitres() {
        return chapitres;
    }

    public void setChapitres(ArrayList<Chapitre>  chapitres) {
        this.chapitres = chapitres;
    }
}

