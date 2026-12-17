package v2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f42100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f42101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f42102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f42103d;

    public j(long j11, long j12, String str) {
        this.f42102c = str == null ? "" : str;
        this.f42100a = j11;
        this.f42101b = j12;
    }

    public final j a(j jVar, String str) {
        j jVar2;
        long j11;
        String strR = n2.a.r(str, this.f42102c);
        if (jVar != null) {
            long j12 = jVar.f42101b;
            if (strR.equals(n2.a.r(str, jVar.f42102c))) {
                long j13 = this.f42101b;
                if (j13 != -1) {
                    j11 = j12;
                    long j14 = this.f42100a;
                    jVar2 = null;
                    if (j14 + j13 == jVar.f42100a) {
                        return new j(j14, j11 != -1 ? j13 + j11 : -1L, strR);
                    }
                } else {
                    jVar2 = null;
                    j11 = j12;
                }
                if (j11 == -1) {
                    return jVar2;
                }
                long j15 = jVar.f42100a;
                if (j15 + j11 == this.f42100a) {
                    return new j(j15, j13 != -1 ? j11 + j13 : -1L, strR);
                }
                return jVar2;
            }
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j.class == obj.getClass()) {
            j jVar = (j) obj;
            if (this.f42100a == jVar.f42100a && this.f42101b == jVar.f42101b && this.f42102c.equals(jVar.f42102c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f42103d == 0) {
            this.f42103d = this.f42102c.hashCode() + ((((527 + ((int) this.f42100a)) * 31) + ((int) this.f42101b)) * 31);
        }
        return this.f42103d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RangedUri(referenceUri=");
        sb2.append(this.f42102c);
        sb2.append(", start=");
        sb2.append(this.f42100a);
        sb2.append(", length=");
        return a2.b.j(sb2, this.f42101b, ")");
    }
}
