package com.example.ssmRest.users;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;



@Repository
public interface UserRepository extends JpaRepository<UserModel, Long> {

	UserModel findByEmail(String email);
	
	UserModel findByUuid(String uuid);
	
	@Query("SELECT s FROM UserModel s WHERE s.uuid= ?1")
	Optional<UserModel> findUserByUuid(String uuid);


	boolean existsByUuid(String uuid);
	
	
}
