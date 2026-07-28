@Entity
@Table(name="product_db")
@Data
public class ProductEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;


    private String productName;


    private String barcode;


    private String size;


    @ManyToOne
    private ManufacturerEntity manufacturer;

}