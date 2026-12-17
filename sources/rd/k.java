package rd;

import android.text.TextUtils;
import android.util.Base64;
import b3.i1;
import com.google.android.gms.internal.p000firebaseauthapi.i5;
import com.google.android.gms.internal.p000firebaseauthapi.y1;
import com.google.android.gms.internal.p000firebaseauthapi.zzzx;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l00.a f38053a = new l00.a("JSONParser", new String[0]);

    public static ArrayList a(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            Object objC = jSONArray.get(i11);
            if (objC instanceof JSONArray) {
                objC = a((JSONArray) objC);
            } else if (objC instanceof JSONObject) {
                objC = c((JSONObject) objC);
            }
            arrayList.add(objC);
        }
        return arrayList;
    }

    public static Map b(String str) {
        e0.d(str);
        i5 i5Var = new i5('.');
        y1 y1Var = new y1(16, false);
        y1Var.f5836c = i5Var;
        List listO = new i1(y1Var).o(str);
        if (listO.size() < 2) {
            f38053a.b("Invalid idToken ".concat(str), new Object[0]);
            return new HashMap();
        }
        String str2 = (String) listO.get(1);
        Map mapD = d(new String(str2 == null ? null : Base64.decode(str2, 11), StandardCharsets.UTF_8));
        if (mapD == null) {
            mapD = new HashMap();
        }
        return mapD;
    }

    public static w.e c(JSONObject jSONObject) throws JSONException {
        w.e eVar = new w.e(0);
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objC = jSONObject.get(next);
            if (objC instanceof JSONArray) {
                objC = a((JSONArray) objC);
            } else if (objC instanceof JSONObject) {
                objC = c((JSONObject) objC);
            }
            eVar.put(next, objC);
        }
        return eVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static w.e d(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject != JSONObject.NULL) {
                    return c(jSONObject);
                }
            } catch (Exception e10) {
                throw new zzzx(e10);
            }
        }
        return null;
    }
}
