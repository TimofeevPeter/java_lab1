import java.util.*;

public class russianText {

    private static final String alphabet = "ёйцукенгшщзхъэждлорпавыфячсмитьбю";

    public static List<Character> findNoLetter(String text) {
        Set<Character> lettersText = new HashSet<>();
        String textDown = text.toLowerCase();

        for (int i = 0; i < textDown.length(); i++) {
            char c = textDown.charAt(i);
            if (alphabet.indexOf(c) != -1) {
                lettersText.add(c);
            }
        }
        List<Character> absent = new ArrayList<>();
        for (int i = 0; i < alphabet.length(); i++) {
            char letter = alphabet.charAt(i);
            if (!lettersText.contains(letter)) {
                absent.add(letter);
            }
        }
        return absent;
    }

}
