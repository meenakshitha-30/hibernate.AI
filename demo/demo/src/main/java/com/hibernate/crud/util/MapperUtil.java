package com.hibernate.crud.util;

import com.hibernate.crud.dto.OwnerDTO;
import com.hibernate.crud.entity.Owner;

public class MapperUtil {

    public static OwnerDTO DtoToEntity(OwnerDTO ownerDTO1) {

        Owner owner = new Owner();

        owner.setId(ownerDTO1.getId());
        owner.setFirstName(ownerDTO1.getFirstName());
        owner.setLastName(ownerDTO1.getLastName());
        owner.setGender(ownerDTO1.getGender());
        owner.setCity(ownerDTO1.getCity());
        owner.setState(ownerDTO1.getState());
        owner.setMobileNumber(ownerDTO1.getMobileNumber());
        owner.setEmailId(ownerDTO1.getEmailId());
        owner.setPetId(ownerDTO1.getPetId());
        owner.setPetName(ownerDTO1.getPetName());
        owner.setPetBirthDate(ownerDTO1.getPetBirthDate());
        owner.setPetType(ownerDTO1.getPetType());
        owner.setPetGender(ownerDTO1.getPetGender());
        owner.setPetGender(ownerDTO1.getPetGender());
        return null;
    }

    public static OwnerDTO EntityToDTO(Owner owner) {
        return null;
    }
}