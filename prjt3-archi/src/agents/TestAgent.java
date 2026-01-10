package agents;

import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import jade.core.behaviours.OneShotBehaviour;
import jade.lang.acl.ACLMessage;

public class TestAgent extends Agent {

    @Override
    protected void setup() {

        // 1️⃣ Envoyer la requête
        addBehaviour(new OneShotBehaviour() {
            @Override
            public void action() {
                ACLMessage msg = new ACLMessage(ACLMessage.REQUEST);
                msg.addReceiver(getAID("ResourceAgent"));
                msg.setContent("RESERVE");
                send(msg);

                System.out.println(getLocalName() + " a envoyé RESERVE");
            }
        });

        // 2️⃣ Recevoir la réponse
        addBehaviour(new CyclicBehaviour() {
            @Override
            public void action() {
                ACLMessage reply = receive();

                if (reply != null) {
                    System.out.println(
                            getLocalName() + " a reçu : "
                                    + reply.getContent());
                } else {
                    block();
                }
            }
        });
    }
}
