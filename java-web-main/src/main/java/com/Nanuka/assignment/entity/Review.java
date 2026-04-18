@Entity
public class Review {

    @Id
    @GeneratedValue
    private Long id;

    private String comment;

    @ManyToOne
    private Movie movie;
}