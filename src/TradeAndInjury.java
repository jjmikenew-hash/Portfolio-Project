public final class TradeAndInjury {

    private TradeAndInjury() {
    }

    public static void main(String[] args) {
        FantasyBasketball teamA = new FantasyBasketball1();
        FantasyBasketball teamB = new FantasyBasketball1();

        Player curry = new Player("Stephen Curry", Role.POINT_GUARD, false);
        Player jokic = new Player("Nikola Jokic", Role.CENTER, false);
        Player injuredGuard = new Player("Lonzo Ball", Role.POINT_GUARD, true);
        Player lebron = new Player("LeBron James", Role.SMALL_FORWARD, false);

        teamA.addPlayer(curry);
        teamA.addPlayer(injuredGuard);
        teamB.addPlayer(jokic);
        teamB.addPlayer(lebron);

        System.out.println("Team A before injury cleanup: " + teamA);
        teamA.removeInjuredPlayers();
        System.out.println("Team A after injury cleanup: " + teamA);

        // Trade Curry from Team A for Jokic from Team B
        teamA.tradePlayer(curry, teamB, jokic);

        System.out.println("Team A after trade: " + teamA);
        System.out.println("Team B after trade: " + teamB);
        System.out
                .println("Team A centers: " + teamA.numberInRole(Role.CENTER));
        System.out.println("Team A complete? " + teamA.isRosterComplete());
    }
}