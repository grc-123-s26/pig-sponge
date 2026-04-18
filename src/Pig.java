public class Pig {

    /*
    * Create a method "pigLatin" that takes a string consisting of one or more 
    * all-lowercase words separated by spaces. It should return a new string 
    * converted to "pig Latin," where each word has its first letter moved to 
    * the back and the letters "ay" are added to the end of the word. However, 
    * words starting with a vowel (a, e, i, o, or u) should not be altered.
    *
    * Examples:
    *
    * pigLatin("something")  should return "omethingsay"
    * pigLatin("awesome")    should return "awesome" (words starting with a vowel should not be altered)
    * pigLatin("latin is a hard language")  should return "atinlay is a ardhay anguagelay"
    * pigLatin("y")  should return "yay"
    * pigLatin("e")   should return "e"
    */
    public static void main(String[] args) {
        // Test cases
        assertEqual(1, pigLatin("something"), "omethingsay");
        assertEqual(2, pigLatin("awesome"), "awesome");
        assertEqual(3, pigLatin("latin is a hard language"), "atinlay is a ardhay anguagelay");
        assertEqual(4, pigLatin("y"), "yay");
        assertEqual(5, pigLatin("e"), "e");
    }

    private static Boolean startsWithVowel(String word) {
    Character[] vowels = {'a', 'e', 'i', 'o', 'u'};
        for (Character vowel : vowels) {
            if (word.charAt(0) == vowel) {
                return true;
            }
        }
        return false; // No matching starting characters? The word doesn't start with a vowel
    }

    // Implement your solution here!
    public static String pigLatin(String sentence) {
        String[] words = sentence.split(" ");
        String newSentence = "";
        for (String word : words) {
            if (startsWithVowel(word)) {
                newSentence += word + " "; //Spaces were removed by the split, so add one on to the word
                continue;
            }
            String startingLetter = word.substring(0, 1); // "latin" > "l"
            String restOfWord = word.substring(1); // "latin" > "atin"
            String newWord = restOfWord + startingLetter + "ay "; // "latin" > "atin" + "l" + "ay "
            newSentence += newWord;
        }
        return newSentence.trim(); //Remove extra whitespace
    }









    // Method to help with testing, you do not need to read this.
    public static void assertEqual(int testNumber, String actual, String expected) {
        if (!expected.equals(actual)) {
        System.out.println("Test " + testNumber + " failed! Expected: '" + expected + "', but got: '" + actual + "'");
        } else {
        System.out.println("Test " + testNumber + " passed!");
        }
    }
    }
  
  