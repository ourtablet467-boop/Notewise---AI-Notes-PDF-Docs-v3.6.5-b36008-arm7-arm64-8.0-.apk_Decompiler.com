package gg;

import android.content.SharedPreferences;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Date f20575e = new Date(-1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Date f20576f = new Date(-1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f20577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f20578b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f20579c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f20580d = new Object();

    public l(SharedPreferences sharedPreferences) {
        this.f20577a = sharedPreferences;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final k a() {
        k kVar;
        synchronized (this.f20579c) {
            int i11 = this.f20577a.getInt("num_failed_fetches", 0);
            Date date = new Date(this.f20577a.getLong("backoff_end_time_in_millis", -1L));
            kVar = new k();
            kVar.f20573a = i11;
            kVar.f20574b = date;
        }
        return kVar;
    }

    public final HashMap b() {
        try {
            JSONObject jSONObject = new JSONObject(this.f20577a.getString("customSignals", "{}"));
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.optString(next));
            }
            return map;
        } catch (JSONException unused) {
            return new HashMap();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final k c() {
        k kVar;
        synchronized (this.f20580d) {
            int i11 = this.f20577a.getInt("num_failed_realtime_streams", 0);
            Date date = new Date(this.f20577a.getLong("realtime_backoff_end_time_in_millis", -1L));
            kVar = new k();
            kVar.f20573a = i11;
            kVar.f20574b = date;
        }
        return kVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void d(Date date, int i11) {
        synchronized (this.f20579c) {
            this.f20577a.edit().putInt("num_failed_fetches", i11).putLong("backoff_end_time_in_millis", date.getTime()).apply();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void e(Date date, int i11) {
        synchronized (this.f20580d) {
            this.f20577a.edit().putInt("num_failed_realtime_streams", i11).putLong("realtime_backoff_end_time_in_millis", date.getTime()).apply();
        }
    }
}
