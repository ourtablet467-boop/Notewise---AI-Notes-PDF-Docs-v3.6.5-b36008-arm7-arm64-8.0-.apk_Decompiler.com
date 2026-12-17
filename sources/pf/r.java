package pf;

import android.text.TextUtils;
import com.huawei.hms.push.AttributionReporter;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f35402d = TimeUnit.DAYS.toMillis(7);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f35403e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f35406c;

    public r(String str, String str2, long j11) {
        this.f35404a = str;
        this.f35405b = str2;
        this.f35406c = j11;
    }

    public static r a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("{")) {
            return new r(str, null, 0L);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new r(jSONObject.getString("token"), jSONObject.getString(AttributionReporter.APP_VERSION), jSONObject.getLong(DiagnosticsEntry.TIMESTAMP_KEY));
        } catch (JSONException e10) {
            e10.toString();
            return null;
        }
    }
}
