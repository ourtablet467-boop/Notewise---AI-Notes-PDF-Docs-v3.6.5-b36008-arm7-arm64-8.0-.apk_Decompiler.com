package v5;

import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static void a(int i11, String str) {
        Trace.beginAsyncSection(str, i11);
    }

    public static void b(int i11, String str) {
        Trace.endAsyncSection(str, i11);
    }

    public static boolean c() {
        return Trace.isEnabled();
    }
}
