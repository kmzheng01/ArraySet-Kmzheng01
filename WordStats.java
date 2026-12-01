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
        throw new UnsupportedOperationException("distinctWords: not written yet");
    }

    /** How many times each word appears.  {"to","be","to"} -> {to=2, be=1} */
    public static HashMap<String, Integer> countWords(String[] words) {
        throw new UnsupportedOperationException("countWords: not written yet");
    }

    /** The word that appears most often.  If two or more tie, the one that comes
     *  FIRST alphabetically (use compareTo).  An empty array gives null. */
    public static String mostCommon(String[] words) {
        throw new UnsupportedOperationException("mostCommon: not written yet");
    }

    /** The words that appear in BOTH arrays, each once.
     *  Neither array may change. */
    public static HashSet<String> sharedWords(String[] a, String[] b) {
        throw new UnsupportedOperationException("sharedWords: not written yet");
    }
}
