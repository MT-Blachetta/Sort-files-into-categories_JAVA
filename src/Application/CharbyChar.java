package Application;

/**
 * Simple implementation of the {@link Algorithm} interface. The method
 * searches for the occurrence of a key within a title by comparing the
 * characters one by one.
 */
public class CharbyChar implements Algorithm {

        /** marker appended to the end of the title to detect termination */
        private static final char terminator = '|';

        /**
         * Performs a naive character-by-character search for {@code key}
         * within {@code title}.
         */
        public boolean stringmatch(String key, String title)

        {   // hier ist der Fehler NullpointerExeption
                // Reject empty search terms or titles
                if(key.isEmpty()|title.isEmpty())
                        return false;

                // Add a terminator to simplify end-of-string handling
                String checkstring = title + terminator;

                int key_length = key.length();

                int counter = 0;
                int keypos = 0;

                // Iterate through the title until a match is found or the terminator is hit
                while (true)
                {
                        if (keypos == key_length)
                        return true;

                        //Termination
                        if (checkstring.charAt(counter) == terminator)
                                return false;

                        if(key.charAt(keypos) == title.charAt(counter))
                        {
                                if(checkstring.charAt(counter+1) != terminator && (keypos < key_length - 1))
                                {

                                        if (key.charAt(keypos+1) == title.charAt(counter+1))
                                        {
                                        keypos++;
                                        }
                                        else{
                                        keypos = 0;
                                        }

                                }

                                else
                                {
                                keypos++;
                                }


                        }
                        else
                        {
                                keypos = 0;
                        }




                     counter++;

                }

        }




}
