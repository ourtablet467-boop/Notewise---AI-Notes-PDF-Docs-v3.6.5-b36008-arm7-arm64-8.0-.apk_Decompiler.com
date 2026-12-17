package na;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class fb {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static final int a(p5.a connection) throws Exception {
        Intrinsics.checkNotNullParameter(connection, "connection");
        p5.c cVarP0 = connection.P0("SELECT changes()");
        try {
            cVarP0.H0();
            int i11 = (int) cVarP0.getLong(0);
            i6.w.a(cVarP0, null);
            return i11;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                i6.w.a(cVarP0, th2);
                throw th3;
            }
        }
    }
}
