package s3;

import k2.g0;
import oa.vc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f38913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f38914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f38915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f38916d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f38917e;

    public b(long j11, long j12, long j13, long j14, long j15) {
        this.f38913a = j11;
        this.f38914b = j12;
        this.f38915c = j13;
        this.f38916d = j14;
        this.f38917e = j15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f38913a == bVar.f38913a && this.f38914b == bVar.f38914b && this.f38915c == bVar.f38915c && this.f38916d == bVar.f38916d && this.f38917e == bVar.f38917e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return vc.b(this.f38917e) + ((vc.b(this.f38916d) + ((vc.b(this.f38915c) + ((vc.b(this.f38914b) + ((vc.b(this.f38913a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.f38913a + ", photoSize=" + this.f38914b + ", photoPresentationTimestampUs=" + this.f38915c + ", videoStartPosition=" + this.f38916d + ", videoSize=" + this.f38917e;
    }
}
