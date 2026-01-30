package framework.BE;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.json.JSONObject;

import java.io.File;
import java.io.IOException;

import static framework.BE.BERequestHelper.getAsString;
import static framework.Logger.crit;
import static framework.Logger.info;

public class Mapper {
    public static <T> T getJsonAsObject(String jsonToParseFileName, Class<T> deserializedObjectClass) {
        info("Parsing json to " + deserializedObjectClass);
        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readValue(new File(jsonToParseFileName), deserializedObjectClass);
        }
        catch (IOException e) {
            crit(jsonToParseFileName + " is invalid file name");
            return null;
        }
    }

    public static JSONObject getJsonAsObject(String url, String pluginName) {
        return new JSONObject(getAsString(url)).getJSONObject(pluginName);
    }

    public static String getValueByKey(String url, String pluginName, String key){
        return getJsonAsObject(url, pluginName).get(key).toString();
    }
}
