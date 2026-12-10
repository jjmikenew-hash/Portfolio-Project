import components.standard.Standard;

public interface FantasyBasketballKernel extends Standard<FantasyBasketball> {

    /**
     * Adds toAdd to this.
     *
     * @param toAdd
     *            the player to be added
     * @updates this
     * @requires toAdd is not null and toAdd is not in this
     * @ensures this = #this union {toAdd}
     */
    public void addPlayer(Player toAdd);

    /**
     * Removes toRemove from this and returns it.
     *
     * @param toRemove
     *            the player to be removed
     * @return the player removed
     * @updates this
     * @requires toRemove is in this
     * @ensures this = #this \ {toRemove} and removePlayer = toRemove
     */
    public Player removePlayer(Player toRemove);

    /**
     * Removes and returns an arbitrary player from this.
     *
     * @return the player removed from this
     * @updates this
     * @requires |this| > 0
     * @ensures removeAnyPlayer is in #this and this = #this \ {removeAnyPlayer}
     */
    public Player removeAnyPlayer();

    /**
     * Reports the number of players in this.
     *
     * @return the size of this
     * @ensures numberOfPlayers = |this|
     */
    public int numberOfPlayers();

    /**
     * Reports whether p is in this.
     *
     * @param p
     *            the player to check for
     * @return true if p is in this, false otherwise
     * @requires p is not null
     * @ensures hasPlayer = (p is in this)
     */
    public boolean hasPlayer(Player p);

}
