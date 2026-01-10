package agents;

import jade.core.Agent;
import jade.core.AID;
import jade.core.behaviours.CyclicBehaviour;
import jade.core.behaviours.OneShotBehaviour;
import jade.lang.acl.ACLMessage;

public class LamportAgent extends Agent {

    private int clock = 0;

    @Override
    protected void setup() {

        // Horloge initiale
        System.out.println("[" + getLocalName()
                + "] démarrage | horloge locale = " + clock);

        // 🔁 Réception des messages
        addBehaviour(new CyclicBehaviour() {
            @Override
            public void action() {

                ACLMessage msg = receive();
                if (msg != null) {

                    int receivedClock =
                            Integer.parseInt(
                                    msg.getUserDefinedParameter("clock"));

                    int oldClock = clock;
                    clock = Math.max(clock, receivedClock) + 1;

                    System.out.println("[" + getLocalName() + "] reçoit message de "
                            + msg.getSender().getLocalName()
                            + " | horloge reçue = " + receivedClock
                            + " | ancienne horloge = " + oldClock
                            + " | nouvelle horloge = " + clock);

                } else {
                    block();
                }
            }
        });

        // 📤 Envoi d’un message (test contrôlé)
        addBehaviour(new OneShotBehaviour() {
            @Override
            public void action() {

                doWait(1000); // décalage pour lisibilité

                int oldClock = clock;
                clock++;

                ACLMessage msg = new ACLMessage(ACLMessage.INFORM);
                msg.setContent("Hello");

                // Envoi vers agent1 si ce n’est pas agent1
                if (!getLocalName().equals("asmae")) {
                    msg.addReceiver(new AID("asmae", AID.ISLOCALNAME));
                }

                msg.addUserDefinedParameter("clock",
                        String.valueOf(clock));

                System.out.println("[" + getLocalName()
                        + "] envoie message | ancienne horloge = "
                        + oldClock + " | nouvelle horloge = " + clock);

                send(msg);
            }
        });
    }
}
