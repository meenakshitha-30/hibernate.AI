package com.hibernate.crud;

import com.hibernate.crud.dto.OwnerDTO;
import com.hibernate.crud.entity.Owner;
import com.hibernate.crud.Service.OwnerService;
import com.hibernate.crud.Service.OwnerServiceImpl;
import com.hibernate.crud.util.InputUtil;

import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        App app = new App();
        app.run();
    }

    public void run() {
        com.hibernate.crud.OwnerService ownerService = new com.hibernate.crud.OwnerServiceImpl();

        try (Scanner sc = new Scanner(System.in)) {

            do {
                InputUtil.menus();

                int option = InputUtil.getInput(sc);

                switch (option) {

                    case 1:
                        ownerService.saveOwner(InputUtil.getOwner(sc));
                        System.out.println("Owner Saved Successfully");
                        break;

                    case 2:
                        OwnerDTO ownerDTO = ownerService.findOwner(InputUtil.getOwnerId(sc));
                        System.out.println(ownerDTO);
                        System.out.println("Find Owner Sucessfully");
                        break;

                    case 3:
                        int ownerId = InputUtil.getOwnerId(sc);
                        String petName = InputUtil.getPetName(sc);
                        ownerService.updatePetDetails(ownerId,petName);
                        System.out.println("Updated Pet name successfully");
                        break;

                    case 4:
                        ownerId = InputUtil.getOwnerId(sc);
                        ownerService.deleteOwner(ownerId);
                        System.out.println("Deleted OwnerId successfully");
                        break;

                    case 5:
                        List<OwnerDTO> ownerDTOList = ownerService.findAllOwners();
                        ownerDTOList.forEach(System.out::println);
                        System.out.println("Find All Owners");
                        break;

                    default:
                        System.out.println("Invalid Option");
                }

            } while (InputUtil.wantToContinue(sc));

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
