package u8;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f41013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f41014b;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public a(int i11, long j11) {
        if (i11 == 0) {
            throw new NullPointerException("Null status");
        }
        this.f41013a = i11;
        this.f41014b = j11;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (z.d.b(this.f41013a, aVar.f41013a) && this.f41014b == aVar.f41014b) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iE = (z.d.e(this.f41013a) ^ 1000003) * 1000003;
        long j11 = this.f41014b;
        return iE ^ ((int) ((j11 >>> 32) ^ j11));
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("BackendResponse{status=");
        int i11 = this.f41013a;
        if (i11 == 1) {
            str = "OK";
        } else if (i11 == 2) {
            str = "TRANSIENT_ERROR";
        } else if (i11 != 3) {
            str = i11 != 4 ? "null" : "INVALID_PAYLOAD";
        } else {
            str = "FATAL_ERROR";
        }
        sb2.append(str);
        sb2.append(", nextRequestWaitMillis=");
        return a2.b.j(sb2, this.f41014b, "}");
    }
}
