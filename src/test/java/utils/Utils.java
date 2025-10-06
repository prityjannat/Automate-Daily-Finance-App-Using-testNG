package utils;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Utils {

    public static int randomNumber(int max,int min){
     double randomNumber =  Math.random()*(max-min)+min;
     return (int) randomNumber;
    }

    public static void saveData(JSONObject jsonObject, String jsonFilePath) throws IOException, ParseException {
    //    String url = "./src/test/resources/users.json";
        JSONParser jsonParser = new JSONParser();
        JSONArray jsonArray = (JSONArray) jsonParser.parse(new FileReader(jsonFilePath));

//        JSONObject jsonObject = new JSONObject();
//        jsonObject.put("fname", fname);
//        jsonObject.put("lname", lname);
//        jsonObject.put("email", email);
//        jsonObject.put("password", pass);
//        jsonObject.put("phone", phone);
//        jsonObject.put("address", addess);

        jsonArray.add(jsonObject);

        FileWriter fw = new FileWriter(jsonFilePath);
        fw.write(String.valueOf(jsonArray));
        fw.flush();
        fw.close();
    }
}
