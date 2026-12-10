import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public abstract class FantasyBasketballTest {

    protected abstract FantasyBasketball constructorTest();

    private FantasyBasketball createFromArgs(Player... players) {
        FantasyBasketball fb = this.constructorTest();
        for (Player p : players) {
            fb.addPlayer(p);
        }
        return fb;
    }

    // Kernal and Standard Methods

    @Test
    public final void testConstructorEmpty() {
        FantasyBasketball fb = this.constructorTest();
        assertEquals(0, fb.numberOfPlayers());
    }

    @Test
    public final void testAddAndHasPlayer() {
        FantasyBasketball fb = this.constructorTest();
        Player p1 = new Player("P1", Role.POINT_GUARD, false);
        fb.addPlayer(p1);

        assertEquals(1, fb.numberOfPlayers());
        assertTrue(fb.hasPlayer(p1));
    }

    @Test
    public final void testRemovePlayerFromMultiple() {
        Player p1 = new Player("P1", Role.POINT_GUARD, false);
        Player p2 = new Player("P2", Role.CENTER, false);
        FantasyBasketball fb = this.createFromArgs(p1, p2);

        Player removed = fb.removePlayer(p1);
        assertEquals(p1, removed);
        assertFalse(fb.hasPlayer(p1));
        assertTrue(fb.hasPlayer(p2));
        assertEquals(1, fb.numberOfPlayers());
    }

    @Test
    public final void testRemoveAnyPlayerSingle() {
        Player p1 = new Player("P1", Role.CENTER, false);
        FantasyBasketball fb = this.createFromArgs(p1);

        Player removed = fb.removeAnyPlayer();
        assertEquals(p1, removed);
        assertEquals(0, fb.numberOfPlayers());
    }

    @Test
    public final void testClearAndNewInstance() {
        Player p1 = new Player("P1", Role.CENTER, false);
        FantasyBasketball fb = this.createFromArgs(p1);

        FantasyBasketball fresh = fb.newInstance();
        assertEquals(0, fresh.numberOfPlayers());

        fb.clear();
        assertEquals(0, fb.numberOfPlayers());
    }

    @Test
    public final void testTransferFrom() {
        Player p1 = new Player("P1", Role.POINT_GUARD, false);
        FantasyBasketball source = this.createFromArgs(p1);
        FantasyBasketball dest = this.constructorTest();

        dest.transferFrom(source);
        assertEquals(0, source.numberOfPlayers());
        assertEquals(1, dest.numberOfPlayers());
        assertTrue(dest.hasPlayer(p1));
    }

    // Secondary Methods

    @Test
    public final void testNumberInRole() {
        Player pg1 = new Player("PG1", Role.POINT_GUARD, false);
        Player pg2 = new Player("PG2", Role.POINT_GUARD, false);
        Player c1 = new Player("C1", Role.CENTER, false);
        FantasyBasketball fb = this.createFromArgs(pg1, pg2, c1);

        assertEquals(2, fb.numberInRole(Role.POINT_GUARD));
        assertEquals(1, fb.numberInRole(Role.CENTER));
        assertEquals(0, fb.numberInRole(Role.POWER_FORWARD));
    }

    @Test
    public final void testIsRosterCompleteTrue() {
        FantasyBasketball fb = this.constructorTest();
        fb.addPlayer(new Player("C1", Role.CENTER, false));
        fb.addPlayer(new Player("PG1", Role.POINT_GUARD, false));
        for (int i = 0; i < 11; i++) {
            fb.addPlayer(new Player("SF" + i, Role.SMALL_FORWARD, false));
        }
        assertTrue(fb.isRosterComplete());
    }

    @Test
    public final void testIsRosterCompleteMissingCenter() {
        FantasyBasketball fb = this.constructorTest();
        for (int i = 0; i < 13; i++) {
            fb.addPlayer(new Player("PG" + i, Role.POINT_GUARD, false));
        }
        assertFalse(fb.isRosterComplete());
    }

    @Test
    public final void testIsRosterCompleteWrongSize() {
        FantasyBasketball fb = this.createFromArgs(
                new Player("C1", Role.CENTER, false),
                new Player("PG1", Role.POINT_GUARD, false));
        assertFalse(fb.isRosterComplete());
    }

    @Test
    public final void testRemoveInjuredPlayersMixed() {
        Player healthy = new Player("Healthy", Role.CENTER, false);
        Player injured = new Player("Injured", Role.POINT_GUARD, true);
        FantasyBasketball fb = this.createFromArgs(healthy, injured);

        fb.removeInjuredPlayers();
        assertEquals(1, fb.numberOfPlayers());
        assertTrue(fb.hasPlayer(healthy));
        assertFalse(fb.hasPlayer(injured));
    }

    @Test
    public final void testSwapPlayer() {
        Player p1 = new Player("P1", Role.CENTER, false);
        Player p2 = new Player("P2", Role.POWER_FORWARD, false);
        FantasyBasketball fb = this.createFromArgs(p1);

        fb.swapPlayer(p1, p2);
        assertFalse(fb.hasPlayer(p1));
        assertTrue(fb.hasPlayer(p2));
        assertEquals(1, fb.numberOfPlayers());
    }

    @Test
    public final void testTradePlayer() {
        Player p1 = new Player("P1", Role.POINT_GUARD, false);
        Player p2 = new Player("P2", Role.CENTER, false);
        FantasyBasketball team1 = this.createFromArgs(p1);
        FantasyBasketball team2 = this.createFromArgs(p2);

        team1.tradePlayer(p1, team2, p2);
        assertTrue(team1.hasPlayer(p2));
        assertFalse(team1.hasPlayer(p1));
        assertTrue(team2.hasPlayer(p1));
        assertFalse(team2.hasPlayer(p2));
    }

    // Common Methods

    @Test
    public final void testEqualsAndHashCode() {
        Player p1 = new Player("P1", Role.POINT_GUARD, false);
        Player p2 = new Player("P2", Role.CENTER, false);
        FantasyBasketball fb1 = this.createFromArgs(p1, p2);
        FantasyBasketball fb2 = this.createFromArgs(p2, p1);

        assertTrue(fb1.equals(fb2));
        assertEquals(fb1.hashCode(), fb2.hashCode());
    }

    @Test
    public final void testToStringEmptyAndNonEmpty() {
        FantasyBasketball empty = this.constructorTest();
        assertEquals("[]", empty.toString());

        Player p1 = new Player("P1", Role.CENTER, false);
        FantasyBasketball single = this.createFromArgs(p1);
        assertEquals("[" + p1.toString() + "]", single.toString());
    }
}