import java.util.Collection;
import java.util.Comparator;
import java.util.List;

/*
    map() method is used to transform values in a string.
 */
public class StreamsDemo {
    public static void show(){

        Collection<Movie> movies = List.of(
                new Movie("c", 10),
                new Movie("b", 10),
                new Movie("a", 10)
        );

        movies.stream()
                .sorted((a, b) -> a.getTitle().compareTo(b.getTitle()))
                .forEach(m -> System.out.println(m.getTitle()));


        movies.stream()
                .sorted((Comparator.comparing(m -> m.getTitle())))
                .forEach(m -> System.out.println(m.getTitle()));

        movies.stream()
                .sorted((Comparator.comparing(Movie::getTitle)))
                .forEach(m -> System.out.println(m.getTitle()));

        movies.stream()
                .sorted((Comparator.comparing(Movie::getTitle).reversed()))
                .forEach(m -> System.out.println(m.getTitle()));

    }
}