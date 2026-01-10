import jade.core.Profile;
import jade.core.ProfileImpl;
import jade.wrapper.AgentContainer;
import jade.wrapper.AgentController;
import jade.core.Runtime;

public class Main {
    public static void main(String[] args) {
        Runtime rt = Runtime.instance();
        Profile p = new ProfileImpl();
        AgentContainer container = rt.createMainContainer(p);

        try {
            AgentController mainAgent = container.createNewAgent("MainAgent", MainAgent.class.getName(), null);
            AgentController backupAgent = container.createNewAgent("BackupAgent", BackupAgent.class.getName(), null);

            mainAgent.start();
            backupAgent.start();

            // Simuler la panne après 10 secondes
            Thread.sleep(10000);
            mainAgent.suspend(); // MainAgent tombe en panne
            System.out.println("\nSimulation : MainAgent tombe en panne !\n");

        } catch (Exception e) { e.printStackTrace(); }
    }
}
