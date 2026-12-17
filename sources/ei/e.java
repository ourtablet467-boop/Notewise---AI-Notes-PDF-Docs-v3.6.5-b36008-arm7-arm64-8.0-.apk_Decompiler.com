package ei;

import android.content.Context;
import java.io.InputStream;
import la.v8;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile f f18137a;

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static f a(Context context) {
        InputStream inputStreamOpen;
        System.currentTimeMillis();
        if (context == null) {
            throw new NullPointerException("context is null");
        }
        v8.a(context);
        if (f18137a == null) {
            synchronized (e.class) {
                if (f18137a == null) {
                    try {
                        inputStreamOpen = gi.a.j(context);
                    } catch (RuntimeException unused) {
                        inputStreamOpen = null;
                    }
                    if (inputStreamOpen == null) {
                        inputStreamOpen = context.getAssets().open("hmsrootcas.bks");
                    }
                    f18137a = new f(inputStreamOpen);
                }
            }
        }
        System.currentTimeMillis();
        return f18137a;
    }
}
