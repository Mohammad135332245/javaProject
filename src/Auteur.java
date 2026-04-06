import java.util.ArrayList;

public class Auteur extends Personne {

    private ArrayList<Livre> livres;
    private String editeur;
    private double revenue;

    // CONSTRUCTORS
    public Auteur(String nom, int age, String editeur){
        super(nom, age);
        this.editeur = editeur;
        this.revenue = 0;
        this.livres = new ArrayList<>();
    }

    public Auteur(String nom, int age, String editeur, double revenue){
        super(nom, age);
        this.editeur = editeur;
        this.revenue = revenue;
        this.livres = new ArrayList<>();
    }

    // GETTERS & SETTERS
    public String getNom(){
        return this.nom;
    }

    public int getAge(){
        return this.age;
    }

    public ArrayList<Livre> getLivres(){
        return livres;
    }

    public void setLivres(ArrayList<Livre> livres){
        this.livres = livres;
    }

    public String getEditeur(){
        return editeur;
    }

    public void setEditeur(String editeur){
        this.editeur = editeur;
    }

    public double getRevenue(){
        return revenue;
    }

    public void setRevenue(double revenue){
        this.revenue = revenue;
    }

    // 1. Ajouter publication
    public void ajouter_publication(Livre l){

        if(!this.livres.contains(l)){

            // auteur principal OU co-auteur
            if(l.getAuteur().equals(this.nom) ||
                    l.getCo_auteurs().contains(this.nom)){

                this.livres.add(l);
            }
        }
    }

    // 2. Revenue total
    public double Revenue_Total(){

        double total = 0;

        for(Livre l : livres){

            int copies = l.getNb_copie_vendu();

            // auteur principal
            if(l.getAuteur().equals(this.nom)){
                total += copies * 50;
            }
            // 1er co-auteur
            else if(l.getCo_auteurs().size() >= 1 &&
                    l.getCo_auteurs().get(0).equals(this.nom)){
                total += copies * 25;
            }
            // 2eme co-auteur
            else if(l.getCo_auteurs().size() >= 2 &&
                    l.getCo_auteurs().get(1).equals(this.nom)){
                total += copies * 25;
            }
            // autres co-auteurs
            else if(l.getCo_auteurs().contains(this.nom)){
                total += copies * 15;
            }
        }

        return total;
    }

    // 3. Demande participation (top 2 livres)
    public ArrayList<Livre> demandeParticipation() throws Exception {

        if(livres.isEmpty()){
            throw new Exception("Liste des livres vide");
        }

        Livre max1 = null;
        Livre max2 = null;

        for(Livre l : livres){

            if(max1 == null || l.getNb_copie_vendu() > max1.getNb_copie_vendu()){
                max2 = max1;
                max1 = l;
            }
            else if(max2 == null || l.getNb_copie_vendu() > max2.getNb_copie_vendu()){
                max2 = l;
            }
        }

        ArrayList<Livre> result = new ArrayList<>();
        result.add(max1);

        if(max2 != null){
            result.add(max2);
        }

        return result;
    }
}