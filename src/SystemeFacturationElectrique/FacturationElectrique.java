package SystemeFacturationElectrique;

public class FacturationElectrique {

    double unités;

    public FacturationElectrique(double unités) {
        this.unités = unités;
    }

    public void calculerLaFactureElictrique() {
        double tax = 0.10;
        double coutBrut = coutParTranches();
        System.out.println("Facture avant taxe :" + coutBrut +" MAD");

        double taxUnité =  coutBrut * tax;
        double total = taxUnité + coutBrut;

        System.out.println("Taxe (10%) : " + taxUnité +" MAD");

        System.out.print("Facture total :" + total +" MAD");
    }

    private double coutParTranches() {
        double coutBrut;
        if (unités <= 100) {
            coutBrut = unités * 0.8;
        } else if (100 < unités && unités <= 300) {
            coutBrut = 100 * 0.8 + (unités - 100) * 1.2;
        } else {
            coutBrut = 100 * 0.8 + 200 * 1.2 + (unités - 300) * 1.5;
        }
        return coutBrut;
    }
}
