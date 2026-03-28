package com.hibernate.crud.Service;

import com.hibernate.crud.dto.OwnerDTO;
import com.hibernate.crud.entity.Owner;
import com.hibernate.crud.Exception.DuplicateOwnerFoundException;
import com.hibernate.crud.Exception.OwnerNotFoundException;
import com.hibernate.crud.Repository.OwnerRepository;
import com.hibernate.crud.Repository.OwnerRepositoryImpl;
import com.hibernate.crud.util.MapperUtil;

import java.util.List;
import java.util.Objects;

public class OwnerServiceImpl implements OwnerService {
    private final OwnerRepository ownerRepository;
    public OwnerServiceImpl(){
        this.ownerRepository=new OwnerRepositoryImpl();
    }
    @Override
    public void saveOwner(OwnerDTO ownerDTO) throws DuplicateOwnerFoundException {
        Owner owner=ownerRepository.findOwner(ownerDTO.getId());
        if(Objects.nonNull(owner)){
            throw new DuplicateOwnerFoundException("Owner already exists");
        }
        ownerRepository.saveOwner(MapperUtil.DtoToEntity(ownerDTO));

    }


    @Override
    public OwnerDTO findOwner(int ownerId) throws OwnerNotFoundException {
        Owner owner=ownerRepository.findOwner(ownerId);
        if(Objects.isNull(owner)){
            throw new OwnerNotFoundException("owner not found");
        }
        return MapperUtil.EntityToDTO(owner);
    }

    @Override
    public void updatePetDetails(int ownerId, String petName) throws OwnerNotFoundException {
        Owner owner=ownerRepository.findOwner(ownerId);
        if(Objects.isNull(owner)){
            throw new OwnerNotFoundException("owner not found");
        }
        ownerRepository.updatePetDetails(ownerId, petName);
    }

    @Override
    public void deleteOwner(int ownerId) throws OwnerNotFoundException {
        Owner owner=ownerRepository.findOwner(ownerId);
        if(Objects.isNull(owner)){
            throw new OwnerNotFoundException("owner not found");
        }
        ownerRepository.deleteOwner((ownerId));
    }

    @Override
    public List<OwnerDTO> findAllOwner() {
        return List.of();
    }

    @Override
    public List<OwnerDTO> findAllOwners() {
        return List.of();
    }

    @Override
    public List<OwnerDTO> findALLOwners() {
        return List.of();
    }
}