package Application;

/**
 * Wrapper around a matching algorithm. Allows the strategy used for string
 * comparisons to be exchanged.
 */
public class Matcher {

        private Algorithm Methode;

        public Matcher (Algorithm X)
        {
                Methode = X;
        }

        /**
         * Delegates the search to the configured algorithm.
         */
        public boolean search (String s, String d)
        {
                boolean found = Methode.stringmatch(s, d);
                return found;
        }
}
