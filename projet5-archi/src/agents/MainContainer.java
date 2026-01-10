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
            container.createNewAgent(
                    "asmae",
                    "agents.LamportAgent",
                    null).start();

            container.createNewAgent(
                    "nada",
                    "agents.LamportAgent",
                    null).start();

            container.createNewAgent(
                    "zineb",
                    "agents.LamportAgent",
                    null).start();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
