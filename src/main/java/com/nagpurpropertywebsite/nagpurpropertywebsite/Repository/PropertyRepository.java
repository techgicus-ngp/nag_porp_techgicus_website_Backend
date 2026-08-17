package com.nagpurpropertywebsite.nagpurpropertywebsite.Repository;

import com.nagpurpropertywebsite.nagpurpropertywebsite.Entity.Enumration.Status;
import com.nagpurpropertywebsite.nagpurpropertywebsite.Entity.Property;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PropertyRepository extends JpaRepository<Property,Long> {

    List<Property> findByUserEmail(String email);

    List<Property> findByStatus(Status status);

    List<Property> findByUserId(Long userId);

    Page<Property> findAll(Pageable pageable);

    Page<Property> findByStatus(Status status,Pageable pageable);
}
