import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

/*
    This program takes a text file name from user input and
    creates a copy of it with select words substituted for goofy alternatives.

    The words to be replaced and their replacements are determined by
    the contents of the file referred to by the constant SUB_DATA_FILE.
    Each line on this data file should include a target string and a
    replacement string delimited with an equals-sign and a space as in the demo subData.txt
*/

public class Revisor {
    public static void main(String[] args) {
        //Constants
        String SUB_DATA_FILE = "subData.txt";
        String SUB_DATA_DELIMITER = "=";



        // Gather and store word substitution data
        ArrayList<String> targetWords = new ArrayList<String>();
        ArrayList<String> replacementWords = new ArrayList<String>();

        File subdataFile = new File(SUB_DATA_FILE);
        Scanner subDataScanner;
        try {
            subDataScanner = new Scanner(subdataFile);
        } catch (FileNotFoundException e) {
            System.out.printf("ERROR: SUB_DATA_FILE file of name %s not found. Ensure file is present and path is correct.\n", SUB_DATA_FILE);
            return;
        }

        try {
            while (subDataScanner.hasNext()) {
                String[] thisLine = subDataScanner.nextLine().split(SUB_DATA_DELIMITER);
                targetWords.add(thisLine[0]);
                replacementWords.add(thisLine[1]);
            }
        } catch (Exception e) {
            System.out.printf("ERROR while scanning substitution data from %s. Ensure file contents are properly formatted.", SUB_DATA_FILE);
            subDataScanner.close();
            return;
        }
        subDataScanner.close();



        // Request and store input from user on which file to modify
        Scanner keyboardScanner = new Scanner(System.in);
        Scanner inputDocScanner;
        PrintWriter outputDocWriter;
        File inputFile;
        File outputFile;
        String outputFileName;
        while (true) {
            System.out.print("Enter name + path of doc to modify\n");
            String inputFileName = keyboardScanner.nextLine();
            inputFile = new File(inputFileName);

            // Open input file and ask for file name again if error
            try {
                inputDocScanner = new Scanner(inputFile);
            } catch (FileNotFoundException e) {
                System.out.printf("ERROR: file of name %s not found. Ensure file is present and path is correct.\n", inputFileName);
                continue;
            }
            break;
        }

        // Request and store input on which file to output to
        while (true){
            System.out.print("Enter name of doc to output to\n");
            outputFileName = keyboardScanner.nextLine();
            outputFile = new File(outputFileName);

            // Create output file and ask for file name again if error
            try {
                outputDocWriter = new PrintWriter(outputFile);
            } catch (FileNotFoundException e) {
                System.out.printf("ERROR: issue creating file %s.\n", outputFileName);
                continue;
            }
            break;
        }

        //Close keyboard scanner
        keyboardScanner.close();



        // Make substitutions and write to output file
        while (inputDocScanner.hasNext()) {
            String nextOutputLine = inputDocScanner.nextLine().toLowerCase();
            for (int i = 0; i < targetWords.size(); i++) {
                nextOutputLine = nextOutputLine.replaceAll(targetWords.get(i), replacementWords.get(i));
            }
            outputDocWriter.println(nextOutputLine);
        }
        inputDocScanner.close();
        outputDocWriter.close();



        // Completion message
        System.out.printf("Substitutions completed and written to %s\n", outputFileName);
    }
}
