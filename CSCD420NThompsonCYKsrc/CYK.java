import java.util.*;


public class CYK {


    public static boolean run(String string, Grammar grammar) { //takes in a grammar and a string. At this point, nonterminalRules and terminalRules are already filled out.
        int n = string.length();
        Set<Character>[][] table = new HashSet[n][n + 1]; //setting up our table. The first coordinate is the start of a string and the second is the length of the string (starting at 1)

        for (int i = 0; i < n; i++) {
            /*
            First, we make a Hashset for each substirng equivalent in the string
            Each HashSet in this table represents a set of terminals that can produce the substring they represent if you start with them
            We only care about whether the last cell, cell {0}{n] contains the start symbol for the grammar. We will see that later
            */
            for (int j = 1; j <= n; j++) {
                table[i][j] = new HashSet<>();
            }
        }
        Map<Character, Set<Character>> terminalRules = grammar.getTerminalRules(); // setting our terminalRules
        Map<String, Set<Character>> nonterminalRules = grammar.getNonterminalRules(); // setting our nonterminalRules
        //the following sets up length 1 substrings, so this is coming from our terminalRules. here, we gain [0][1], [1][1], [2][1], etc... (all length 1 substrings)
        for (int i = 0; i < n; i++) {
            char terminal = string.charAt(i);
            if (terminalRules.containsKey(terminal)) {
                table[i][1].addAll(terminalRules.get(terminal));

            }
        }
        /*
        the following sets up length 2 substrings and greater. It's a quintuplly nested for loop, but only 3 of these run in O(n) time, so it should be fine for O(n^3)
        The first for loop using i is the length of the substring being examined. So we first do length 2, then
        length 3, then length 4, etc.... the same way we did in class.
        The second for loop using j is the start of the substring we are looking at, so it starts at the beginning
        of the substring for any length and then moves to the ned.
        The Third for loop using s is accounting for the possible partitions for substrings.
        For example, if our string is abbb and we are on the second iteration of i, then our
        substring for j = 0 will be abb. Then s would go from 1 to 2, so split after the first and second character.
        Then for each partition, we will split it into left and right, where the left part starts at [j] and has length [s]
        and the right part starts at [j+s] and has length [i-s]. This ensures we cover the whole substring since the length is
        i (and i - s + s = i) and the start should account for a shift in s for the break.
        Then we take the left and the right and combine them to make a key. if the key is contained in the nonterminalRules, then
        that means we can add ALL of the elements of the hashSet for that nonterminalRule value to the cell we are examining.
        We repeat this for each combination of left + right, which effectively gives us the cross product of the two,
        as the cross product of two sets is all ordered pairs of an element from the first set followed by an element of the second set.
        This process automates the creation of the whole table, and then at the end, we can check if the start is in [0][n]

         */
        for (int i = 2; i <= n; i++) {
            for (int j = 0; j <= n - i; j++) {
                for (int s = 1; s < i; s++) {
                Set<Character> left = table[j][s];
                Set<Character> right = table[j+s][i-s];
                for(char B: left){
                    for(char C: right){
                        String key = "" + B + C;
                        if(nonterminalRules.containsKey(key)){
                            table[j][i].addAll(nonterminalRules.get(key));
                        }
                    }
                }

                }
            }
        }
        char startSymbol = grammar.getStartSymbol();
        if(table[0][n].contains(startSymbol)){
            return true;
        }else{
            return false;

        }
    }






}

