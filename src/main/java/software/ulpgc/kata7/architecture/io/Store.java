package software.ulpgc.kata7.architecture.io;

import software.ulpgc.kata7.architecture.Model.Movie;

import java.sql.SQLException;
import java.util.stream.Stream;

public interface Store {
    Stream<Movie> movies() throws SQLException;
}
