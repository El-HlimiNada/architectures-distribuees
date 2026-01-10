package agents;

import jade.core.Agent;
import jade.core.AID;
import jade.core.behaviours.CyclicBehaviour;
import jade.lang.acl.ACLMessage;

import java.util.HashSet;
import java.util.Set;

public class CoordinatorAgent extends Agent {

    private int id;
    private int leaderID = -1;
    private Set<Integer> receivedIDs = new HashSet<>();
    private int totalAgents = 3;

    @Override
    protected void setup() {
        id = Integer.parseInt(getArguments()[0].toString());
        System.out.println(getLocalName() + " lancé avec ID = " + id);

        addBehaviour(new CyclicBehaviour() {
            @Override
            public void action() {
                ACLMessage msg = receive();
                if (msg != null) {
                    if (msg.getContent().startsWith("ID:")) {
                        int receivedId = Integer.parseInt(msg.getContent().split(":")[1]);
                        receivedIDs.add(receivedId);
                    } else if (msg.getContent().startsWith("LEADER:")) {
                        leaderID = Integer.parseInt(msg.getContent().split(":")[1]);
                        System.out.println(getLocalName() + " reconnait leader = agent" + leaderID);
                    }
                } else {
                    block();
                }

                // Une fois tous les IDs reçus
                if (receivedIDs.size() == totalAgents - 1 && leaderID == -1) {
                    receivedIDs.add(id); // Ajouter son propre ID
                    leaderID = receivedIDs.stream().max(Integer::compareTo).get();

                    if (leaderID == id) {
                        System.out.println("👑 " + getLocalName() + " est le LEADER");
                        // Informer tous les autres
                        for (int i = 1; i <= totalAgents; i++) {
                            if (i != id) {
                                ACLMessage msgLeader = new ACLMessage(ACLMessage.INFORM);
                                msgLeader.addReceiver(new AID("agent" + i, AID.ISLOCALNAME));
                                msgLeader.setContent("LEADER:" + id);
                                send(msgLeader);
                            }
                        }
                    }
                }
            }
        });

        // Envoyer son ID aux autres
        addBehaviour(new jade.core.behaviours.OneShotBehaviour() {
            @Override
            public void action() {
                for (int i = 1; i <= totalAgents; i++) {
                    if (i != id) {
                        ACLMessage msg = new ACLMessage(ACLMessage.INFORM);
                        msg.addReceiver(new AID("agent" + i, AID.ISLOCALNAME));
                        msg.setContent("ID:" + id);
                        send(msg);
                    }
                }
            }
        });
    }
}
