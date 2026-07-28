@Repository
public interface DistributorRepository
        extends JpaRepository<DistributorEntity, Long> {

    boolean existsByEmail(String email);
}