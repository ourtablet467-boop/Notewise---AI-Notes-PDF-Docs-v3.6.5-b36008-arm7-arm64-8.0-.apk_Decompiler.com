package la;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class r9 {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static float a(float f10, float f11, float f12) {
        if (f11 <= f12) {
            if (f10 < f11) {
                return f11;
            }
            return f10 > f12 ? f12 : f10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f12 + " is less than minimum " + f11 + '.');
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static int b(int i11, int i12) {
        if (i12 < 0) {
            throw new IllegalArgumentException(a2.b.f(i12, "Cannot coerce value to an empty range: maximum ", " is less than minimum 0."));
        }
        if (i11 < 0) {
            return 0;
        }
        return i11 > i12 ? i12 : i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static long c(long j11, long j12, long j13) {
        if (j12 <= j13) {
            if (j11 < j12) {
                return j12;
            }
            return j11 > j13 ? j13 : j11;
        }
        StringBuilder sbG = xt.c.g(j13, "Cannot coerce value to an empty range: maximum ", " is less than minimum ");
        sbG.append(j12);
        sbG.append('.');
        throw new IllegalArgumentException(sbG.toString());
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static long d(long j11, h50.h range) {
        long j12 = range.f22047c;
        long j13 = range.f22046b;
        Intrinsics.checkNotNullParameter(range, "range");
        if (range.isEmpty()) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
        }
        if (j11 < Long.valueOf(j13).longValue()) {
            return Long.valueOf(j13).longValue();
        }
        if (j11 > Long.valueOf(j12).longValue()) {
            j11 = Long.valueOf(j12).longValue();
        }
        return j11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static h50.d e(h50.f fVar, int i11) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        boolean z5 = i11 > 0;
        Integer step = Integer.valueOf(i11);
        Intrinsics.checkNotNullParameter(step, "step");
        if (!z5) {
            throw new IllegalArgumentException("Step must be positive, was: " + step + '.');
        }
        int i12 = fVar.f22034b;
        int i13 = fVar.f22035c;
        if (fVar.f22036d <= 0) {
            i11 = -i11;
        }
        return new h50.d(i12, i13, i11);
    }

    public static h50.f f(int i11, int i12) {
        if (i12 > Integer.MIN_VALUE) {
            return new h50.f(i11, i12 - 1, 1);
        }
        h50.f fVar = h50.f.f22041e;
        return h50.f.f22041e;
    }
}
