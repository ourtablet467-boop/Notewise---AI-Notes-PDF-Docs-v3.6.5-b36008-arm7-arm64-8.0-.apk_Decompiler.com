package na;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class lb {
    public static Map a(String str) {
        p9.e0.d(str);
        String[] strArrSplit = str.split("\\.", -1);
        if (strArrSplit.length < 2) {
            "Invalid token (too few subsections):\n".concat(str);
            return Collections.EMPTY_MAP;
        }
        try {
            String str2 = new String(Base64.decode(strArrSplit[1], 11), "UTF-8");
            Map mapC = null;
            if (!TextUtils.isEmpty(str2)) {
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    if (jSONObject != JSONObject.NULL) {
                        mapC = c(jSONObject);
                    }
                } catch (Exception e10) {
                    e10.toString();
                    Log.isLoggable("FirebaseAppCheck", 3);
                    mapC = Collections.EMPTY_MAP;
                }
            }
            if (mapC == null) {
                mapC = Collections.EMPTY_MAP;
            }
            return mapC;
        } catch (UnsupportedEncodingException e11) {
            e11.toString();
            return Collections.EMPTY_MAP;
        }
    }

    public static ArrayList b(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            Object objC = jSONArray.get(i11);
            if (objC instanceof JSONArray) {
                objC = b((JSONArray) objC);
            } else if (objC instanceof JSONObject) {
                objC = c((JSONObject) objC);
            }
            arrayList.add(objC);
        }
        return arrayList;
    }

    public static w.e c(JSONObject jSONObject) throws JSONException {
        w.e eVar = new w.e(0);
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objC = jSONObject.get(next);
            if (objC instanceof JSONArray) {
                objC = b((JSONArray) objC);
            } else if (objC instanceof JSONObject) {
                objC = c((JSONObject) objC);
            } else if (objC.equals(JSONObject.NULL)) {
                objC = null;
            }
            eVar.put(next, objC);
        }
        return eVar;
    }
}
