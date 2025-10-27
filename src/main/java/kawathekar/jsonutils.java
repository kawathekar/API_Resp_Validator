package kawathekar;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class jsonutils {

    public static Object getValueByKey(JSONObject jsonObject, String keyToFind) {
        Iterator<String> keys = jsonObject.keys();
        while (keys.hasNext()) {
            String key = keys.next();
            Object value = jsonObject.get(key);
            if (key.equalsIgnoreCase(keyToFind)) return value;
            if (value instanceof JSONObject) {
                Object result = getValueByKey((JSONObject) value, keyToFind);
                if (result != null) return result;
            } else if (value instanceof JSONArray) {
                JSONArray array = (JSONArray) value;
                for (int i = 0; i < array.length(); i++) {
                    Object arrayElement = array.get(i);
                    if (arrayElement instanceof JSONObject) {
                        Object result = getValueByKey((JSONObject) arrayElement, keyToFind);
                        if (result != null) return result;
                    }
                }
            }
        }
        return null;
    }

    public static List<Object> getAllValuesByKey(JSONObject jsonObject, String keyToFind) {
        List<Object> values = new ArrayList<>();
        Iterator<String> keys = jsonObject.keys();
        while (keys.hasNext()) {
            String key = keys.next();
            Object value = jsonObject.get(key);
            if (key.equalsIgnoreCase(keyToFind)) values.add(value);
            if (value instanceof JSONObject) {
                values.addAll(getAllValuesByKey((JSONObject) value, keyToFind));
            }
            if (value instanceof JSONArray) {
                JSONArray array = (JSONArray) value;
                for (int i = 0; i < array.length(); i++) {
                    Object arrItem = array.get(i);
                    if (arrItem instanceof JSONObject) {
                        values.addAll(getAllValuesByKey((JSONObject) arrItem, keyToFind));
                    }
                }
            }
        }
        return values;
    }
}