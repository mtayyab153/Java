import java.util.List;

/*
    Let's say we have a list of movies and want to count the movies that has greater than 10 likes.
    So we have two approaches i.e
    Imperative Programming: How things should be done
    Functional Programming: What should be done
 */
public class StreamsDemo {
    List<Movie> movies = List.of(
            new Movie("a", 10),
            new Movie("b", 15),
            new Movie("c", 20)
    );

    //Imperative Programming
    int count = 0;
    for(var movie : movies)
        if(movie.getLikes() > 10)
            count++;

    //Declarative(Functional) Programming
    var count2 = movies.Stream()
            .filter(movie -> movie.getLikes() > 10)
            .count();
}
