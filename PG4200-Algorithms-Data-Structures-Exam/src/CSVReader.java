import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

// Reads alcohol values from the Wine Quality CSV datasets.
// Handles reading, combining, removes duplicates and preparing the data for sorting.

public class CSVReader {

    // Reads all alcohol values from given CSV files.
    // Datasets uses semicolon-separated values and alcohol value column is located at index 10.
    public static List<Double> readAlcoholValues(String filePath) throws IOException {
        List<Double> alcoholValues = new ArrayList<>();

        // Open file - reading
        BufferedReader br = new BufferedReader(new FileReader(filePath));

        String currentLine;
        boolean firstLine = true;

        // Read file line by line
        while ((currentLine = br.readLine()) != null) {

            // Skip header row (column names)
            if (firstLine) {
                firstLine = false;
                continue;
            }

            // Split row to columns using semicolon.
            // Parse alcohol value at index 10.
            // Add value to list.
            String[] columns = currentLine.split(";");
            double alcohol = Double.parseDouble(columns[10].trim());
            alcoholValues.add(alcohol);
        }
        // Close file after reading
        br.close();
        return alcoholValues;
    }

    // Read header row of CSV file and return the name of the alcohol column.
    public static String getColumnName(String filePath) throws IOException {

        // Ensures that the file is closed automatically.
        // Read header row and split into column names.
        // Return alcohol column name (index 10).
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String[] headers = br.readLine().split(";");
            return headers[10].trim();
        }
    }

    // Combines alcohol values from both wine list datasets.
    // Removes duplicates, shuffles the values and return as double array.
    public static double[] getCombinedArray() throws IOException {

        // Reads data from both datasets
        List<Double> whiteWine = readAlcoholValues("data/winequality-white.csv");
        List<Double> redWine = readAlcoholValues("data/winequality-red.csv");

        // Combine both wine lists together
        List<Double> allWines = new ArrayList<>();
        allWines.addAll(redWine);
        allWines.addAll(whiteWine);

        // Remove duplicates of alcohol values using HashSet
        List<Double> uniqueValues = new ArrayList<>(new HashSet<>(allWines));

        // Shuffle values for demonstration - avoid any accidental ordering patterns in dataset.
        // Especially to ensure Quick Sort pivot strategies are tested fairly.
        Collections.shuffle(uniqueValues);

        // Make an array with unique values
        double[] alcoholArray = new double[uniqueValues.size()];
        for (int i = 0; i < uniqueValues.size(); i++) {
            alcoholArray[i] = uniqueValues.get(i);
        }
        return alcoholArray;
    }
}
