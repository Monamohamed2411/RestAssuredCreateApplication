package utils;

import com.github.javafaker.Faker;
import org.json.simple.JSONObject;
import java.util.*;

public class JsonFactory {

    public static JSONObject getJsonObject(int childCount,String secondName, String lastName) {
        Map<String, Object> attributes = new HashMap<>();

        Faker faker = new Faker(new Random(System.currentTimeMillis()+ childCount) );
        int FirstDigit=faker.number().numberBetween(1,4);
        String randomBetweenId = faker.number().digits(9);
        String randomNationalId = FirstDigit + randomBetweenId ;
        Faker fakerAr = new Faker(new Locale("ar"));
        Faker fakerEn = new Faker(new Locale("En"));

        attributes.put("first_name", fakerAr.name().firstName());
        attributes.put("first_name_en", fakerEn.name().firstName());
        attributes.put("second_name", secondName);
        attributes.put("second_name_en", "ahemd");
        attributes.put("third_name", lastName);
        attributes.put("third_name_en", "mohamed");
        attributes.put("family_name", lastName);
        attributes.put("family_name_en", "mostafa");
        attributes.put("mother_name", "مني");
        attributes.put("student_gender", 0);
        attributes.put("image_uuid", null);
        attributes.put("relative_type", "father");
        attributes.put("instrument_incubation_uuid", null);
        attributes.put("relative_other_text", "");
        attributes.put("national_id", randomNationalId);
        attributes.put("birth_date_hj", "2025-07-05");
        attributes.put("notes", "");
        attributes.put("from_school_en", "school");
        attributes.put("from_school_ar", "مدر");
        attributes.put("nationality", "3");
        attributes.put("terms", true);
        attributes.put("contract", true);
        attributes.put("other_parent", false);
        attributes.put("parents", new ArrayList<>());
        Map<String, Object> data = new HashMap<>();
        data.put("id", "null");
        data.put("type", "application");
        data.put("attributes", attributes);
        Map<String, Object> request = new HashMap<>();
        request.put("data", data);



        return new JSONObject(request);
    }
}
