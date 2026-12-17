package q;

import android.os.Looper;
import d5.e;
import na.hf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends hf {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile a f36024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f36025c = new e(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f36026a = new c();

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static a a() {
        if (f36024b != null) {
            return f36024b;
        }
        synchronized (a.class) {
            try {
                if (f36024b == null) {
                    f36024b = new a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f36024b;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void b(Runnable runnable) {
        c cVar = this.f36026a;
        if (cVar.f36031c == null) {
            synchronized (cVar.f36029a) {
                try {
                    if (cVar.f36031c == null) {
                        cVar.f36031c = c.a(Looper.getMainLooper());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        cVar.f36031c.post(runnable);
    }
}
