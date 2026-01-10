package agents;

import jade.core.Profile;
import jade.core.ProfileImpl;
import jade.core.Runtime;
import jade.wrapper.ContainerController;

public class MainContainer {

    public static void main(String[] args) {

        Runtime runtime = Runtime.instance();
        Profile profile = new ProfileImpl();
        ContainerController container =
                runtime.createMainContainer(profile);

        try {
            // Agent ressource
            container.createNewAgent(
                    "ResourceAgent",
                    "agents.ResourceAgent",
                    null).start();

            // Agents test (concurrence)
            container.createNewAgent(
                    "Agent1",
                    "agents.TestAgent",
                    null).start();

            container.createNewAgent(
                    "Agent2",
                    "agents.TestAgent",
                    null).start();

            container.createNewAgent(
                    "Agent3",
                    "agents.TestAgent",
                    null).start();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
