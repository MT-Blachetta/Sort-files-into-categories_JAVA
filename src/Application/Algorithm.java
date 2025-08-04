package Application;

/**
 * Defines the contract for string matching algorithms used by the
 * application. Implementations decide how a search term is located
 * inside a file name.
 */
public interface Algorithm {

        /**
         * Checks whether the {@code key} occurs within {@code title}.
         *
         * @param key   the search term to look for
         * @param title the text to search in
         * @return {@code true} if {@code key} is found in {@code title}
         */
        public boolean stringmatch (String key, String title);


}
