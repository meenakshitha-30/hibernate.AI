package com.hibernate.crud.Repository;

import com.hibernate.crud.dto.OwnerDTO;
import com.hibernate.crud.entity.Owner;


import java.util.List;

public interface OwnerRepository {

    void saveOwner(Owner ownerDTO);

    void saveOwner(OwnerDTO ownerDTO) ;
    Owner findOwner(int ownerId) ;

    void updatePetDetails(int ownerId,String petName);

    void deleteOwner(int ownerId) ;

    List<Owner> findAllOwner();

    List<Object> findAllOwners();

    List<Owner> findALLOwners();
}
