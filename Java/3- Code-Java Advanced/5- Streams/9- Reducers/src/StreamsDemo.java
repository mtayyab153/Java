import java.util.Collection;
import java.util.List;

/*
    Reducers reduces stream of objects into a sinlge object.

    Some simple Reducers are:
        count()
        anyMatch(predicate)
        allMatch(predicate)
        noneMatch(predicate)
        findFirst()
        findAny()
        max(camparator)
        min(comparator)
 */
public class StreamsDemo {
    public static void show(){

        var movies = List.of(
                new Movie("a", 10),
                new Movie("b", 20),
                new Movie("c", 30)
        );

        var res1 = movies.stream()
                .anyMatch(m -> m.getLikes() > 10);
        System.out.println(res1);

        var res2 = movies.stream()
                .anyMatch(m -> m.getLikes() > 10);
        System.out.println(res2);

        var res3 = movies.stream()
                .anyMatch(m -> m.getLikes() > 10);
        System.out.println(res3);

        var res4 = movies.stream()
                .findFirst()
                        .get();
        System.out.println(res4.getTitle());

        var res5 = movies.stream()
                .findAny()
                        .get();
        System.out.println(res5.getTitle());

    }
}