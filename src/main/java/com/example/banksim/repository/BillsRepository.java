package com.example.banksim.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BillsRepository extends JpaRepository<Bills,String>{
        @Query(value = """
            SELECT * FROM Bills WHERE :id = 1;
            """,nativeQuery = true)
        public List<UserRoles> getBill(@Param("id") Long id);
}
