package mf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f29179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29180c;

    public b(String str, long j11, int i11) {
        this.f29178a = str;
        this.f29179b = j11;
        this.f29180c = i11;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:19:0x0039  */
    /* JADX WARN: Code duplicated, block: B:21:0x003c  */
    /* JADX WARN: Code duplicated, block: B:22:0x003e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0046  */
    public final boolean equals(Object obj) {
        int i11;
        if (obj != this) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                int i12 = bVar.f29180c;
                String str = bVar.f29178a;
                String str2 = this.f29178a;
                if (str2 == null) {
                    if (str == null) {
                        if (this.f29179b == bVar.f29179b) {
                            i11 = this.f29180c;
                            if (i11 == 0) {
                                if (i12 == 0) {
                                }
                            } else if (z.d.b(i11, i12)) {
                            }
                        }
                    }
                } else if (str2.equals(str)) {
                    if (this.f29179b == bVar.f29179b) {
                        i11 = this.f29180c;
                        if (i11 == 0) {
                            if (i12 == 0) {
                            }
                        } else if (z.d.b(i11, i12)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iE = 0;
        String str = this.f29178a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j11 = this.f29179b;
        int i11 = (((iHashCode ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003;
        int i12 = this.f29180c;
        if (i12 != 0) {
            iE = z.d.e(i12);
        }
        return iE ^ i11;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("TokenResult{token=");
        sb2.append(this.f29178a);
        sb2.append(", tokenExpirationTimestamp=");
        sb2.append(this.f29179b);
        sb2.append(", responseCode=");
        int i11 = this.f29180c;
        if (i11 == 1) {
            str = "OK";
        } else if (i11 != 2) {
            str = i11 != 3 ? "null" : "AUTH_ERROR";
        } else {
            str = "BAD_CONFIG";
        }
        sb2.append(str);
        sb2.append("}");
        return sb2.toString();
    }
}
