package ApiManager;

import POJO.CarbonInfo;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.json.JSONObject;

public class CTJsonConverter {
        public static CarbonInfo[] getList(String stringList) {
            String list = stringList;
            try {
                ObjectMapper objectMapper = new ObjectMapper();
                return objectMapper.readValue(list, CarbonInfo[].class);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return null;
        }

        public static JSONObject getJson(String stringjson) {
            return new JSONObject(stringjson);
        }
}
