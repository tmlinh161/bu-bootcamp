import java.io.*;
import java.util.ArrayList;
 
public class GradeAnalyzer {
 
    public static void main(String[] args) {
        // Step 1: read scores from file
        String filename = "scores.txt";
        ArrayList<Integer> scores = readScores(filename);

        // Step 2: calculate statistics
        double avg = calculateAverage(scores);
        int high = Integer.MIN_VALUE;
        int low = Integer.MAX_VALUE;
        if (scores.size() == 0) {
            high = 0;
            low = 0;
        } else {
            for (int i : scores) {
                if (high < i) {
                    high = i;
                }
            }
            for (int j : scores) {
                if (low > j) {
                    low = j;
                }
            }
        }

        // Step 3: write and print report
        String outputFile = "output.txt";
        writeReport(scores, avg, high, low, outputFile);
    }

    // Returns a list of valid scores read from the file
    public static ArrayList<Integer> readScores(String filename) {
        // your code here
        ArrayList<Integer> list = new ArrayList<>();
            try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.trim().isEmpty()) {
                        continue;
                    } try {
                        list.add(Integer.parseInt(line.trim()));
                    } catch (NumberFormatException e) {
                         System.out.println("Step 3 Warning: '" + line + "' is not a valid score. Skipping.");
                    }
                }
            } catch (IOException e) {
                System.out.println("Could not read file: " + e.getMessage());
            }
            return list;
    }

    // Returns the average of a list of scores, or 0.0 if the list is empty
    public static double calculateAverage(ArrayList<Integer> scores) {
        // your code here
        if (scores.size() == 0) {
            return 0.0;
        }
        double sum = 0;
        for (int n : scores) {
            sum += n;
        }
        double average = sum / scores.size();
        return average;
    } 

    // Writes and prints the report
    public static void writeReport(ArrayList<Integer> scores,
                                   double avg, 
                                   int high, 
                                   int low,
                                   String outputFile) {
        // your code here
        String filename = "scores.txt";
        ArrayList<Integer> list = new ArrayList<>();
        int total = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                total += 1;
                if (line.trim().isEmpty()) {
                    continue;
                } try {
                    list.add(Integer.parseInt(line.trim()));
                } catch (NumberFormatException e) {
                }
            }
        } catch (IOException e) {
            System.out.println("Could not read file: " + e.getMessage());
        }
        
        int A = 0;
        int B = 0;
        int C = 0;
        int D = 0;
        int F = 0;
        for (int i : list) {
            if (i < 60) {
                F += 1;
            } else if (i < 70) {
                D += 1;
            } else if (i < 80) {
                C += 1;
            } else if (i < 90) {
                B += 1;
            } else {
                A += 1;
            }
        }
        int invalid = total - scores.size();
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
            writer.write(String.format("=== Grade Analysis Report ==="));
            writer.newLine();
            writer.write(String.format("Total scores processed: %d%n", scores.size()));
            writer.write(String.format("Invalid lines skipped: %d%n", invalid));
            writer.newLine();
            writer.write(String.format("Average score: %.2f%n", avg));
            writer.write(String.format("Highest score: %d%n", high));
            writer.write(String.format("Lowest score: %d%n", low));
            writer.newLine();
            writer.write(String.format("Grade distribution:"));
            writer.newLine();
            writer.write(String.format("A (90-100): %d%n", A));
            writer.write(String.format("B (80-89): %d%n", B));
            writer.write(String.format("C (70-79): %d%n", C));
            writer.write(String.format("D (60-69): %d%n", D));
            writer.write(String.format("F (below 60): %d%n", F));            
        } catch (IOException e) {
            System.out.println("Could not write file: " + e.getMessage());
        }

        System.out.println("=== Grade Analysis Report ===");
        System.out.println("");
        System.out.println("Total scores processed: " + scores.size());
        System.out.println("Invalid lines skipped: " + invalid);
        System.out.println("");
        System.out.println("Average score: " + avg);
        System.out.println("Highest score: " + high);
        System.out.println("Lowest score: " + low);
        System.out.println("");
        System.out.println("Grade distribution:");
        System.out.println("");
        System.out.println("A (90-100): " + A);
        System.out.println("B (80-89): " + B);
        System.out.println("C (70-79): " + C);
        System.out.println("D (60-69): " + D);
        System.out.println("F (below 60): " + F); 
    }
}