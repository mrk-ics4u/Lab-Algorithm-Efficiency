import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class DataLoader {

    // Reads one integer per line from a text file and returns them as an array.
    public static int[] load(String path) throws FileNotFoundException {
        ArrayList<Integer> values = new ArrayList<Integer>();
        Scanner sc = new Scanner(new File(path));
        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (!line.isEmpty()) {
                values.add(Integer.parseInt(line));
            }
        }
        sc.close();

        int[] result = new int[values.size()];
        for (int i = 0; i < values.size(); i++) {
            result[i] = values.get(i);
        }
        return result;
    }
}
