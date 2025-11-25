import java.util.Collection;
import java.util.List;

/*
    map() method is used to transform values in a string.
 */
public class StreamsDemo {
    public static void show(){

        Collection<Movie> movies = List.of(
                new Movie("a", 10),
                new Movie("a", 10),
                new Movie("a", 10)
        );

         movies.stream()
                .map(movie -> movie.getTitle())
                .forEach(name -> System.out.println(name));
//        System.out.println(res);
    }
}
