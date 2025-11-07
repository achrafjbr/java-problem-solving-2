package NavigationRobot;

public class RobotNavigateur {
    int up = 0;
    int down = 0;
    int left = 0;
    int right = 0;
    int xAxis = 0;
    int yAxis = 0;

    Commandes[] commands;

    public RobotNavigateur(Commandes[] commands) {
        this.commands = commands;
    }

    public void changerLaPositionDeRobot() {

        for (Commandes command : commands) {
            if (Commandes.RIGHT == command) {
                xAxis += right++;
            }
            if (Commandes.LEFT == command) {
                xAxis -= left--;
            }
            if (Commandes.UP == command) {
                yAxis += up++;

            }
            if (Commandes.DOWN == command) {
                yAxis += down--;
            }
        }
    }

    public void afficherLaPositionFinale() {
        System.out.println("La position actual de Robot : (" + xAxis + "," + yAxis + ")");
    }

    public void restPositionInitialeDeRobot() {
        xAxis =0;
        yAxis =0;

        System.out.println("Position finale : (" + xAxis + "," + yAxis + ")");
        System.out.print("Le robot est revenu au point de départ");
    }

}
