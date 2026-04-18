@Entity
public class Movie {

    @Id
    @GeneratedValue
    private Long id;

    private String name;
    private String genre;

    @OneToMany(mappedBy = "movie")
    private List<Review> reviews;
}