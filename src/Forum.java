import java.util.ArrayList;

public class Forum {

    private Maison_Publication maison;

    public Forum(Maison_Publication maison){
        this.maison = maison;
    }

    public void Prime() {
        Livre bestLivre = null;
        Auteur bestAuteur = null;
        int max = -1;
        for (Auteur a : maison.getAuteurs()) {
            for (Livre l : a.getLivres()) {
                if (l.getNb_copie_vendu() > max) {
                    max = l.getNb_copie_vendu();
                    bestLivre = l;
                    bestAuteur = a;
                }
            }
        }
        if (bestAuteur != null) {
            bestAuteur.setRevenue(bestAuteur.getRevenue() + 1500);
        }
    }

    public void Genre_Publication(){
        ArrayList<String> genres = new ArrayList<>();
        ArrayList<Integer> count = new ArrayList<>();
        for (Auteur a : maison.getAuteurs()) {
            for (Livre l : a.getLivres()) {
                String g = l.getGenre();
                int index = genres.indexOf(g);
                if (index == -1) {
                    genres.add(g);
                    count.add(1);
                } else {
                    count.set(index, count.get(index) + 1);
                }
            }
        }
        int max = 0;
        int maxIndex = 0;
        for (int i = 0; i < count.size(); i++) {
            if (count.get(i) > max) {
                max = count.get(i);
                maxIndex = i;
            }
        }
        System.out.println("Genre le plus présent : " + genres.get(maxIndex));
    }

}