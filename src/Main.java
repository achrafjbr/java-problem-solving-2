import NavigationRobot.Commandes;
import NavigationRobot.RobotNavigateur;
import RépartitionSalleClasse.SalleClasse;
import SystemeFacturationElectrique.FacturationElectrique;

public class Main {
    public static void main(String[] args) {
        // FacturationElectrique facturationElectrique =new  FacturationElectrique(350);
        // facturationElectrique.calculerLaFactureElictrique();

        Commandes[] commands = {
                Commandes.UP,
                Commandes.UP,
                Commandes.DOWN,
                Commandes.RIGHT,
                Commandes.RIGHT,
                Commandes.LEFT,
        };

        //RobotNavigateur robotNavigateur = new RobotNavigateur(commands);
        //robotNavigateur.changerLaPositionDeRobot();
        //robotNavigateur.afficherLaPositionFinale();
        //robotNavigateur.restPositionInitialeDeRobot();

        new SalleClasse(3,7).AssignerEtudiantsParBanc();


    }
}