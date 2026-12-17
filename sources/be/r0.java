package be;

import com.onesignal.common.threading.sag.isCTHrQmz;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class r0 extends v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f2961d;

    public r0(long j11, long j12, String str, String str2) {
        this.f2958a = j11;
        this.f2959b = j12;
        this.f2960c = str;
        this.f2961d = str2;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof v1) {
            r0 r0Var = (r0) ((v1) obj);
            String str2 = r0Var.f2961d;
            if (this.f2958a == r0Var.f2958a && this.f2959b == r0Var.f2959b && this.f2960c.equals(r0Var.f2960c) && ((str = this.f2961d) != null ? str.equals(str2) : str2 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j11 = this.f2958a;
        long j12 = this.f2959b;
        int iHashCode = (((((((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j12 >>> 32) ^ j12))) * 1000003) ^ this.f2960c.hashCode()) * 1000003;
        String str = this.f2961d;
        return iHashCode ^ (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BinaryImage{baseAddress=");
        sb2.append(this.f2958a);
        sb2.append(", size=");
        sb2.append(this.f2959b);
        sb2.append(isCTHrQmz.LvRRPVAMx);
        sb2.append(this.f2960c);
        sb2.append(", uuid=");
        return a2.b.k(sb2, this.f2961d, "}");
    }
}
