/**
 * This FantasyBasketball1 class is FantasyBasketball represented as a
 * singly-linked list with a smart dummy head node preFront and a cached length.
 *
 * @convention <pre>
 * $this.preFront /= null and
 * $this.length >= 0 and
 * the chain of nodes starting at $this.preFront.next is acyclic,
 * contains exactly $this.length nodes, every node has non-null data,
 * and no two nodes have equal data.
 * </pre>
 * @correspondence <pre>
 * this = {p : Player | p is the data field of some node reachable
 *         from $this.preFront.next}
 * </pre>
 */
public class FantasyBasketball1 extends FantasyBasketballSecondary {

    private final class Node {
        private Player data;
        private Node next;
    }

    private Node preFront;

    private int length;

    private void createNewRep() {
        this.preFront = new Node();
        this.preFront.next = null;
        this.length = 0;
    }

    public FantasyBasketball1() {
        this.createNewRep();
    }

    @Override
    public final void addPlayer(Player toAdd) {
        Node newNode = new Node();
        newNode.data = toAdd;
        newNode.next = this.preFront.next;

        this.preFront.next = newNode;
        this.length++;
    }

    @Override
    public final Player removeAnyPlayer() {
        Node removedNode = this.preFront.next;
        this.preFront.next = removedNode.next;
        this.length--;
        return removedNode.data;
    }

    @Override
    public final Player removePlayer(Player toRemove) {
        Node previous = this.preFront;
        Node current = this.preFront.next;

        while (current != null) {
            if (current.data.equals(toRemove)) {
                previous.next = current.next;
                this.length--;
                return current.data;
            }
            previous = current;
            current = current.next;
        }
        return null;
    }

    @Override
    public final int numberOfPlayers() {
        return this.length;
    }

    @Override
    public final boolean hasPlayer(Player p) {
        Node current = this.preFront.next;
        while (current != null) {
            if (current.data.equals(p)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    @Override
    public final FantasyBasketball newInstance() {
        try {
            return this.getClass().getConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new AssertionError(
                    "Cannot construct object of type " + this.getClass());
        }
    }

    @Override
    public final int numberInRole(Role role) {
        int count = 0;
        Node current = this.preFront.next;
        while (current != null) {
            if (current.data.getRole() == role) {
                count++;
            }
            current = current.next;
        }
        return count;
    }

    @Override
    public final void clear() {
        this.createNewRep();
    }

    @Override
    public final void transferFrom(FantasyBasketball source) {
        assert source != null : "Violation of: source is not null";
        assert source != this : "Violation of: source is not this";
        assert source instanceof FantasyBasketball1 : ""
                + "Violation of: source is of dynamic type FantasyBasketball1";

        FantasyBasketball1 localSource = (FantasyBasketball1) source;
        this.preFront = localSource.preFront;
        this.length = localSource.length;
        localSource.createNewRep();
    }
}
