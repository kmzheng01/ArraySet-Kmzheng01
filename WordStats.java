/* WordStats.java  --  S3.23 Part C (Day 57).  YOURS TO FINISH.
 *
 * Part C is the opposite of Part A: here you SHOULD use Java's own
 * HashSet and HashMap (java.util).  Every word is already lower case.
 */
import java.util.HashMap;
import java.util.HashSet;

public class WordStats {

    /** Each different word once.  {"to","be","or","not","to","be"} -> {be, not, or, to} */
    public static HashSet<String> distinctWords(String[] words) {
        HashSet<String> output = new HashSet<>();

        for (String word : words) {
            output.add(word);
        }

        return output;
    }

    /** How many times each word appears.  {"to","be","to"} -> {to=2, be=1} */
    public static HashMap<String, Integer> countWords(String[] words) {
        HashMap<String, Integer> output = new HashMap<>();

        for (String word : words) {
            if (output.containsKey(word)) {
                output.put(word, output.get(word) + 1);
            } else {
                output.put(word, 1);
            }
        }

        return output;
    }

    /** The word that appears most often.  If two or more tie, the one that comes
     *  FIRST alphabetically (use compareTo).  An empty array gives null. */
    public static String mostCommon(String[] words) {
        String output = null;
        int count = 0;

        HashMap<String, Integer> map = countWords(words);

        for (String word : map.keySet()) {
            int currentCount = map.get(word);

            if (currentCount > count || (currentCount == count && word.compareTo(output) < 0)) {
                output = word;
                count = currentCount;
            }
        }

        return output;
    }

    /** The words that appear in BOTH arrays, each once.
     *  Neither array may change. */
    public static HashSet<String> sharedWords(String[] a, String[] b) {
        HashSet<String> set_a = distinctWords(a);
        HashSet<String> set_b = distinctWords(b);
        HashSet<String> output = new HashSet<>();

        for (String word : set_a) {
            if (set_b.contains(word)) {
                output.add(word);
            }
        }

        return output;
    }
}
