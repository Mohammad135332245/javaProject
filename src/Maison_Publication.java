import java.util.ArrayList;

public class Maison_Publication {

    private ArrayList<Auteur> auteurs;
    private double revenue;

    public Maison_Publication(){

        auteurs = new ArrayList<>();
        revenue = 0;
    }
    public ArrayList<Auteur> getAuteurs() {
        return auteurs;
    }
    public void setAuteurs(ArrayList<Auteur> auteurs) {
        this.auteurs = auteurs;
    }
    public double getRevenue() {
        return revenue;
    }
    public void setRevenue(double revenue) {
        this.revenue = revenue;
    }

    public void Suppression() {
        int maxIndex = 0;
        int minIndex = 0;
        int maxCoRedige = -1;
        int minPrincipal = Integer.MAX_VALUE;
        for (int i = 0; i < auteurs.size(); i++) {
            Auteur a = auteurs.get(i);
            int nbCoRedige = 0;
            int nbPrincipal = 0;
            for (Livre l : a.getLivres()) {
                // co-auteur
                if (l.getCo_auteurs().contains(a.getNom())) {
                    nbCoRedige++;
                }
                // auteur principal avec co-auteurs
                if (l.getAuteur().equals(a.getNom()) &&
                        l.getCo_auteurs().size() > 0) {
                    nbPrincipal++;
                }
            }
            // max co-rédigé
            if (nbCoRedige > maxCoRedige) {
                maxCoRedige = nbCoRedige;
                maxIndex = i;
            }
            // min principal co-rédigé
            if (nbPrincipal < minPrincipal) {
                minPrincipal = nbPrincipal;
                minIndex = i;
            }
        }
        // suppression
        if (maxIndex == minIndex) {
            auteurs.remove(maxIndex);
        } else {
            // supprimer le plus grand index d'abord
            if (maxIndex > minIndex) {
                auteurs.remove(maxIndex);
                auteurs.remove(minIndex);
            } else {
                auteurs.remove(minIndex);
                auteurs.remove(maxIndex);
            }
        }
    }
    private double calculRevenuMaison(){
        double total = 0;
        for (Auteur a : auteurs){
            total += a.Revenue_Total() * 0.3;
        }
        return total;
    }
    public void Suppression(double seuil){
        double rev = calculRevenuMaison();
        while (rev < seuil){
            for (Auteur a : auteurs){
                for (Livre l : a.getLivres()){
                    ArrayList<String> co = l.getCo_auteurs();
                    if (!co.isEmpty()){
                        co.remove(0);
                        break;
                    }
                }
            }
            rev = calculRevenuMaison();
        }
    }

}
