/* SetTester.java  --  GIVEN, COMPLETE.  DO NOT MODIFY.  (Generated.)
 *
 *     javac *.java
 *     java SetTester
 *
 * Automatic marks for S3.23: 80 of 100.  The other 20 are Part B on the lab
 * sheet.  A group scores only if EVERY check in it passes.
 *
 * Parts A2 and A3 build their sets with the GIVEN load() method, not with your
 * add, so an unfinished A1 cannot cost you A2 or A3 marks as well.  But A2 and
 * A3 DO call your contains -- that is the point of them.
 * Any check that runs longer than 2 seconds is stopped.
 */
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;

public class SetTester {

    private static int earned = 0, possible = 0;
    private static volatile boolean groupOk;
    private static volatile String groupFail;

    public static void main(String[] args) {
        System.out.println("S3.23  Sets  --  automatic checks");
        System.out.println("=================================");
        System.out.println("PART A1  --  contains, add, remove");
        group("contains", 6, () -> {
            ArraySet<Integer> a = set(1, 2, 3, 4, 5);
            same(a.contains(1), "true", "contains(1) in [1, 2, 3, 4, 5]");
            same(a.contains(5), "true", "contains(5) in [1, 2, 3, 4, 5]");
            same(a.contains(3), "true", "contains(3) in [1, 2, 3, 4, 5]");
            same(a.contains(6), "false", "contains(6) in [1, 2, 3, 4, 5]");
            same(a.contains(0), "false", "contains(0) in [1, 2, 3, 4, 5]");
            chk_true(new ArraySet<Integer>().contains(7) == false, "contains on an empty set");
            ArraySet<Integer> big = set(1000, 2000);
            same(big.contains(Integer.valueOf(1000)), "true", "contains(1000) -- a NEW Integer object: compare with equals, not ==");
            ArraySet<String> f = set("kiwi", "pear", "fig", "lime");
            same(f.contains(new String("fig")), "true", "contains a NEW String \"fig\" -- equals, not ==");
            same(f.contains("plum"), "false", "contains(\"plum\")");
        });
        group("add, and duplicates are rejected", 8, () -> {
            ArraySet<Integer> s = new ArraySet<Integer>();
            same(s.add(3), "true", "add(3) after adding earlier values");
            same(s.add(3), "false", "add(3) after adding earlier values");
            same(s.add(4), "true", "add(4) after adding earlier values");
            same(s.add(5), "true", "add(5) after adding earlier values");
            same(s.add(4), "false", "add(4) after adding earlier values");
            same(s.add(3), "false", "add(3) after adding earlier values");
            same(s.size(), "3", "size after adding 3 3 4 5 4 3");
            same(show(s), "[3, 4, 5]", "elements after adding 3 3 4 5 4 3");
            ArraySet<String> t = new ArraySet<String>();
            same(t.add("fig"), "true", "add(\"fig\")");
            same(t.add(new String("fig")), "false", "add a NEW String \"fig\" -- already there");
            same(t.size(), "1", "size of the String set");
        });
        group("remove", 8, () -> {
            ArraySet<Integer> a = set(1, 2, 3, 4, 5);
            same(a.remove(3), "true", "remove(3)");
            same(a.remove(3), "false", "remove(3)");
            same(a.remove(9), "false", "remove(9)");
            same(a.remove(1), "true", "remove(1)");
            same(a.size(), "3", "size after removing 3, 3, 9, 1");
            same(show(a), "[2, 4, 5]", "elements after removing 3, 3, 9, 1");
            same(a.remove(2), "true", "remove(2), emptying the set");
            same(a.remove(4), "true", "remove(4), emptying the set");
            same(a.remove(5), "true", "remove(5), emptying the set");
            same(a.isEmpty(), "true", "isEmpty after removing everything");
            same(a.remove(2), "false", "remove from an empty set");
            ArraySet<String> f = set("kiwi", "pear", "fig", "lime");
            same(f.remove(new String("pear")), "true", "remove a NEW String \"pear\" -- equals, not ==");
            same(show(f), "[fig, kiwi, lime]", "Strings after removing pear");
        });

        System.out.println();
        System.out.println("PART A2  --  subset and superset");
        group("isSubsetOf", 6, () -> {
            ArraySet<Integer> a = set(1, 2, 3, 4, 5), b = set(4, 5, 6, 7, 8), c = set(1, 2, 3), e = set();
            ArraySet<Integer> p = set(5, 1), q = set(1, 2, 9);
            same(c.isSubsetOf(a), "true", "c.isSubsetOf(a) with c = [1, 2, 3], a = [1, 2, 3, 4, 5]");
            same(a.isSubsetOf(b), "false", "a.isSubsetOf(b) with a = [1, 2, 3, 4, 5], b = [4, 5, 6, 7, 8]");
            same(a.isSubsetOf(a), "true", "a.isSubsetOf(a) with a = [1, 2, 3, 4, 5], a = [1, 2, 3, 4, 5]");
            same(e.isSubsetOf(a), "true", "e.isSubsetOf(a) with e = [], a = [1, 2, 3, 4, 5]");
            same(a.isSubsetOf(e), "false", "a.isSubsetOf(e) with a = [1, 2, 3, 4, 5], e = []");
            same(p.isSubsetOf(a), "true", "p.isSubsetOf(a) with p = [1, 5], a = [1, 2, 3, 4, 5]");
            same(q.isSubsetOf(a), "false", "q.isSubsetOf(a) with q = [1, 2, 9], a = [1, 2, 3, 4, 5]");
        });
        group("isSupersetOf", 4, () -> {
            ArraySet<Integer> a = set(1, 2, 3, 4, 5), b = set(4, 5, 6, 7, 8), c = set(1, 2, 3), e = set();
            ArraySet<Integer> m = set(4, 5);
            same(a.isSupersetOf(c), "true", "a.isSupersetOf(c) with a = [1, 2, 3, 4, 5], c = [1, 2, 3]");
            same(c.isSupersetOf(a), "false", "c.isSupersetOf(a) with c = [1, 2, 3], a = [1, 2, 3, 4, 5]");
            same(a.isSupersetOf(e), "true", "a.isSupersetOf(e) with a = [1, 2, 3, 4, 5], e = []");
            same(b.isSupersetOf(m), "true", "b.isSupersetOf(m) with b = [4, 5, 6, 7, 8], m = [4, 5]");
            same(a.isSupersetOf(b), "false", "a.isSupersetOf(b) with a = [1, 2, 3, 4, 5], b = [4, 5, 6, 7, 8]");
        });

        System.out.println();
        System.out.println("PART A3  --  union, intersection, difference (each a NEW set)");
        group("union", 8, () -> {
            ArraySet<Integer> a = set(1, 2, 3, 4, 5), b = set(4, 5, 6, 7, 8), e = set();
            ArraySet<Integer> z = set(9, 10);
            same(show(a.union(b)), "[1, 2, 3, 4, 5, 6, 7, 8]", "a.union(b), a = [1, 2, 3, 4, 5], b = [4, 5, 6, 7, 8]");
            same(a.union(b).size(), "8", "size of a.union(b)");
            same(show(b.union(a)), "[1, 2, 3, 4, 5, 6, 7, 8]", "b.union(a), a = [1, 2, 3, 4, 5], b = [4, 5, 6, 7, 8]");
            same(b.union(a).size(), "8", "size of b.union(a)");
            same(show(a.union(z)), "[1, 2, 3, 4, 5, 9, 10]", "a.union(z) with a = [1, 2, 3, 4, 5], z = [9, 10]");
            same(a.union(z).size(), "7", "size of a.union(z)");
            same(show(a.union(a)), "[1, 2, 3, 4, 5]", "a.union(a), a = [1, 2, 3, 4, 5], b = [4, 5, 6, 7, 8]");
            same(a.union(a).size(), "5", "size of a.union(a)");
            same(show(a.union(e)), "[1, 2, 3, 4, 5]", "a.union(e) with a = [1, 2, 3, 4, 5], e = []");
            same(a.union(e).size(), "5", "size of a.union(e)");
            same(show(e.union(a)), "[1, 2, 3, 4, 5]", "e.union(a) with e = [], a = [1, 2, 3, 4, 5]");
            same(e.union(a).size(), "5", "size of e.union(a)");
            same(show(a), "[1, 2, 3, 4, 5]", "a must NOT change");
            same(show(b), "[4, 5, 6, 7, 8]", "b must NOT change");
            same(a.union(e) != a, "true", "a.union(e) must be a NEW set, not a itself");
            ArraySet<String> f = set("kiwi", "pear", "fig", "lime"), g = set("plum", "fig", "kiwi", "date");
            same(show(f.union(g)), "[date, fig, kiwi, lime, pear, plum]", "union of two String sets");
        });
        group("intersection", 8, () -> {
            ArraySet<Integer> a = set(1, 2, 3, 4, 5), b = set(4, 5, 6, 7, 8), e = set();
            ArraySet<Integer> z = set(9, 10);
            same(show(a.intersection(b)), "[4, 5]", "a.intersection(b), a = [1, 2, 3, 4, 5], b = [4, 5, 6, 7, 8]");
            same(a.intersection(b).size(), "2", "size of a.intersection(b)");
            same(show(b.intersection(a)), "[4, 5]", "b.intersection(a), a = [1, 2, 3, 4, 5], b = [4, 5, 6, 7, 8]");
            same(b.intersection(a).size(), "2", "size of b.intersection(a)");
            same(show(a.intersection(z)), "[]", "a.intersection(z) with a = [1, 2, 3, 4, 5], z = [9, 10]");
            same(a.intersection(z).size(), "0", "size of a.intersection(z)");
            same(show(a.intersection(a)), "[1, 2, 3, 4, 5]", "a.intersection(a), a = [1, 2, 3, 4, 5], b = [4, 5, 6, 7, 8]");
            same(a.intersection(a).size(), "5", "size of a.intersection(a)");
            same(show(a.intersection(e)), "[]", "a.intersection(e) with a = [1, 2, 3, 4, 5], e = []");
            same(a.intersection(e).size(), "0", "size of a.intersection(e)");
            same(show(e.intersection(a)), "[]", "e.intersection(a) with e = [], a = [1, 2, 3, 4, 5]");
            same(e.intersection(a).size(), "0", "size of e.intersection(a)");
            same(show(a), "[1, 2, 3, 4, 5]", "a must NOT change");
            same(show(b), "[4, 5, 6, 7, 8]", "b must NOT change");
            same(a.intersection(e) != a, "true", "a.intersection(e) must be a NEW set, not a itself");
            ArraySet<String> f = set("kiwi", "pear", "fig", "lime"), g = set("plum", "fig", "kiwi", "date");
            same(show(f.intersection(g)), "[fig, kiwi]", "intersection of two String sets");
        });
        group("difference", 8, () -> {
            ArraySet<Integer> a = set(1, 2, 3, 4, 5), b = set(4, 5, 6, 7, 8), e = set();
            ArraySet<Integer> z = set(9, 10);
            same(show(a.difference(b)), "[1, 2, 3]", "a.difference(b), a = [1, 2, 3, 4, 5], b = [4, 5, 6, 7, 8]");
            same(a.difference(b).size(), "3", "size of a.difference(b)");
            same(show(b.difference(a)), "[6, 7, 8]", "b.difference(a), a = [1, 2, 3, 4, 5], b = [4, 5, 6, 7, 8]");
            same(b.difference(a).size(), "3", "size of b.difference(a)");
            same(show(a.difference(z)), "[1, 2, 3, 4, 5]", "a.difference(z) with a = [1, 2, 3, 4, 5], z = [9, 10]");
            same(a.difference(z).size(), "5", "size of a.difference(z)");
            same(show(a.difference(a)), "[]", "a.difference(a), a = [1, 2, 3, 4, 5], b = [4, 5, 6, 7, 8]");
            same(a.difference(a).size(), "0", "size of a.difference(a)");
            same(show(a.difference(e)), "[1, 2, 3, 4, 5]", "a.difference(e) with a = [1, 2, 3, 4, 5], e = []");
            same(a.difference(e).size(), "5", "size of a.difference(e)");
            same(show(e.difference(a)), "[]", "e.difference(a) with e = [], a = [1, 2, 3, 4, 5]");
            same(e.difference(a).size(), "0", "size of e.difference(a)");
            same(show(a), "[1, 2, 3, 4, 5]", "a must NOT change");
            same(show(b), "[4, 5, 6, 7, 8]", "b must NOT change");
            same(a.difference(e) != a, "true", "a.difference(e) must be a NEW set, not a itself");
            ArraySet<String> f = set("kiwi", "pear", "fig", "lime"), g = set("plum", "fig", "kiwi", "date");
            same(show(f.difference(g)), "[lime, pear]", "difference of two String sets");
        });
        group("no built-in shortcuts in ArraySet.java", 4, () -> shortcuts());

        System.out.println();
        System.out.println("PART C  --  HashSet and HashMap (Day 57)");
        String[] t1 = words("the cat sat on the mat and the cat ran");
        String[] t2 = words("a dog and a cat sat by the door");
        String[] tie = words("pear fig cat pear fig");
        group("distinctWords", 5, () -> {
            same(show(WordStats.distinctWords(t1)), "[and, cat, mat, on, ran, sat, the]", "distinctWords of t1");
            same(WordStats.distinctWords(t1).size(), "7", "how many different words in t1");
            same(WordStats.distinctWords(new String[0]).size(), "0", "an empty array");
        });
        group("countWords", 7, () -> {
            HashMap<String, Integer> m = WordStats.countWords(t1);
            same(m.get("and"), "1", "count of \"and\" in t1");
            same(m.get("cat"), "2", "count of \"cat\" in t1");
            same(m.get("mat"), "1", "count of \"mat\" in t1");
            same(m.get("on"), "1", "count of \"on\" in t1");
            same(m.get("ran"), "1", "count of \"ran\" in t1");
            same(m.get("sat"), "1", "count of \"sat\" in t1");
            same(m.get("the"), "3", "count of \"the\" in t1");
            same(m.size(), "7", "number of keys");
            same(m.get("dog"), "null", "a word that is not there has no key");
        });
        group("mostCommon", 4, () -> {
            same(WordStats.mostCommon(t1), "the", "mostCommon of t1");
            same(WordStats.mostCommon(tie), "fig", "a tie goes to the word first alphabetically");
            same(WordStats.mostCommon(new String[0]), "null", "an empty array gives null");
        });
        group("sharedWords", 4, () -> {
            same(show(WordStats.sharedWords(t1, t2)), "[and, cat, sat, the]", "sharedWords(t1, t2)");
            same(String.join(" ", t1), "the cat sat on the mat and the cat ran", "t1 must not change");
            same(String.join(" ", t2), "a dog and a cat sat by the door", "t2 must not change");
        });

        System.out.println();
        System.out.println("EXTENSION  --  not marked");
        extension("symmetricDifference", () -> {
            ArraySet<Integer> a = set(1, 2, 3, 4, 5), b = set(4, 5, 6, 7, 8);
            same(show(a.symmetricDifference(b)), "[1, 2, 3, 6, 7, 8]", "symmetricDifference");
        });

        System.out.println();
        System.out.println("AUTOMATIC TOTAL: " + earned + " / " + possible);
        System.out.println("(Part B, the written questions, is the other 20.)");
    }

