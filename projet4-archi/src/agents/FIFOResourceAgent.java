package agents;

import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import jade.lang.acl.ACLMessage;

import java.util.LinkedList;
import java.util.Queue;

public class FIFOResourceAgent extends Agent {

    private boolean available = true;
    private Queue<ACLMessage> queue = new LinkedList<>();

    @Override
    protected void setup() {
        System.out.println(getLocalName() + " lancé (FIFO)");

        addBehaviour(new CyclicBehaviour() {
            @Override
            public void action() {
                //methode pour lajout dans la file
                ACLMessage msg = receive();
                if (msg != null && "RESERVE".equals(msg.getContent())) {
                    queue.add(msg);
                    System.out.println("Ajouté à la file : "
                            + msg.getSender().getLocalName());
                }

                processQueue();
                block(300);
            }
        });
    }

    private void processQueue() {

        if (available && !queue.isEmpty()) {

            ACLMessage request = queue.poll();
            ACLMessage reply = request.createReply();

            available = false;
            reply.setContent("ACCEPTED");

            System.out.println("ACCEPTED → "
                    + request.getSender().getLocalName());

            send(reply);

            // Simulation de libération après traitement
            doWait(1000);
            available = true;
        }
    }
}
