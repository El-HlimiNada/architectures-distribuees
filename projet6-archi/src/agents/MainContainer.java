package agents;

import jade.core.Profile;
import jade.core.ProfileImpl;
import jade.core.Runtime;
import jade.wrapper.AgentContainer;

public class MainContainer {

    public static void main(String[] args) {
        Runtime runtime = Runtime.instance();
        Profile profile = new ProfileImpl();
        AgentContainer container = runtime.createMainContainer(profile);

        try {
            container.createNewAgent("agent1",
                    "agents.CoordinatorAgent",
                    new Object[]{"1"}).start();

            container.createNewAgent("agent2",
                    "agents.CoordinatorAgent",
                    new Object[]{"2"}).start();

            container.createNewAgent("agent3",
                    "agents.CoordinatorAgent",
                    new Object[]{"3"}).start();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
