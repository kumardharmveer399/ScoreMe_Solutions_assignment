public class Task2 {

    /*
     * Task 2 is an analysis-only task.
     * The detailed answers are provided in ANALYSIS.md.
     *
     * 1. ConcurrentModificationException occurs when a collection is
     *    changed while it is being iterated. For example, removing an
     *    item directly from an ArrayList inside a for-each loop can cause
     *    this exception.
     *
     * 2. The most likely code at line 142 is a loop that iterates over
     *    an ArrayList and modifies the same list, such as:
     *
     *    for (Transaction transaction : transactions) {
     *        if (condition(transaction)) {
     *            transactions.remove(transaction);
     *        }
     *    }
     *
     * 3. The safe fix is to use Iterator.remove() when removing an item
     *    during iteration. For simple filtering, removeIf() can also
     *    be used in Java 8 or above.
     */
}