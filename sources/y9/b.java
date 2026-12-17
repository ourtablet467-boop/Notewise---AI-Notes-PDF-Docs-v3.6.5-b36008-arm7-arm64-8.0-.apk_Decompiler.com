package y9;

import android.content.Context;
import b8.n;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f46020b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f46021a;

    static {
        b bVar = new b();
        bVar.f46021a = null;
        f46020b = bVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static n a(Context context) {
        n nVar;
        Context applicationContext = context;
        b bVar = f46020b;
        synchronized (bVar) {
            try {
                if (bVar.f46021a == null) {
                    if (applicationContext.getApplicationContext() != null) {
                        applicationContext = applicationContext.getApplicationContext();
                    }
                    bVar.f46021a = new n(applicationContext);
                }
                nVar = bVar.f46021a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return nVar;
    }
}
