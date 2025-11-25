import java.util.Collection;
import java.util.List;

/*
    filter() method is used to filter data based on some condition.
 */
public class FilteringElements {
    public static void show() {

        Collection<Movie> movies = List.of(
                new Movie("a", 10),
                new Movie("a", 10),
                new Movie("a", 10)
        );

        movies.stream()
                .filter(m -> m.getLikes() > 6)
                .forEach(m -> System.out.println(m.getTitle()));
    }
}