
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

/*
    collectors are used to collect the stream result into data sturcturs like list, set and map etc.
 */
public class StreamsDemo {
    public static void show(){

        Collection<Movie> movies = List.of(
                new Movie("a", 10),
                new Movie("b", 20),
                new Movie("c", 30)
        );


        var res1 = movies.stream()
                .filter(m -> m.getLikes() > 10)
                .collect(Collectors.toList());

        var res2 = movies.stream()
                .filter(m -> m.getLikes() > 10)
                .collect(Collectors.toSet());

//        var res3 = movies.stream()
//                .filter(m -> m.getLikes() > 10)
//                .collect(Collectors.toMap());


        var res4 = movies.stream()
                .filter(m -> m.getLikes() > 10)
                .collect(Collectors.summarizingInt(Movie::getLikes));
        System.out.println(res4);
    }
}