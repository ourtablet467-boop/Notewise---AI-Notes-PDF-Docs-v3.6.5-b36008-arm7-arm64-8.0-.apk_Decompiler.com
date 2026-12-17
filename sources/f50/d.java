package f50;

import com.huawei.hms.mlsdk.common.internal.client.event.Vv.fTxWeNWwRqg;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f18994b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f18995c;

    static {
        Integer num = z40.a.f47408a;
        f18995c = (num == null || num.intValue() >= 34) ? new g50.a() : new b();
    }

    public abstract int a(int i11);

    public abstract int b();

    public abstract long c();

    public long d(long j11, long j12) {
        long jC;
        long j13;
        long jA;
        int iB;
        if (j12 <= j11) {
            Long from = Long.valueOf(j11);
            Long until = Long.valueOf(j12);
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(until, "until");
            throw new IllegalArgumentException(("Random range is empty: [" + from + fTxWeNWwRqg.DXbvbpQE + until + ").").toString());
        }
        long j14 = j12 - j11;
        if (j14 > 0) {
            if (((-j14) & j14) == j14) {
                int i11 = (int) j14;
                int i12 = (int) (j14 >>> 32);
                if (i11 != 0) {
                    iB = a(31 - Integer.numberOfLeadingZeros(i11));
                } else if (i12 == 1) {
                    iB = b();
                } else {
                    jA = (((long) a(31 - Integer.numberOfLeadingZeros(i12))) << 32) + (((long) b()) & 4294967295L);
                }
                jA = ((long) iB) & 4294967295L;
            } else {
                do {
                    jC = c() >>> 1;
                    j13 = jC % j14;
                } while ((j14 - 1) + (jC - j13) < 0);
                jA = j13;
            }
            return j11 + jA;
        }
        while (true) {
            long jC2 = c();
            if (j11 <= jC2 && jC2 < j12) {
                return jC2;
            }
        }
    }
}
