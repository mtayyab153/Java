import java.util.Collection;
import java.util.List;

/*
    We have four different ways to slice streams i.e
    limit(n) -> limit no of elements
    skip(n) -> skip no of elements
    takeWhile(<predicate>) -> get elements until condition is true
    dropWhile(<predicate>) -> get elements until condition goes false
 */
public class StreamsDemo {
    public static void show(){

        Collection<Movie> movies = List.of(
                new Movie("abc", 10),
                new Movie("def", 20),
                new Movie("xy2", 30)
        );

        //limit
        movies.stream()
                .limit(2)
                .forEach(m -> System.out.println(m.getTitle()));

        //skip
        movies.stream()
                .skip(1)
                .forEach(m -> System.out.println(m.getTitle()));


        //talkeWhile
        movies.stream()
                .takeWhile(m -> m.getLikes() > 20)
                .forEach(m -> System.out.println(m.getTitle()));


        //dropWhile
        movies.stream()
                .dropWhile(movie -> movie.getLikes() > 10)
                .forEach(m -> System.out.println(m.getTitle()));


    }
}
