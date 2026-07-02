import java.util.*;
public class Grammar {
    private char startSymbol;
    private final List<String> productions;
    private final Map<Character, Set<Character>> terminalRules;
    private final Map<String, Set<Character>> nonterminalRules;


    public Grammar(){
        /*
        terminalRules and nonterminalRules are both hashmaps. the terminalRules are key value pairs for
        key is terminal and value is the set of nonterminals that produces that terminal.
        The nonterminalRules are key, value pairs where the key is the string of 2 nonterminals,
        and the value is the set of productions (the LHS) that produce that pair
        */
        productions = new ArrayList<>();
        terminalRules = new HashMap<>();
        nonterminalRules = new HashMap<>();
    }
    public void addProduction(String production){
        /*
        for this section:
        first we add the production to an Array List that stores all of our productions
        Then Split the production in the middle to get a LHS and RHS
        If there is only one production in our arrayList, we can use that fact to choose the LHS of that production as the start symbol
        I trim here because I wasn't able to get this to work without it. There is probably an extra space somewhere in the input txt
        The RHS determines whether we add a terminal rule or nonterminal rule. If the RHS is only one character, then we add it as a terminal rule. Otherwise, we add it as a nonterminal rule
        Adding a terminal rule, we define the terminal to be the only character in the string of split[1].
        Then if we don't already have that terminal as a key, we create a new hash set for that terminal
        If we do already have that terminal as a key, we skip that last step and just add the LHS to the value set.
        Adding a nonterminalRule is similar. We check if our hashmap for nonterminalRules already contains the key that is the pair of nonterminals.
        If we don't have that pair as a key, we make a new hashSet for it and put it as a key.
        If we do alreayd have that pair as a key, we just add the LHS to the hashset for it.
         */
        productions.add(production);
        String[] split = production.split("-->");
        char left = split[0].trim().charAt(0);
        String right = split[1].trim();
        if(productions.size() == 1){
            startSymbol = production.charAt(0);
        }
        if(right.length() == 1) {
            char terminal = right.charAt(0);
            if(!terminalRules.containsKey(terminal)){
                terminalRules.put(terminal, new HashSet<>());
            }
            terminalRules.get(terminal).add(left);
        }else{
            if(!nonterminalRules.containsKey(right)){
               nonterminalRules.put(right, new HashSet<>());
            }
            nonterminalRules.get(right).add(left);
        }
    }
    public char getStartSymbol(){ //returns start symbol
        return this.startSymbol;
    }
    public List<String> getProductions(){ //returns productions
        return this.productions;
    }

    public Map<Character, Set<Character>> getTerminalRules(){ //returns terminalRules
        return this.terminalRules;
    }
    public Map<String, Set<Character>> getNonterminalRules(){ //returns nonterminalRules
        return this.nonterminalRules;
    }


}