    // ------------------------------------------------------------------ helpers
    @SafeVarargs
    private static <E> ArraySet<E> set(E... values) {
        ArraySet<E> s = new ArraySet<E>();
        s.load(values);
        return s;
    }

    private static <E extends Comparable<E>> String show(ArraySet<E> s) {
        ArrayList<E> list = s.toList();
        Collections.sort(list);
        return list.toString();
    }

    private static <E extends Comparable<E>> String show(HashSet<E> s) {
        ArrayList<E> list = new ArrayList<E>(s);
        Collections.sort(list);
        return list.toString();
    }

    private static String[] words(String text) {
        return text.split(" ");
    }

    /** Reads ArraySet.java with comments and strings removed, then looks for
     *  the calls this lab bans. */
    private static void shortcuts() {
        String src;
        try {
            src = new String(Files.readAllBytes(Paths.get("ArraySet.java")));
        } catch (Exception e) {
            fail("could not read ArraySet.java -- run the tester from the project folder");
            return;
        }
        java.util.regex.Matcher todo = java.util.regex.Pattern.compile(
                "(contains|add|remove|isSubsetOf|isSupersetOf|union|intersection|difference)"
                + ": not written yet").matcher(src);
        if (todo.find()) {
            fail("finish every Part A method first (" + todo.group(1)
                 + " is not written yet) -- this group checks HOW they are written");
            return;
        }
        src = src.replaceAll("(?s)/\\*.*?\\*/", " ")
                 .replaceAll("//[^\\n]*", " ")
                 .replaceAll("\"(\\\\.|[^\"\\\\])*\"", "\"\"");
        String[] banned = {"items.contains(", "items.indexOf(", "items.lastIndexOf(",
                "items.containsAll(", "items.addAll(", "items.retainAll(",
                "items.removeAll(", "items.removeIf(", ".stream(", "HashSet", "TreeSet",
                "HashMap", "Collections."};
        String flat = src.replaceAll("\\s+", "");
        for (String b : banned) {
            if (flat.contains(b.replaceAll("\\s+", ""))) {
                fail("ArraySet.java uses " + b + " -- write that loop yourself");
                return;
            }
        }
        if (!flat.contains("newArrayList<E>(items)")) {
            fail("the given toList() has been changed");
        }
    }

