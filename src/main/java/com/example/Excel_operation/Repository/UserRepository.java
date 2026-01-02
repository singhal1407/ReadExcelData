package com.example.Excel_operation.Repository;

import com.example.Excel_operation.Entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity,Long> {


}
