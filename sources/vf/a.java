package vf;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile a f43256c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f43257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f43258b = false;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public a() {
        b bVar;
        synchronized (b.class) {
            try {
                if (b.f43259c == null) {
                    b.f43259c = new b(0);
                }
                bVar = b.f43259c;
            } finally {
            }
        }
        this.f43257a = bVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static a d() {
        if (f43256c == null) {
            synchronized (a.class) {
                try {
                    if (f43256c == null) {
                        f43256c = new a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f43256c;
    }

    public final void a() {
        if (this.f43258b) {
            this.f43257a.getClass();
        }
    }

    public final void b(String str, Object... objArr) {
        if (this.f43258b) {
            String.format(Locale.ENGLISH, str, objArr);
            this.f43257a.getClass();
        }
    }

    public final void c(String str, Object... objArr) {
        if (this.f43258b) {
            String.format(Locale.ENGLISH, str, objArr);
            this.f43257a.getClass();
        }
    }

    public final void e(String str, Object... objArr) {
        if (this.f43258b) {
            String.format(Locale.ENGLISH, str, objArr);
            this.f43257a.getClass();
        }
    }

    public final void f() {
        if (this.f43258b) {
            this.f43257a.getClass();
        }
    }

    public final void g(String str, Object... objArr) {
        if (this.f43258b) {
            String.format(Locale.ENGLISH, str, objArr);
            this.f43257a.getClass();
        }
    }
}
