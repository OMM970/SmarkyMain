@Entity
@Table(name = "manufacturer_db")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Manufactss())

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long manufacturerId;

    private String companyName;

    private String contactPerson;

    private String email;

    private String phoneNumber;

    private String address;

    private String status;
}