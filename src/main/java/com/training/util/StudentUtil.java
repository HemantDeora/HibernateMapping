//package com.training.util;
//
//import java.io.BufferedReader;
//import java.io.IOException;
//import java.time.LocalDate;
//import java.time.format.DateTimeParseException;
//
//import com.training.entities.Student;
//
//public class StudentUtil {
//
//    public static Student inputStudent(BufferedReader br) {
//        Student stu = new Student();
//
//        try {
//
//            // ✅ NAME
//            while (true) {
//                System.out.print("Enter Name: ");
//                String name = br.readLine();
//
//                if (name != null && name.trim().length() >= 3) {
//                    stu.setName(name.trim());
//                    break;
//                } else {
//                    System.out.println("❌ Name must be at least 3 characters!");
//                }
//            }
//
//            // ✅ MOBILE NUMBER
//            while (true) {
//                try {
//                    System.out.print("Enter Mobile Number: ");
//                    long mobile = Long.parseLong(br.readLine());
//
//                    if (String.valueOf(mobile).length() == 10) {
//                        stu.setMobileNo(mobile);
//                        break;
//                    } else {
//                        System.out.println("❌ Mobile must be 10 digits!");
//                    }
//
//                } catch (NumberFormatException e) {
//                    System.out.println("❌ Invalid number! Enter digits only.");
//                }
//            }
//
//            // ✅ EMAIL
//            while (true) {
//                System.out.print("Enter Email: ");
//                String email = br.readLine();
//
//                if (email != null && email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
//                    stu.setEmail(email);
//                    break;
//                } else {
//                    System.out.println("❌ Invalid email format!");
//                }
//            }
//
//            // ✅ PASSWORD
//            while (true) {
//                System.out.print("Enter Password (min 6 chars): ");
//                String password = br.readLine();
//
//                if (password != null && password.length() >= 6) {
//                    stu.setPassword(password);
//                    break;
//                } else {
//                    System.out.println("❌ Password must be at least 6 characters!");
//                }
//            }
//
//            // ✅ GENDER
//            while (true) {
//                System.out.print("Enter Gender (M/F): ");
//                char gender = br.readLine().toUpperCase().charAt(0);
//
//                if (gender == 'M' || gender == 'F') {
//                    stu.setGender(gender);
//                    break;
//                } else {
//                    System.out.println("❌ Enter only M or F!");
//                }
//            }
//
//            // ✅ PERCENTAGE
//            while (true) {
//                try {
//                    System.out.print("Enter Percentage: ");
//                    float per = Float.parseFloat(br.readLine());
//
//                    if (per >= 0 && per <= 100) {
//                        stu.setPercentage(per);
//                        break;
//                    } else {
//                        System.out.println("❌ Must be between 0-100!");
//                    }
//
//                } catch (NumberFormatException e) {
//                    System.out.println("❌ Invalid percentage!");
//                }
//            }
//
//            // ✅ FEE
//            while (true) {
//                try {
//                    System.out.print("Enter Fee: ");
//                    double fee = Double.parseDouble(br.readLine());
//
//                    if (fee >= 0) {
//                        stu.setFee(fee);
//                        break;
//                    } else {
//                        System.out.println("❌ Fee cannot be negative!");
//                    }
//
//                } catch (NumberFormatException e) {
//                    System.out.println("❌ Invalid fee!");
//                }
//            }
//
//            // ✅ MEMBER
//            while (true) {
//                System.out.print("Is Member? (yes/no): ");
//                String input = br.readLine().toLowerCase();
//
//                if (input.equals("yes") || input.equals("no")) {
//                    stu.setIsMember(input.equals("yes"));
//                    break;
//                } else {
//                    System.out.println("❌ Enter yes or no!");
//                }
//            }
//
//            // ✅ DOB
//            while (true) {
//                try {
//                    System.out.print("Enter DOB (yyyy-MM-dd): ");
//                    LocalDate dob = LocalDate.parse(br.readLine());
//
//                    stu.setDob(dob);
//                    break;
//
//                } catch (DateTimeParseException e) {
//                    System.out.println("❌ Invalid date format!");
//                }
//            }
//
//        } catch (IOException e) {
//            System.out.println("❌ Input error occurred!");
//            e.printStackTrace();
//        }
//
//        return stu;
//    }
//}