import jade.core.Agent;
import jade.core.AID;
import jade.core.behaviours.TickerBehaviour;
import jade.lang.acl.ACLMessage;

public class MainAgent extends Agent {
    private boolean alive = true;

    protected void setup() {
        System.out.println(getLocalName() + " démarré et vivant");

        // Heartbeat : envoyer PING toutes les 2 secondes
        addBehaviour(new TickerBehaviour(this, 2000) {
            protected void onTick() {
                if (alive) {
                    ACLMessage ping = new ACLMessage(ACLMessage.REQUEST);
                    ping.setContent("PING");
                    ping.addReceiver(new AID("BackupAgent", AID.ISLOCALNAME));
                    send(ping);
                    System.out.println(getLocalName() + " → envoie PING au BackupAgent");
                } else {
                    System.out.println(getLocalName() + " ❌ est tombé en panne !");
                }
            }
        });
    }

    // Méthode pour simuler la panne
    public void stopAgent() { alive = false; }
}
