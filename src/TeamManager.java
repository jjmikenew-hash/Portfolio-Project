public class TeamManager {

    private final FantasyBasketball activeRoster;
    private final FantasyBasketball injuredReserve;

    public TeamManager() {
        this.activeRoster = new FantasyBasketball1();
        this.injuredReserve = new FantasyBasketball1();
    }

    public void draftPlayer(Player p) {
        if (p.isInjured()) {
            this.injuredReserve.addPlayer(p);
        } else {
            this.activeRoster.addPlayer(p);
        }
    }

    public void moveToIR(Player p) {
        if (this.activeRoster.hasPlayer(p)) {
            Player removed = this.activeRoster.removePlayer(p);
            this.injuredReserve.addPlayer(removed);
        }
    }

    public void activateFromIR(Player p) {
        if (this.injuredReserve.hasPlayer(p)) {
            Player recovered = this.injuredReserve.removePlayer(p);
            this.activeRoster.addPlayer(recovered);
        }
    }

    public boolean isReadyForGameDay() {
        return this.activeRoster.isRosterComplete();
    }

    public int totalContractedPlayers() {
        return this.activeRoster.numberOfPlayers()
                + this.injuredReserve.numberOfPlayers();
    }
}