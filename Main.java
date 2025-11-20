import java.io.*;
import java.util.*;

public class Main {

    // ---------------------------------------------------------------------
    // READS comma-separated integer data (your file format)
    // ---------------------------------------------------------------------
    public static int[] readFileToArray(String fileName) throws Exception {
        List<Integer> list = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(fileName));

        String line;
        while ((line = br.readLine()) != null) {
            if (line.trim().isEmpty())
                continue;

            String[] parts = line.split(",");

            for (String p : parts) {
                list.add(Integer.parseInt(p.trim()));
            }
        }
        br.close();

        int[] arr = new int[list.size()];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = list.get(i);
        }
        return arr;
    }

    // ---------------------------------------------------------------------
    // RUN SORT + RECORD STATS
    // ---------------------------------------------------------------------
    public static SortStats runSort(String file, String sortName, int[] arr) {
        SortStats stats = new SortStats(file, sortName);
        Sorts.setStats(stats);

        long start = System.nanoTime();

        switch (sortName) {
            case "Bubble":
                Sorts.bubbleSort(arr);
                break;
            case "Insertion":
                Sorts.insertionSort(arr);
                break;
            case "MergeSort":
                Sorts.mergeSort(arr);
                break;
            case "QuickSort":
                Sorts.quickSort(arr);
                break;
            case "Selection":
                Sorts.selectionSort(arr);
                break;
        }

        long end = System.nanoTime();
        stats.timeNano = end - start;

        return stats;
    }

    // ---------------------------------------------------------------------
    // MAIN PROGRAM
    // ---------------------------------------------------------------------
    public static void main(String[] args) {
        try {
            // FILES (submission)
            String[] submitFiles = { "data1.txt", "data2.txt", "data3.txt" };
            String[] sorts = { "Bubble", "Insertion", "MergeSort", "QuickSort", "Selection" };

            List<SortStats> results = new ArrayList<>();

            // RUN EACH SORT ON EACH FILE
            for (String file : submitFiles) {
                int[] baseArray = readFileToArray(file);

                for (String sort : sorts) {
                    int[] copy = Arrays.copyOf(baseArray, baseArray.length);
                    results.add(runSort(file, sort, copy));
                }
            }

            // -------------------------------------------------------------
            // SORT RESULTS:
            // 1️⃣ BY SORT NAME (Bubble → Insertion → Merge → Quick → Selection)
            // 2️⃣ BY FILE (data1 → data2 → data3)
            // -------------------------------------------------------------
            List<String> order = Arrays.asList("Bubble", "Insertion", "MergeSort", "QuickSort", "Selection");

            results.sort((a, b) -> {

                // FIRST: sort by sort name order
                int sortCompare = order.indexOf(a.sortName) - order.indexOf(b.sortName);
                if (sortCompare != 0)
                    return sortCompare;

                // SECOND: sort by file number
                int fileA = a.fileName.contains("data1") ? 1 : a.fileName.contains("data2") ? 2 : 3;
                int fileB = b.fileName.contains("data1") ? 1 : b.fileName.contains("data2") ? 2 : 3;

                return fileA - fileB;
            });

            // -------------------------------------------------------------
            // WRITE OUTPUT — EXACTLY LIKE PROFESSOR FORMAT
            // -------------------------------------------------------------
            PrintWriter out = new PrintWriter("lab13_output.txt");

            out.printf("%-20s %-30s %-15s %-15s %-15s %-15s%n",
                    "Sort Name", "File", "Swaps", "Comparisons", "Loops", "NanoSeconds");

            out.println(
                    "-------------------------------------------------------------------------------------------------------");

            for (SortStats s : results) {

                String fileLabel = "";
                if (s.fileName.contains("data1"))
                    fileLabel = "1 (random)";
                if (s.fileName.contains("data2"))
                    fileLabel = "2 (ascending)";
                if (s.fileName.contains("data3"))
                    fileLabel = "3 (descending)";

                out.printf("%-20s %-30s %-15d %-15d %-15d %-15dns%n",
                        s.sortName,
                        fileLabel,
                        s.swaps,
                        s.comparisons,
                        s.loops,
                        s.timeNano);
            }

            out.close();
            System.out.println("DONE — Results stored in lab13_output.txt");

        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}
