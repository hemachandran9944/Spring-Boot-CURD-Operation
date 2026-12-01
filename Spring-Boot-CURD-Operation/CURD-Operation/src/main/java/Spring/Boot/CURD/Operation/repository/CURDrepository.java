package Spring.Boot.CURD.Operation.repository;

import Spring.Boot.CURD.Operation.modules.CTSmodules;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CURDrepository extends JpaRepository<CTSmodules, Long>{

}
