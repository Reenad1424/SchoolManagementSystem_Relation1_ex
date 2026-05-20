package org.example.schoolmanagment_relationi_ex.Repository;

import org.example.schoolmanagment_relationi_ex.Model.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AddressRepository extends JpaRepository<Address,Integer> {

    Address findAddressById(Integer id);

}
