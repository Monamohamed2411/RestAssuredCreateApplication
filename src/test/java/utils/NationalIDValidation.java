package utils;

public class NationalIDValidation {


    public static String isValidNationalId(String nationalId){
        if (nationalId == null) return "National ID is null";
        if (!nationalId.matches("\\d{10}")) return "National ID must be 10 digits";
        return "Valid";
    }
}
