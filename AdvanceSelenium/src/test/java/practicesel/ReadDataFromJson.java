package practicesel;

import java.io.FileReader;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class ReadDataFromJson {

    public static void main(String[] args) throws Exception {

        JSONParser parser = new JSONParser();
        Object obj = parser.parse(new FileReader("C:\\Users\\DELL\\OneDrive\\Desktop\\data\\appcommondata.json"));
        //step 2
        JSONObject map = (JSONObject)obj;
        //step 3
        System.out.println(map.get("Browser"));
        System.out.println(map.get("Url"));
        System.out.println(map.get("Username"));
        System.out.println(map.get("Password"));
        System.out.println(map.get("timeout"));

    }
}
