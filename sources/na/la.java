package na;

import c3.lLkm.QMGcFKCmWznq;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class la {
    public static final long b(long j11, l50.e unit) {
        long j12;
        Intrinsics.checkNotNullParameter(unit, "unit");
        int iOrdinal = unit.ordinal();
        if (iOrdinal == 2) {
            j12 = 1;
        } else if (iOrdinal == 3) {
            j12 = 1000;
        } else if (iOrdinal == 4) {
            j12 = 60000;
        } else if (iOrdinal == 5) {
            j12 = com.huawei.hms.network.embedded.x5.g.f14170g;
        } else {
            if (iOrdinal != 6) {
                throw new IllegalStateException(("Wrong unit for millisMultiplier: " + unit).toString());
            }
            j12 = com.huawei.hms.network.embedded.m0.f12788j;
        }
        if (j11 == 0) {
            return 0L;
        }
        if (j11 == 1) {
            if (j12 <= 4611686018427387903L) {
                return j12;
            }
        } else if (j12 != 1) {
            int iNumberOfLeadingZeros = (128 - Long.numberOfLeadingZeros(j11)) - Long.numberOfLeadingZeros(j12);
            if (iNumberOfLeadingZeros < 63) {
                return j11 * j12;
            }
            if (iNumberOfLeadingZeros <= 63) {
                long j13 = j11 * j12;
                if (j13 <= 4611686018427387903L) {
                    return j13;
                }
            }
        } else if (j11 <= 4611686018427387903L) {
            return j11;
        }
        return 4611686018427387903L;
    }

    public static final long a(long j11, l50.e sourceUnit, l50.e eVar) {
        Intrinsics.checkNotNullParameter(sourceUnit, "sourceUnit");
        Intrinsics.checkNotNullParameter(eVar, QMGcFKCmWznq.aLQPnb);
        return eVar.f27113b.convert(j11, sourceUnit.f27113b);
    }
}
