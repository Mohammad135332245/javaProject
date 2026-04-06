import java.util.ArrayList;

public class Editeur implements Gestion_Livre {

    public void ajouter_publication(Livre l){
        ArrayList<Chapitre> chapitres = l.getChapitres();
        for(int i=0;i<chapitres.size()-1;i++){
            int minIndex = i;
            for(int j=i+1;j<chapitres.size();j++){
                if(chapitres.get(j).getNumero() <
                        chapitres.get(minIndex).getNumero()){
                    minIndex = j;
                }
            }
            Chapitre temp = chapitres.get(i);
            chapitres.set(i, chapitres.get(minIndex));
            chapitres.set(minIndex, temp);
        }

    }


    public void Suppression(ArrayList<Livre> livres) {
        for (Livre l : livres) {
            ajouter_publication(l);
            if (l.getGenre().equals("Romance") && l.getChapitres().size() > 12) {
                ArrayList<Chapitre> anciens = l.getChapitres();
                ArrayList<Chapitre> nouv = new ArrayList<>();
                for (int j = 0; j < 11; j++) {
                    nouv.add(anciens.get(j));
                }
                for (int j = 0; j < anciens.size(); j++) {
                    if (anciens.get(j).getTitre().equalsIgnoreCase("Conclusion")) {
                        nouv.add(anciens.get(j));
                        break;
                    }
                }
                l.setChapitres(nouv);
            }
        }
    }
}