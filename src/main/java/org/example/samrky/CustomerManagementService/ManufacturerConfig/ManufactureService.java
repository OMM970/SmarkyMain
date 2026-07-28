@Service
@RequiredArgsConstructor
public class ManufactureService {


    private final ManufacturerRepo repository;


    public ManufacturerEntity register(ManufacturerReqDto request){

        ManufacturerEntity manufacturer =
                ManufacturerEntity.builder()
                .companyName(request.getCompanyName())
                .contactPerson(request.getContactPerson())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .address(request.getAddress())
                .status("ACTIVE")
                .build();


        return repository.save(manufacturer);
    }

}
