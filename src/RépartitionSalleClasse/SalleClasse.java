package RépartitionSalleClasse;

public class SalleClasse {

    int nomberBancs;
    int nomberEtudiants;

    public SalleClasse(int nomberBancs, int nomberEtudiants) {
        this.nomberBancs = nomberBancs;
        this.nomberEtudiants = nomberEtudiants;
    }


    public void AssignerEtudiantsParBanc() {
        int bancsPlace = nomberBancs * 2;
        boolean isNeeded = false;
        int howMuchNeed = 0;
        if (nomberEtudiants > bancsPlace) {
            isNeeded = true;
            // Assume (Etudiant = 7) & (bancs = 3*2) (1 Etudiant) could'nt seat.
            howMuchNeed = nomberEtudiants - bancsPlace;
        } else if (bancsPlace > nomberEtudiants) {
            // Here the reverse, the bancs supporting more the numbers of Etudiant.
            // Assume (Etudiant = 12) & (bancs = 8*2) (2 bancs still available).
            howMuchNeed = bancsPlace - nomberEtudiants;
        }

        for (int i = 1; i <= nomberBancs; i++) {
            int secondStudientInSecondPlace = i + 1;
            System.out.println("Banc " + i + " : Étudiant " + i + ", Étudiant " + secondStudientInSecondPlace + " ");
        }

        if (isNeeded) {
            for (int i = bancsPlace + 1; i <= nomberEtudiants; i++) {
                System.out.println("Étudiant " + i + " ne trouve pas de place");
            }
            System.out.println("Total : " + howMuchNeed + " Étudiant ne trove pas de place");
        } else {
            System.out.println(howMuchNeed + " " + "Places restent vide");
        }

    }


}
