package com.hibernate.crud.util;

import com.hibernate.crud.dto.OwnerDTO;
import com.hibernate.crud.enums.Gender;
import com.hibernate.crud.enums.PetType;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Scanner;

public class InputUtil {

    public static void menus() {
        System.out.println("Welcome to Pet Shop");
        System.out.println("1. Save Owner");
        System.out.println("2. Find Owner");
        System.out.println("3. Update Pet Details");
        System.out.println("4. Delete Owner");
        System.out.println("5. Find All Owners");
    }

    public static int getInput(Scanner sc) {
        int option = sc.nextInt();
        if (option == 1 || option == 2 || option == 3 || option == 4 || option == 5) {
            return option;
        } else {
            return getInput(sc);
        }
    }

    public static boolean wantToContinue(Scanner sc) {
        System.out.println("Press Y to continue, N to exit:");
        char option = sc.next().toUpperCase().charAt(0);
        return option == 'Y';
    }

    public static OwnerDTO getOwner(Scanner sc) {

        OwnerDTO ownerDTO = new OwnerDTO();

        System.out.println("Enter Owner ID:");
        int ownerId = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter First Name:");
        String firstName = sc.nextLine();

        System.out.println("Enter Last Name:");
        String lastName = sc.nextLine();

        System.out.println("Enter Gender " + Arrays.asList(Gender.values()));
        String genderInput = sc.nextLine().toUpperCase();

        System.out.println("Enter City:");
        String city = sc.nextLine();

        System.out.println("Enter State:");
        String state = sc.nextLine();

        System.out.println("Enter Mobile Number:");
        String mobileNumber = sc.nextLine();

        System.out.println("Enter Email ID:");
        String emailId = sc.nextLine();

        System.out.println("Enter Pet ID:");
        int petId = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Pet Name:");
        String petName = sc.nextLine();

        System.out.println("Enter Pet Date of Birth:");
        String petDateOfBirth = sc.nextLine();

        System.out.println("Enter Pet Type: " + Arrays.asList(PetType.values()));
        String petTypeInput = sc.nextLine().toUpperCase();

        System.out.println("Enter Gender " + Arrays.asList(Gender.values()));
        String PetGenderInput = sc.nextLine().toUpperCase();

        try {
            ownerDTO.setId(ownerId);
            ownerDTO.setFirstName(firstName);
            ownerDTO.setLastName(lastName);
            ownerDTO.setGender(Gender.valueOf(genderInput));
            ownerDTO.setCity(city);
            ownerDTO.setState(state);
            ownerDTO.setMobileNumber(mobileNumber);
            ownerDTO.setEmailId(emailId);
            ownerDTO.setPetId(petId);
            ownerDTO.setPetName(petName);
            ownerDTO.setPetBirthDate(convertDate(petDateOfBirth));
            ownerDTO.setPetType(PetType.valueOf(petTypeInput));
            ownerDTO.setGender(Gender.valueOf(genderInput));

            return ownerDTO;
        } catch(Exception e) {
            System.out.println("Enter valid Details "+ e.getMessage());
            return getOwner(sc);
        }
    }
    public static LocalDate convertDate(String petDateOfBirth) {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return LocalDate.parse(petDateOfBirth, format);
    }

    public static int getOwnerId(Scanner sc) {
        System.out.println("Get OwnerId");
        int ownerId = sc.nextInt();
        if(ownerId<1){
            return getOwnerId(sc);
        }else{
            return ownerId;
        }
    }
    public static String getPetName(Scanner sc) {
        sc.nextLine();
        System.out.println("Enter pet name");
        return sc.nextLine();
    }
}