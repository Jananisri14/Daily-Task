package java_oops;

import java.util.*;
import java.text.*;

// Interface
interface SearchbyGenre {
    void searchbyGenre(String genre);
}

// Interface
interface SearchbyTitle {
    void searchbyTitle(String title);
}

// Movie class
class Movie {

    private String title;
    private String description;
    private int rating;
    private String language;
    private Date rdate;
    private String country;
    private String genre;

    Movie(String title, String description, int rating, String language,
          Date date, String country, String genre) {

        this.title = title;
        this.description = description;
        this.rating = rating;
        this.language = language;
        this.rdate = date;
        this.country = country;
        this.genre = genre;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public void getMovieDetail() {
        System.out.println("Title: " + title +
                ", Description: " + description +
                ", Rating: " + rating +
                ", Language: " + language +
                ", Country: " + country +
                ", Genre: " + genre);
    }
}

// Catalog class implementing interfaces
public class MovieExample implements SearchbyTitle, SearchbyGenre {

    private static Date lastUpdated;
    private static List<Movie> MovieList = new ArrayList<>();

    @Override
    public void searchbyTitle(String title) {

    	
        for (Movie movie : MovieList) {
            if (movie.getTitle().equalsIgnoreCase(title)) {
                movie.getMovieDetail();
            }
        }
    }

    @Override
    public void searchbyGenre(String genre) {

        for (Movie movie : MovieList) {
            if (movie.getGenre().equalsIgnoreCase(genre)) {
                movie.getMovieDetail();
            }
        }
    }

    public static void main(String[] args) {

    	MovieExample c = new MovieExample();

        Calendar cal = Calendar.getInstance();
        DateFormat dateFormat = new SimpleDateFormat("MM/yyyy");
        Date date = cal.getTime();

        String todaysdate = dateFormat.format(date);
        System.out.println("Today's Date: " + todaysdate);

        Movie M1 = new Movie("AAA", "Drama", 3, "English", date, "France", "Action");
        MovieList.add(M1);

        Movie M2 = new Movie("BBB", "Story", 3, "English", date, "India", "Documentary");
        MovieList.add(M2);

        Movie M3 = new Movie("CCC", "Drama", 3, "English", date, "Italy", "Action");
        MovieList.add(M3);

        System.out.println("\nSearching Movie by Genre:");
        c.searchbyGenre("Action");

        System.out.println("\nSearching Movie by Title:");
        c.searchbyTitle("AAA");
    }
}