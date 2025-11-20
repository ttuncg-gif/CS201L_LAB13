public class SortStats {
    public String fileName;
    public String sortName;
    public long comparisons;
    public long swaps;
    public long loops;
    public long timeNano;

    public SortStats(String fileName, String sortName) {
        this.fileName = fileName;
        this.sortName = sortName;
        this.comparisons = 0;
        this.swaps = 0;
        this.loops = 0;
        this.timeNano = 0;
    }
}
