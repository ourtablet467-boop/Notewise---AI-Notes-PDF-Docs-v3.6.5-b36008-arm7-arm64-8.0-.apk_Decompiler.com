package tf;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final vf.a f40381c = vf.a.d();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static w f40382d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile SharedPreferences f40383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExecutorService f40384b;

    public w(ExecutorService executorService) {
        this.f40384b = executorService;
    }

    public static Context a() {
        try {
            dd.h.d();
            dd.h hVarD = dd.h.d();
            hVarD.a();
            return hVarD.f16864a;
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized w b() {
        try {
            if (f40382d == null) {
                f40382d = new w(Executors.newSingleThreadExecutor());
            }
        } finally {
        }
        return f40382d;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final synchronized void c(Context context) {
        try {
            if (this.f40383a == null && context != null) {
                this.f40384b.execute(new t2.q(8, this, context));
            }
        } finally {
        }
    }

    public final void d(String str, double d11) {
        if (this.f40383a == null) {
            c(a());
            if (this.f40383a == null) {
                return;
            }
        }
        this.f40383a.edit().putLong(str, Double.doubleToRawLongBits(d11)).apply();
    }

    public final void e(String str, long j11) {
        if (this.f40383a == null) {
            c(a());
            if (this.f40383a == null) {
                return;
            }
        }
        this.f40383a.edit().putLong(str, j11).apply();
    }

    public final void f(String str, String str2) {
        if (this.f40383a == null) {
            c(a());
            if (this.f40383a == null) {
                return;
            }
        }
        if (str2 == null) {
            this.f40383a.edit().remove(str).apply();
        } else {
            this.f40383a.edit().putString(str, str2).apply();
        }
    }

    public final void g(String str, boolean z5) {
        if (this.f40383a == null) {
            c(a());
            if (this.f40383a == null) {
                return;
            }
        }
        this.f40383a.edit().putBoolean(str, z5).apply();
    }
}
