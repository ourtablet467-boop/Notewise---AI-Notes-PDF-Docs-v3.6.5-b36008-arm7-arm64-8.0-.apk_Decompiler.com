package rd;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p000firebaseauthapi.f0;
import com.google.android.gms.internal.p000firebaseauthapi.v0;
import com.google.android.gms.internal.p000firebaseauthapi.x2;
import com.google.android.gms.tasks.Task;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x2 f38056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m f38057d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Task f38058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f38059b;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    static {
        Object[] objArr = {"firebaseAppName", "firebaseUserUid", "operation", "tenantId", "verifyAssertionRequest", HiAnalyticsConstant.HaKey.BI_KEY_RESULT, "statusMessage", DiagnosticsEntry.TIMESTAMP_KEY};
        v0 v0Var = f0.f5142c;
        for (int i11 = 0; i11 < 8; i11++) {
            if (objArr[i11] == null) {
                throw new NullPointerException(n2.q.g(i11, "at index "));
            }
        }
        f38056c = new x2(objArr, 8);
        m mVar = new m();
        mVar.f38059b = 0L;
        f38057d = mVar;
    }

    public static void a(Context context, Status status) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0).edit();
        editorEdit.putInt(HiAnalyticsConstant.HaKey.BI_KEY_RESULT, status.f4653b);
        editorEdit.putString("statusMessage", status.f4654c);
        editorEdit.putLong(DiagnosticsEntry.TIMESTAMP_KEY, System.currentTimeMillis());
        editorEdit.commit();
    }

    public static void b(SharedPreferences sharedPreferences) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        x2 x2Var = f38056c;
        int i11 = x2Var.f5798e;
        int i12 = 0;
        while (i12 < i11) {
            Object obj = x2Var.get(i12);
            i12++;
            editorEdit.remove((String) obj);
        }
        editorEdit.commit();
    }
}
