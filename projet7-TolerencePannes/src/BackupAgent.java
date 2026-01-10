import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import jade.core.behaviours.TickerBehaviour;
import jade.lang.acl.ACLMessage;

public class BackupAgent extends Agent {
    private boolean takeoverDone = false; // pour ne pas répéter le relais
    private long lastPingTime = System.currentTimeMillis(); // dernière fois qu'on a reçu un PING
    private final int TIMEOUT = 4000; // délai max avant de considérer MainAgent mort (ms)

    protected void setup() {
        System.out.println(getLocalName() + " démarré (BackupAgent)");

        // Écoute les PING du MainAgent
        addBehaviour(new CyclicBehaviour(this) {
            public void action() {
                ACLMessage msg = receive();
                if (msg != null && msg.getContent().equals("PING")) {
                    lastPingTime = System.currentTimeMillis(); // mise à jour du dernier PING
                    System.out.println(getLocalName() + " → reçoit PING de " + msg.getSender().getLocalName());
                } else {
                    block();
                }
            }
        });

        // Vérifie toutes les 2 secondes si MainAgent est vivant
        addBehaviour(new TickerBehaviour(this, 2000) {
            protected void onTick() {
                long now = System.currentTimeMillis();
                if (!takeoverDone && now - lastPingTime > TIMEOUT) {
                    // MainAgent considéré mort
                    System.out.println(getLocalName() + " ⚠️ MainAgent mort détecté !");
                    activateBackup();
                    takeoverDone = true;
                }
                // Sinon rien à afficher → plus de “toujours vivant”
            }
        });
    }

    private void activateBackup() {
        System.out.println(getLocalName() + " 🚀 prend le relais du MainAgent !");
        // Actions pour remplacer MainAgent ici
    }
}
