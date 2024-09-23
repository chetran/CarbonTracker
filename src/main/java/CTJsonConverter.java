import POJO.CarbonInfo;
import com.fasterxml.jackson.databind.ObjectMapper;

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
}
