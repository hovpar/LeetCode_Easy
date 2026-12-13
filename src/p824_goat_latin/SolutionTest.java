package p824_goat_latin;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {

    private final Solution s = new Solution();

    @Test
    void testLeetCodeExample1() {
        String input = "I speak Goat Latin";
        String expected = "Imaa peaksmaaa oatGmaaaa atinLmaaaaa";

        assertEquals(expected, s.toGoatLatin(input));
    }

    @Test
    void testLeetCodeExample2() {
        String input = "The quick brown fox jumped over the lazy dog";
        String expected = "heTmaa uickqmaaa rownbmaaaa oxfmaaaaa " + "umpedjmaaaaaa overmaaaaaaa hetmaaaaaaaa "
                + "azylmaaaaaaaaa ogdmaaaaaaaaaa";

        assertEquals(expected, s.toGoatLatin(input));
    }

    @Test
    void testSingleVowelWord() {
        assertEquals("applemaa", s.toGoatLatin("apple"));
    }

    @Test
    void testSingleConsonantWord() {
        assertEquals("atcmaa", s.toGoatLatin("cat"));
    }

    @Test
    void testUppercaseVowel() {
        assertEquals("Omaa", s.toGoatLatin("O"));
    }

    @Test
    void testUppercaseConsonant() {
        assertEquals("elloHmaa", s.toGoatLatin("Hello"));
    }

    @Test
    void testMultipleVowelWords() {
        String input = "apple orange umbrella";
        String expected = "applemaa orangemaaa umbrellamaaaa";

        assertEquals(expected, s.toGoatLatin(input));
    }

    @Test
    void testMixedCaseWords() {
        String input = "Apple Banana Orange";
        String expected = "Applemaa ananaBmaaa Orangemaaaa";

        assertEquals(expected, s.toGoatLatin(input));
    }

    @Test
    void testVowelAndConsonantAlternation() {
        String input = "I love algorithms";
        String expected = "Imaa ovelmaaa algorithmsmaaaa";

        assertEquals(expected, s.toGoatLatin(input));
    }

    @Test
    void testLongerSentence() {
        String input = "a b c d e";
        String expected = "amaa bmaaa cmaaaa dmaaaaa emaaaaaa";

        assertEquals(expected, s.toGoatLatin(input));
    }

}
