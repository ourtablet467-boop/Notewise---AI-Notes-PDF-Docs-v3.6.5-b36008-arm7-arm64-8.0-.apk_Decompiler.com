package gf;

import android.text.TextUtils;
import com.huawei.hms.push.AttributionReporter;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f20507d = TimeUnit.DAYS.toMillis(7);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f20508e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f20510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f20511c;

    public i(String str, String str2, long j11) {
        this.f20509a = str;
        this.f20510b = str2;
        this.f20511c = j11;
    }

    public static i a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("{")) {
            return new i(str, null, 0L);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new i(jSONObject.getString("token"), jSONObject.getString(AttributionReporter.APP_VERSION), jSONObject.getLong(DiagnosticsEntry.TIMESTAMP_KEY));
        } catch (JSONException e10) {
            new StringBuilder(String.valueOf(e10).length() + 23);
            return null;
        }
    }
}
