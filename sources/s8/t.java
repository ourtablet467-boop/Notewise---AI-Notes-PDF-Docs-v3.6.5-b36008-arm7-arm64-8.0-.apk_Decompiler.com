package s8;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class t extends f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f39149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f39150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f39151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f39152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f39153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f39154f;

    public t(long j11, long j12, n nVar, Integer num, String str, ArrayList arrayList) {
        j0 j0Var = j0.f39117b;
        this.f39149a = j11;
        this.f39150b = j12;
        this.f39151c = nVar;
        this.f39152d = num;
        this.f39153e = str;
        this.f39154f = arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005c  */
    /* JADX WARN: Code duplicated, block: B:25:0x005f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0061  */
    /* JADX WARN: Code duplicated, block: B:28:0x0069  */
    /* JADX WARN: Code duplicated, block: B:31:0x0074  */
    public final boolean equals(Object obj) {
        String str;
        if (obj != this) {
            if (obj instanceof f0) {
                t tVar = (t) ((f0) obj);
                Object obj2 = j0.f39117b;
                ArrayList arrayList = tVar.f39154f;
                String str2 = tVar.f39153e;
                Integer num = tVar.f39152d;
                n nVar = tVar.f39151c;
                if (this.f39149a == tVar.f39149a && this.f39150b == tVar.f39150b && this.f39151c.equals(nVar)) {
                    Integer num2 = this.f39152d;
                    if (num2 == null) {
                        if (num == null) {
                            str = this.f39153e;
                            if (str == null) {
                                if (str2 == null) {
                                    if (this.f39154f.equals(arrayList) && obj2.equals(obj2)) {
                                    }
                                }
                            } else if (str.equals(str2)) {
                                if (this.f39154f.equals(arrayList)) {
                                }
                            }
                        }
                    } else if (num2.equals(num)) {
                        str = this.f39153e;
                        if (str == null) {
                            if (str2 == null) {
                                if (this.f39154f.equals(arrayList)) {
                                }
                            }
                        } else if (str.equals(str2)) {
                            if (this.f39154f.equals(arrayList)) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        long j11 = this.f39149a;
        long j12 = this.f39150b;
        int iHashCode = (((((((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j12 >>> 32) ^ j12))) * 1000003) ^ this.f39151c.hashCode()) * 1000003;
        int iHashCode2 = 0;
        Integer num = this.f39152d;
        int iHashCode3 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f39153e;
        if (str != null) {
            iHashCode2 = str.hashCode();
        }
        return ((((iHashCode3 ^ iHashCode2) * 1000003) ^ this.f39154f.hashCode()) * 1000003) ^ j0.f39117b.hashCode();
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.f39149a + ", requestUptimeMs=" + this.f39150b + ", clientInfo=" + this.f39151c + ", logSource=" + this.f39152d + ", logSourceName=" + this.f39153e + ", logEvents=" + this.f39154f + ", qosTier=" + j0.f39117b + "}";
    }
}
