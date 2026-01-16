package software.ulpgc.kata7.architecture.io;

import software.ulpgc.kata7.architecture.Model.Movie;

import java.util.stream.Stream;

public interface Recorder {
    public void put(Stream<Movie> movies);
}
