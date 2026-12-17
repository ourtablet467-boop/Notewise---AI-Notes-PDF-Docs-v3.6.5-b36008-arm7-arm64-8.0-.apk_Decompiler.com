package v2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f42123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f42124b;

    public q(long j11, long j12) {
        this.f42123a = j11;
        this.f42124b = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && q.class == obj.getClass()) {
            q qVar = (q) obj;
            if (this.f42123a == qVar.f42123a && this.f42124b == qVar.f42124b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f42123a) * 31) + ((int) this.f42124b);
    }
}
