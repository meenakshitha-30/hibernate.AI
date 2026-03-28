package com.hibernate.crud.Repository;

import com.hibernate.crud.dto.OwnerDTO;
import com.hibernate.crud.entity.Owner;

import java.util.List;

public class OwnerRepositoryImpl implements OwnerRepository {


    @Override
    public void saveOwner(Owner ownerDTO) {

    }

    @Override
    public void saveOwner(OwnerDTO ownerDTO) {

    }

    @Override
    public Owner findOwner(int ownerId) {
        return null;
    }

    @Override
    public void updatePetDetails(int ownerId, String petName) {

    }

    @Override
    public void deleteOwner(int ownerId) {

    }

    @Override
    public List<Owner> findAllOwner() {
        return List.of();
    }

    @Override
    public List<Object> findAllOwners() {
        return List.of();
    }

    @Override
    public List<Owner> findALLOwners() {
        return List.of();
    }
}

