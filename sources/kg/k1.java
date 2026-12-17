package kg;

import com.huawei.hms.network.embedded.c4;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k1 {
    public static final j1 Companion = new j1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f26398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f26399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f26400c;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public /* synthetic */ k1(long j11, long j12, int i11, long j13) {
        if (1 != (i11 & 1)) {
            e60.q0.g(i11, 1, i1.f26385a.getDescriptor());
            throw null;
        }
        this.f26398a = j11;
        this.f26399b = (i11 & 2) == 0 ? ((long) 1000) * j11 : j12;
        if ((i11 & 4) == 0) {
            this.f26400c = j11 / ((long) 1000);
        } else {
            this.f26400c = j13;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof k1) && this.f26398a == ((k1) obj).f26398a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f26398a);
    }

    public final String toString() {
        return "Time(ms=" + this.f26398a + c4.f11940l;
    }

    public k1(long j11) {
        this.f26398a = j11;
        long j12 = 1000;
        this.f26399b = j11 * j12;
        this.f26400c = j11 / j12;
    }
}
