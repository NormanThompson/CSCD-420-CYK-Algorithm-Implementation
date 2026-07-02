import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        try {
            File inputFile = new File("input.txt");
            PrintWriter writer = new PrintWriter("output.txt");
            Scanner inputScan = new Scanner(inputFile);
                /*
                Basically the below section will read the grammar count at the top and then perform that amount of times.
                Each time the loop executes, it will create a new grammar object and read the correct amount of productions into it.
                We will then read the string count from the input file.
                We then execute the CYK algorithm using a method from my CYK class on each string. The algorithm returns true if the stirng is in the language.
                The algorithm returns false if the string is not in the language.
                 */
            int grammarCount = Integer.parseInt(inputScan.nextLine()); //read first line for # of grammars
            inputScan.nextLine();

            for (int i = 1; i <= grammarCount; i++) { //for each grammar, the below steps will be completed (assumes valid input)
                Grammar grammar = new Grammar();
                while (inputScan.hasNextLine()) { //read productions until we run into an empty line
                    String line = inputScan.nextLine();
                    if (line.isEmpty()) { //when we do run into an empty line, stop reading productions
                        break;
                    }
                    grammar.addProduction(line);
                }
                for (String production : grammar.getProductions()) { //this just prints out all the productions we added in the previous step
                    writer.println(production);
                }
                writer.println();
                int stringCount = Integer.parseInt(inputScan.nextLine()); //read the # of strings to be queried in the grammar
                for (int j = 0; j < stringCount; j++) { //for each string listed below the current grammar
                    String line = inputScan.nextLine();
                    boolean result = CYK.run(line, grammar); //check if the string is in the grammar
                    if (result) {
                        writer.println(line + " is in the language defined by the above grammar");
                    } else {
                        writer.println(line + " is NOT in the language defined by the above grammar");
                    }
                }
                writer.println();
                if (inputScan.hasNextLine()) { // if there is an extra line to read before the next grammar
                    inputScan.nextLine(); //skip that line
                }

            }
            inputScan.close();
            writer.close();
        } catch (Exception e) {
            System.out.println("Error in creating scanner or finding file");
            System.out.println(e);
        }
    }
}
