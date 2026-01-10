package agents;

import jade.core.Agent;
import jade.core.AID;
import jade.core.behaviours.OneShotBehaviour;
import jade.lang.acl.ACLMessage;

public class StudentAgent extends Agent {

    @Override
    protected void setup() {
        System.out.println(getLocalName() + " lancé");

        addBehaviour(new OneShotBehaviour() {
            @Override
            public void action() {
                ACLMessage msg = new ACLMessage(ACLMessage.REQUEST);
                msg.addReceiver(new AID("resource", AID.ISLOCALNAME));
                msg.setContent("RESERVE");
                send(msg);
            }
        });
    }
}
