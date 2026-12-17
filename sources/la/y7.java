package la;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class y7 {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static final long a(h50.h range) {
        Intrinsics.checkNotNullParameter(f50.d.f18994b, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        boolean zIsEmpty = range.isEmpty();
        long j11 = range.f22046b;
        if (zIsEmpty) {
            throw new IllegalArgumentException("Cannot get random in empty range: " + range);
        }
        long j12 = range.f22047c;
        if (j12 < LongCompanionObject.MAX_VALUE) {
            return f50.d.f18995c.d(j11, j12 + 1);
        }
        if (j11 <= Long.MIN_VALUE) {
            return f50.d.f18995c.c();
        }
        return f50.d.f18995c.d(j11 - 1, j12) + 1;
    }
}
