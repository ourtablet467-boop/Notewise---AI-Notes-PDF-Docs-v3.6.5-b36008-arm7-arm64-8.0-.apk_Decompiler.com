package rm;

import n2.q;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f38314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f38315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f38316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f38317d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f38318e;

    public h(long j11, long j12, long j13, int i11, int i12) {
        this.f38314a = i11;
        this.f38315b = i12;
        this.f38316c = j11;
        this.f38317d = j12;
        this.f38318e = j13;
    }

    public final long a() {
        return this.f38317d;
    }

    public final int b() {
        return this.f38314a;
    }

    public final int c() {
        return this.f38315b;
    }

    public final long d() {
        return this.f38316c;
    }

    public final boolean e() {
        return this.f38316c + this.f38318e == this.f38317d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f38314a == hVar.f38314a && this.f38315b == hVar.f38315b && this.f38316c == hVar.f38316c && this.f38317d == hVar.f38317d && this.f38318e == hVar.f38318e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f38318e) + df.f.c(df.f.c(q.b(this.f38315b, Integer.hashCode(this.f38314a) * 31, 31), 31, this.f38316c), 31, this.f38317d);
    }

    public final String toString() {
        long j11 = this.f38318e;
        StringBuilder sbN = q.n(this.f38314a, this.f38315b, "FileSlice(id=", ", position=", ", startBytes=");
        sbN.append(this.f38316c);
        sbN.append(", endBytes=");
        sbN.append(this.f38317d);
        sbN.append(", downloaded=");
        return a2.b.j(sbN, j11, ")");
    }
}
