package z8;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f47802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f47803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f47804c;

    public b(long j11, long j12, Set set) {
        this.f47802a = j11;
        this.f47803b = j12;
        this.f47804c = set;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f47802a == bVar.f47802a && this.f47803b == bVar.f47803b && this.f47804c.equals(bVar.f47804c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j11 = this.f47802a;
        int i11 = (((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003;
        long j12 = this.f47803b;
        return ((i11 ^ ((int) ((j12 >>> 32) ^ j12))) * 1000003) ^ this.f47804c.hashCode();
    }

    public final String toString() {
        return "ConfigValue{delta=" + this.f47802a + ", maxAllowedDelay=" + this.f47803b + ", flags=" + this.f47804c + "}";
    }
}
