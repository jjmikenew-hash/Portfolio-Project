public interface FantasyBasketball extends FantasyBasketballKernel {
    /**
     * Checks to make sure the roster has all 13 roster spots filled and has at
     * least one Center and one Point Guard.
     *
     * @return true if the roster is complete, false if otherwise
     * @ensures isRosterComplete = (|this| = 13 and numberInRole(Role.CENTER) >=
     *          1 and numberInRole(Role.POINT_GUARD) >= 1)
     */
    boolean isRosterComplete();

    /**
     * Removes all injured players from this.
     *
     * @updates this
     * @ensures this = {p : Player | p is in #this and not p.isInjured()}
     */
    void removeInjuredPlayers();

    /**
     * Gets rid of a player and replaces the empty spot with a new player.
     *
     * @param player1
     *            the player getting removed
     * @param player2
     *            the player getting added
     * @updates this
     * @requires player1 is in this and player2 is not null and player2 is not
     *           in this or player2.equals(player1)
     * @ensures this = (#this \ {player1}) union {player2}
     */
    void swapPlayer(Player player1, Player player2);

    /**
     * Trades a player from one team for a player from another team.
     *
     * @param player1
     *            the player on the team making the call
     * @param otherRoster
     *            the other team's roster
     * @param player2
     *            the player from the other team's roster
     * @updates this, otherRoster
     * @requires otherRoster is not null and this /= otherRoster and player1 is
     *           in this and player2 is in otherRoster and player2 is not in
     *           this and player1 is not in otherRoster
     * @ensures this = (#this \ {player1}) union {player2} and otherRoster =
     *          (#otherRoster \ {player2}) union {player1}
     */
    void tradePlayer(Player player1, FantasyBasketball otherRoster,
            Player player2);

    /**
     * Gives the number of players in object role with the same role/position
     *
     * @param role
     *            the position/role to count
     * @return the number of players in {@code this} with {@code role}
     * @requires role is not null
     * @ensures numberInRole = |{p : Player | p is in this and p.getRole() =
     *          role}|
     */
    int numberInRole(Role role);

}
