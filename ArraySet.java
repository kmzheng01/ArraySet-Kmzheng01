/* ArraySet.java  --  S3.23 Part A.  YOURS TO FINISH.
 *
 * A SET of values of type E, stored in an ArrayList.
 *   - No duplicates: a value is either in the set or it is not.
 *   - No order: there is no "first" element, and no get(i).
 *
 * THE RULE FOR THIS FILE (Paper 2 can ban built-in methods):
 *   You may use only  items.get(i)  items.set(i, v)  items.add(v)
 *                     items.remove(i)  (i is an INDEX)  and  items.size().
 *   Do NOT call items.contains, indexOf, lastIndexOf, containsAll, addAll,
 *   retainAll, removeAll or removeIf, and do not use HashSet / TreeSet.
 *   SetTester checks this.  Write the loops yourself.
 *
 * Calling YOUR OWN methods is fine (and expected): add can call contains,
 * isSupersetOf can call isSubsetOf, and so on.
 */
import java.util.ArrayList;

public class ArraySet<E> {

    private ArrayList<E> items;

    /** An empty set. */
    public ArraySet() {
        items = new ArrayList<E>();
    }

    /** The number of elements.  GIVEN. */
    public int size() {
        return items.size();
    }

    /** True if the set has no elements.  GIVEN. */
    public boolean isEmpty() {
        return items.size() == 0;
    }

    /** A copy of the elements, in no particular order.  GIVEN (the tester uses it). */
    public ArrayList<E> toList() {
        return new ArrayList<E>(items);
    }

    /** Puts every value in WITHOUT checking for duplicates.  GIVEN, for the
     *  tester only: it lets Parts A2 and A3 be marked even if your add is not
     *  finished.  Do not call it yourself. */
    @SafeVarargs
    public final void load(E... values) {
        for (E v : values) items.add(v);
    }

    /** For printing, e.g. { 3, 1, 2 } -- the order means nothing.  GIVEN. */
    public String toString() {
        String s = "{ ";
        for (int i = 0; i < items.size(); i++) {
            if (i > 0) s += ", ";
            s += items.get(i);
        }
        return s + " }";
    }

    // ================================================================ PART A1

    /** True if value is in the set.  Compare with equals, never ==. */
    public boolean contains(E value) {
        for (E val : items) {
            if (val.equals(value)) {
                return true;
            }
        }

        return false;
    }

    /** Adds value unless it is already there.
     *  Returns true if the set changed, false if value was already in it. */
    public boolean add(E value) {
        if (contains(value)) {
            return false;
        }

        items.add(value);
        return true;
    }

    /** Removes value if it is there.
     *  Returns true if the set changed, false if value was not in it. */
    public boolean remove(E value) {
        if (contains(value)) {
            return false;
        }

        items.remove(value);
        return true;
    }

    // ================================================================ PART A2

    /** True if EVERY element of this set is also in other. */
    public boolean isSubsetOf(ArraySet<E> other) {
        for (E val : items) {
            if (other.contains(val) == false) {
                return false;
            }
        }

        return true;
    }

    /** True if EVERY element of other is also in this set. */
    public boolean isSupersetOf(ArraySet<E> other) {
        return other.isSubsetOf(this);
    }

    // ================================================================ PART A3
    // Each returns a NEW set.  Neither this set nor other may change.

    /** Everything that is in this set, in other, or in both. */
    public ArraySet<E> union(ArraySet<E> other) {
        ArraySet output = new ArraySet();

        for (E val : this.toList()) {
            output.add(val);
        }

        for (E val : other.toList()) {
            output.add(val);
        }

        return output;
    }

    /** Only what is in BOTH sets. */
    public ArraySet<E> intersection(ArraySet<E> other) {
        ArraySet output = new ArraySet();
        for (E val : this.toList()) {
            if (other.contains(val)) {
                output.add(val);
            }
        }

        return output;
    }

    /** What is in this set but NOT in other. */
    public ArraySet<E> difference(ArraySet<E> other) {
        ArraySet output = new ArraySet();
        for (E val : items) {
            if (!other.contains(val)) {
                output.add(val);
            }
        }

        return output;
    }

    // ================================================================ EXTENSION
    // Not marked.  Everything in exactly ONE of the two sets.

    public ArraySet<E> symmetricDifference(ArraySet<E> other) {
        throw new UnsupportedOperationException("extension: symmetricDifference not written yet");
    }
}
