@Entity
@Table(name="distributor_region")
@Data
public class DistributorRegionEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String state;


    private String city;


    private String area;


    @ManyToOne
    private DistributorEntity distributor;

}