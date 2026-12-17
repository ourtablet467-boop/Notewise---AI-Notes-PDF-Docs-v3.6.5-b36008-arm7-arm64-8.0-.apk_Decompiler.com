package be;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d0 extends o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f2763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f2764f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f2765g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f2766h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f2767i;

    public d0(int i11, String str, int i12, int i13, long j11, long j12, long j13, String str2, List list) {
        this.f2759a = i11;
        this.f2760b = str;
        this.f2761c = i12;
        this.f2762d = i13;
        this.f2763e = j11;
        this.f2764f = j12;
        this.f2765g = j13;
        this.f2766h = str2;
        this.f2767i = list;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0081  */
    /* JADX WARN: Code duplicated, block: B:34:0x0084  */
    /* JADX WARN: Code duplicated, block: B:35:0x0086  */
    /* JADX WARN: Code duplicated, block: B:37:0x008e  */
    public final boolean equals(Object obj) {
        List list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof o1) {
            d0 d0Var = (d0) ((o1) obj);
            List list2 = d0Var.f2767i;
            String str = d0Var.f2766h;
            if (this.f2759a == d0Var.f2759a && this.f2760b.equals(d0Var.f2760b) && this.f2761c == d0Var.f2761c && this.f2762d == d0Var.f2762d && this.f2763e == d0Var.f2763e && this.f2764f == d0Var.f2764f && this.f2765g == d0Var.f2765g) {
                String str2 = this.f2766h;
                if (str2 == null) {
                    if (str == null) {
                        list = this.f2767i;
                        if (list == null) {
                            if (list2 == null) {
                                return true;
                            }
                        } else if (list.equals(list2)) {
                            return true;
                        }
                    }
                } else if (str2.equals(str)) {
                    list = this.f2767i;
                    if (list == null) {
                        if (list2 == null) {
                            return true;
                        }
                    } else if (list.equals(list2)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.f2759a ^ 1000003) * 1000003) ^ this.f2760b.hashCode()) * 1000003) ^ this.f2761c) * 1000003) ^ this.f2762d) * 1000003;
        long j11 = this.f2763e;
        int i11 = (iHashCode ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f2764f;
        int i12 = (i11 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003;
        long j13 = this.f2765g;
        int i13 = (i12 ^ ((int) (j13 ^ (j13 >>> 32)))) * 1000003;
        int iHashCode2 = 0;
        String str = this.f2766h;
        int iHashCode3 = (i13 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f2767i;
        if (list != null) {
            iHashCode2 = list.hashCode();
        }
        return iHashCode3 ^ iHashCode2;
    }

    public final String toString() {
        return "ApplicationExitInfo{pid=" + this.f2759a + ", processName=" + this.f2760b + ", reasonCode=" + this.f2761c + ", importance=" + this.f2762d + ", pss=" + this.f2763e + ", rss=" + this.f2764f + ", timestamp=" + this.f2765g + ", traceFile=" + this.f2766h + ", buildIdMappingForArch=" + this.f2767i + "}";
    }
}
