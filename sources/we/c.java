package we;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f44196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f44197b;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public c(long j11, b bVar) {
        this.f44196a = j11;
        if (bVar == null) {
            throw new NullPointerException("Null offset");
        }
        this.f44197b = bVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f44196a == cVar.f44196a && this.f44197b.equals(cVar.f44197b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j11 = this.f44196a;
        return ((((int) ((j11 >>> 32) ^ j11)) ^ 1000003) * 1000003) ^ this.f44197b.hashCode();
    }

    public final String toString() {
        return "IndexState{sequenceNumber=" + this.f44196a + ", offset=" + this.f44197b + "}";
    }
}
