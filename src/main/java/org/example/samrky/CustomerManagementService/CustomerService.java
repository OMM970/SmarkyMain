@Service
@RequiredArgsConstructor
public class CustomerRegistrationService {


    private final ManufacturerRepository manufacturerRepository;

    private final DistributorRepository distributorRepository;


    public CustomerRegisterResDto register(
            CustomerRegisterReqDto request
    ){

        switch(request.getCustomerType()){


            case MANUFACTURER:

                return registerManufacturer(request);


            case DISTRIBUTOR:

                return registerDistributor(request);


            default:

                throw new RuntimeException(
                        "Invalid customer type"
                );
        }

    }



    private CustomerRegisterResDto registerManufacturer(
            CustomerRegisterReqDto request
    ){

        if(manufacturerRepository
                .existsByEmail(request.getEmail())){

            throw new RuntimeException(
                    "Manufacturer already exists"
            );
        }


        ManufacturerEntity manufacturer =
                ManufacturerEntity.builder()
                .companyName(request.getCompanyName())
                .contactPerson(request.getContactPerson())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .address(request.getAddress())
                .status("ACTIVE")
                .createdAt(LocalDateTime.now())
                .build();


        ManufacturerEntity saved =
                manufacturerRepository.save(manufacturer);



        return CustomerRegisterResDto.builder()
                .id(saved.getManufacturerId())
                .type("MANUFACTURER")
                .name(saved.getCompanyName())
                .status(saved.getStatus())
                .build();

    }




    private CustomerRegisterResDto registerDistributor(
            CustomerRegisterReqDto request
    ){


        if(distributorRepository
                .existsByEmail(request.getEmail())){


            throw new RuntimeException(
                    "Distributor already exists"
            );
        }



        DistributorEntity distributor =
                DistributorEntity.builder()
                .companyName(request.getCompanyName())
                .contactPerson(request.getContactPerson())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .address(request.getAddress())
                .status("ACTIVE")
                .createdAt(LocalDateTime.now())
                .build();



        DistributorEntity saved =
                distributorRepository.save(distributor);



        return CustomerRegisterResDto.builder()
                .id(saved.getDistributorId())
                .type("DISTRIBUTOR")
                .name(saved.getCompanyName())
                .status(saved.getStatus())
                .build();

    }

}