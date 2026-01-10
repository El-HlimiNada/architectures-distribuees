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
            container.createNewAgent(
                    "resource",
                    "agents.FIFOResourceAgent",
                    null
            ).start();

            container.createNewAgent(
                    "asmae",
                    "agents.StudentAgent",
                    null
            ).start();

            container.createNewAgent(
                    "zineb",
                    "agents.StudentAgent",
                    null
            ).start();

            container.createNewAgent(
                    "nada",
                    "agents.StudentAgent",
                    null
            ).start();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
