public abstract class FantasyBasketballSecondary implements FantasyBasketball {

    @Override
    public final boolean isRosterComplete() {
        final int REQUIRED_ROSTER_SIZE = 13;

        boolean hasRightSize = (this.numberOfPlayers() == REQUIRED_ROSTER_SIZE);
        boolean hasCenter = (this.numberInRole(Role.CENTER) >= 1);
        boolean hasPointGuard = (this.numberInRole(Role.POINT_GUARD) >= 1);

        return hasRightSize && hasCenter && hasPointGuard;
    }

    @Override
    public final void removeInjuredPlayers() {
        Player[] healthyPlayers = new Player[this.numberOfPlayers()];
        int keptCount = 0;
        while (this.numberOfPlayers() > 0) {
            Player p = this.removeAnyPlayer();
            if (!p.isInjured()) {
                healthyPlayers[keptCount] = p;
                keptCount++;
            }
        }
        for (int i = 0; i < keptCount; i++) {
            this.addPlayer(healthyPlayers[i]);
        }
    }

    @Override
    public final void swapPlayer(Player player1, Player player2) {
        this.removePlayer(player1);
        this.addPlayer(player2);
    }

    @Override
    public final void tradePlayer(Player player1, FantasyBasketball otherRoster,
            Player player2) {
        Player myTradedPlayer = this.removePlayer(player1);
        Player theirTradedPlayer = otherRoster.removePlayer(player2);
        this.addPlayer(theirTradedPlayer);
        otherRoster.addPlayer(myTradedPlayer);
    }

    @Override
    public final String toString() {
        StringBuilder result = new StringBuilder("[");
        Player[] temp = new Player[this.numberOfPlayers()];
        int count = 0;

        while (this.numberOfPlayers() > 0) {
            Player p = this.removeAnyPlayer();
            temp[count] = p;
            result.append(p.toString());
            count++;
            if (this.numberOfPlayers() > 0) {
                result.append(", ");
            }
        }
        for (int i = 0; i < count; i++) {
            this.addPlayer(temp[i]);
        }

        result.append("]");
        return result.toString();
    }

    @Override
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof FantasyBasketball)) {
            return false;
        }

        FantasyBasketball otherRoster = (FantasyBasketball) obj;
        if (this.numberOfPlayers() != otherRoster.numberOfPlayers()) {
            return false;
        }

        boolean isEqual = true;
        Player[] temp = new Player[this.numberOfPlayers()];
        int count = 0;

        while (this.numberOfPlayers() > 0) {
            Player p = this.removeAnyPlayer();
            temp[count] = p;
            count++;
            if (!otherRoster.hasPlayer(p)) {
                isEqual = false;
            }
        }
        for (int i = 0; i < count; i++) {
            this.addPlayer(temp[i]);
        }
        return isEqual;
    }

    @Override
    public final int hashCode() {
        final int samples = 3;
        int result = 0;
        Player[] temp = new Player[this.numberOfPlayers()];
        int count = 0;

        while (this.numberOfPlayers() > 0 && count < samples) {
            Player p = this.removeAnyPlayer();
            temp[count] = p;
            result += p.hashCode();
            count++;
        }
        for (int i = 0; i < count; i++) {
            this.addPlayer(temp[i]);
        }
        return result;
    }
}