    interface Check { void run(); }

    private static String runLimited(Check body) {
        final String[] failure = {null};
        Thread th = new Thread(() -> {
            try {
                body.run();
            } catch (UnsupportedOperationException e) {
                failure[0] = e.getMessage();
            } catch (StackOverflowError e) {
                failure[0] = "StackOverflowError -- a method that calls itself forever?";
            } catch (Throwable e) {
                failure[0] = "threw " + e.getClass().getSimpleName()
                        + (e.getMessage() == null ? "" : ": " + e.getMessage());
            }
        });
        th.setDaemon(true);
        th.start();
        try { th.join(2000); } catch (InterruptedException e) { }
        if (th.isAlive()) return "took longer than 2 seconds -- a loop that never ends?";
        return failure[0];
    }

    private static void group(String name, int points, Check body) {
        possible += points;
        groupOk = true;
        groupFail = "";
        String f = runLimited(body);
        if (f != null && groupOk) { groupOk = false; groupFail = f; }
        if (groupOk) {
            earned += points;
            System.out.printf("  PASS  %2d  %s%n", points, name);
        } else {
            System.out.printf("  FAIL   0  %s%n          -> %s%n", name, groupFail);
        }
    }

    private static void extension(String name, Check body) {
        groupOk = true;
        groupFail = "";
        String f = runLimited(body);
        if (f != null && groupOk) { groupOk = false; groupFail = f; }
        if (groupOk) System.out.printf("  PASS      %s%n", name);
        else if (groupFail.startsWith("extension")) System.out.printf("  --        %s  (not attempted)%n", name);
        else System.out.printf("  FAIL      %s%n          -> %s%n", name, groupFail);
    }

    private static void fail(String why) {
        if (!groupOk) return;
        groupOk = false;
        groupFail = why;
    }

    private static void chk_true(boolean ok, String what) {
        if (!groupOk) return;
        if (!ok) fail(what + ": wrong answer");
    }

    private static void same(Object got, Object want, String what) {
        if (!groupOk) return;
        if (!String.valueOf(got).equals(String.valueOf(want))) {
            groupOk = false;
            groupFail = what + ": expected " + want + " but got " + got;
        }
    }
}
