package o2;

import k2.g0;
import oa.vc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f31349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f31350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f31351c;

    public f(long j11, long j12, long j13) {
        this.f31349a = j11;
        this.f31350b = j12;
        this.f31351c = j13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f31349a == fVar.f31349a && this.f31350b == fVar.f31350b && this.f31351c == fVar.f31351c;
    }

    public final int hashCode() {
        return vc.b(this.f31351c) + ((vc.b(this.f31350b) + ((vc.b(this.f31349a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.f31349a + ", modification time=" + this.f31350b + ", timescale=" + this.f31351c;
    }
}
