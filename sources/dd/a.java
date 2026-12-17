package dd;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f16846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f16847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f16848c;

    public a(long j11, long j12, long j13) {
        this.f16846a = j11;
        this.f16847b = j12;
        this.f16848c = j13;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f16846a == aVar.f16846a && this.f16847b == aVar.f16847b && this.f16848c == aVar.f16848c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j11 = this.f16846a;
        long j12 = this.f16847b;
        int i11 = (((((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003;
        long j13 = this.f16848c;
        return i11 ^ ((int) ((j13 >>> 32) ^ j13));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StartupTime{epochMillis=");
        sb2.append(this.f16846a);
        sb2.append(", elapsedRealtime=");
        sb2.append(this.f16847b);
        sb2.append(", uptimeMillis=");
        return a2.b.j(sb2, this.f16848c, "}");
    }
}
