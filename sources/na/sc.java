package na;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class sc {
    public static final o40.i a(Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        return new o40.i(exception);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static final void b(Object obj) {
        if (obj instanceof o40.i) {
            throw ((o40.i) obj).f31493b;
        }
    }
}
