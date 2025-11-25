public class utils {
    public static <T extends Comparable> T max(T first, T second){
        return (first.compareTo(second)) < 0 ? second : first;
    }
}
