package online_shop.market.repository;

import online_shop.market.entity.user.SystemUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<SystemUser, Long> {

}
