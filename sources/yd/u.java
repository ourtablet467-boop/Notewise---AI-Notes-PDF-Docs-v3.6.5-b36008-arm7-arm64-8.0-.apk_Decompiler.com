package yd;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.google.android.gms.tasks.Tasks;
import e.f0;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f46291g = Pattern.compile("[^\\p{Alnum}]");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f46292h = Pattern.quote(AgentHeaderCreator.AGENT_DIVIDER);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g60.u f46293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f46294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f46295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kf.e f46296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final pm.a f46297e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f46298f;

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public u(Context context, String str, kf.e eVar, pm.a aVar) {
        if (context == null) {
            throw new IllegalArgumentException("appContext must not be null");
        }
        if (str == null) {
            throw new IllegalArgumentException("appIdentifier must not be null");
        }
        this.f46294b = context;
        this.f46295c = str;
        this.f46296d = eVar;
        this.f46297e = aVar;
        this.f46293a = new g60.u();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final synchronized String a(SharedPreferences sharedPreferences, String str) {
        String lowerCase;
        try {
            lowerCase = f46291g.matcher(UUID.randomUUID().toString()).replaceAll("").toLowerCase(Locale.US);
            Log.isLoggable("FirebaseCrashlytics", 2);
            sharedPreferences.edit().putString("crashlytics.installation.id", lowerCase).putString("firebase.installation.id", str).apply();
        } catch (Throwable th2) {
            throw th2;
        }
        return lowerCase;
    }

    public final t b(boolean z5) {
        String str;
        if (!((Boolean) new f0(5).invoke()).booleanValue()) {
            Thread.currentThread().getName();
            Log.isLoggable("FirebaseCrashlytics", 3);
        }
        kf.e eVar = this.f46296d;
        String str2 = null;
        if (z5) {
            try {
                str = ((kf.a) Tasks.await(((kf.d) eVar).d(), 10000L, TimeUnit.MILLISECONDS)).f26244a;
            } catch (Exception unused) {
                str = null;
            }
        } else {
            str = null;
        }
        try {
            str2 = (String) Tasks.await(((kf.d) eVar).c(), 10000L, TimeUnit.MILLISECONDS);
        } catch (Exception unused2) {
        }
        return new t(str2, str);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final synchronized c c() {
        String str;
        try {
            c cVar = this.f46298f;
            if (cVar != null && (cVar.f46207b != null || !this.f46297e.c())) {
                return this.f46298f;
            }
            Log.isLoggable("FirebaseCrashlytics", 2);
            SharedPreferences sharedPreferences = this.f46294b.getSharedPreferences("com.google.firebase.crashlytics", 0);
            String string = sharedPreferences.getString("firebase.installation.id", null);
            Log.isLoggable("FirebaseCrashlytics", 2);
            if (this.f46297e.c()) {
                t tVarB = b(false);
                Log.isLoggable("FirebaseCrashlytics", 2);
                if (tVarB.f46289a == null) {
                    if (string == null) {
                        str = "SYN_" + UUID.randomUUID().toString();
                    } else {
                        str = string;
                    }
                    tVarB = new t(str, null);
                }
                if (Objects.equals(tVarB.f46289a, string)) {
                    this.f46298f = new c(sharedPreferences.getString("crashlytics.installation.id", null), tVarB.f46289a, tVarB.f46290b);
                } else {
                    this.f46298f = new c(a(sharedPreferences, tVarB.f46289a), tVarB.f46289a, tVarB.f46290b);
                }
            } else if (string == null || !string.startsWith("SYN_")) {
                this.f46298f = new c(a(sharedPreferences, "SYN_" + UUID.randomUUID().toString()), null, null);
            } else {
                this.f46298f = new c(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
            }
            Objects.toString(this.f46298f);
            Log.isLoggable("FirebaseCrashlytics", 2);
            return this.f46298f;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final String d() {
        String str;
        g60.u uVar = this.f46293a;
        Context context = this.f46294b;
        synchronized (uVar) {
            try {
                if (uVar.f20348b == null) {
                    String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                    if (installerPackageName == null) {
                        installerPackageName = "";
                    }
                    uVar.f20348b = installerPackageName;
                }
                str = "".equals(uVar.f20348b) ? null : uVar.f20348b;
            } finally {
            }
        }
        return str;
    }
}
