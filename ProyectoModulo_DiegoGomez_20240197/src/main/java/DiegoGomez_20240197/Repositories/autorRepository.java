package DiegoGomez_20240197.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface autorRepository extends JpaRepository<autorRepository, Long> {
}
