package gg;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Date f20526h = new Date(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f20527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JSONObject f20528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Date f20529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final JSONArray f20530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final JSONObject f20531e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f20532f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final JSONArray f20533g;

    public e(JSONObject jSONObject, Date date, JSONArray jSONArray, JSONObject jSONObject2, long j11, JSONArray jSONArray2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("configs_key", jSONObject);
        jSONObject3.put("fetch_time_key", date.getTime());
        jSONObject3.put("abt_experiments_key", jSONArray);
        jSONObject3.put("personalization_metadata_key", jSONObject2);
        jSONObject3.put("template_version_number_key", j11);
        jSONObject3.put("rollout_metadata_key", jSONArray2);
        this.f20528b = jSONObject;
        this.f20529c = date;
        this.f20530d = jSONArray;
        this.f20531e = jSONObject2;
        this.f20532f = j11;
        this.f20533g = jSONArray2;
        this.f20527a = jSONObject3;
    }

    public static e a(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("personalization_metadata_key");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rollout_metadata_key");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        return new e(jSONObject.getJSONObject("configs_key"), new Date(jSONObject.getLong("fetch_time_key")), jSONObject.getJSONArray("abt_experiments_key"), jSONObject2, jSONObject.optLong("template_version_number_key"), jSONArrayOptJSONArray);
    }

    public static c6.d d() {
        c6.d dVar = new c6.d();
        dVar.f4094c = new JSONObject();
        dVar.f4095d = f20526h;
        dVar.f4096e = new JSONArray();
        dVar.f4097f = new JSONObject();
        dVar.f4093b = 0L;
        dVar.f4098g = new JSONArray();
        return dVar;
    }

    public final HashMap b() throws JSONException {
        HashMap map = new HashMap();
        int i11 = 0;
        while (true) {
            JSONArray jSONArray = this.f20530d;
            if (i11 >= jSONArray.length()) {
                return map;
            }
            JSONObject jSONObject = jSONArray.getJSONObject(i11);
            if (jSONObject.has("affectedParameterKeys")) {
                if (!jSONObject.getString("experimentId").startsWith("rollout")) {
                    JSONArray jSONArray2 = jSONObject.getJSONArray("affectedParameterKeys");
                    for (int i12 = 0; i12 < jSONArray2.length(); i12++) {
                        map.put(jSONArray2.getString(i12), jSONObject);
                    }
                }
            }
            i11++;
        }
    }

    public final HashMap c() throws JSONException {
        HashMap map = new HashMap();
        int i11 = 0;
        while (true) {
            JSONArray jSONArray = this.f20533g;
            if (i11 >= jSONArray.length()) {
                return map;
            }
            JSONObject jSONObject = jSONArray.getJSONObject(i11);
            String string = jSONObject.getString("rolloutId");
            String string2 = jSONObject.getString("variantId");
            JSONArray jSONArray2 = jSONObject.getJSONArray("affectedParameterKeys");
            for (int i12 = 0; i12 < jSONArray2.length(); i12++) {
                String string3 = jSONArray2.getString(i12);
                if (!map.containsKey(string3)) {
                    map.put(string3, new HashMap());
                }
                Map map2 = (Map) map.get(string3);
                if (map2 != null) {
                    map2.put(string, string2);
                }
            }
            i11++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            return this.f20527a.toString().equals(((e) obj).f20527a.toString());
        }
        return false;
    }

    public final int hashCode() {
        return this.f20527a.hashCode();
    }

    public final String toString() {
        return this.f20527a.toString();
    }
}
