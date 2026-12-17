package be;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class w0 extends y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3004b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3005c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f3006d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3007e;

    public w0(long j11, String str, String str2, long j12, int i11) {
        this.f3003a = j11;
        this.f3004b = str;
        this.f3005c = str2;
        this.f3006d = j12;
        this.f3007e = i11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof y1) {
            w0 w0Var = (w0) ((y1) obj);
            String str = w0Var.f3005c;
            if (this.f3003a == w0Var.f3003a && this.f3004b.equals(w0Var.f3004b)) {
                String str2 = this.f3005c;
                if (str2 == null) {
                    if (str == null) {
                        if (this.f3006d == w0Var.f3006d && this.f3007e == w0Var.f3007e) {
                            return true;
                        }
                    }
                } else if (str2.equals(str)) {
                    if (this.f3006d == w0Var.f3006d) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        long j11 = this.f3003a;
        int iHashCode = (((((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003) ^ this.f3004b.hashCode()) * 1000003;
        String str = this.f3005c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j12 = this.f3006d;
        return ((iHashCode2 ^ ((int) ((j12 >>> 32) ^ j12))) * 1000003) ^ this.f3007e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Frame{pc=");
        sb2.append(this.f3003a);
        sb2.append(", symbol=");
        sb2.append(this.f3004b);
        sb2.append(", file=");
        sb2.append(this.f3005c);
        sb2.append(", offset=");
        sb2.append(this.f3006d);
        sb2.append(", importance=");
        return a2.b.g(this.f3007e, "}", sb2);
    }
}
