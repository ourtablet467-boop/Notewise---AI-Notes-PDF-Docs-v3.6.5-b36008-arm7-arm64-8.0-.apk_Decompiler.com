package w;

import com.huawei.hms.network.embedded.c4;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f43691a;

    public static long a(float f10, float f11) {
        return (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            if (this.f43691a == ((g) obj).f43691a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f43691a);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("(");
        long j11 = this.f43691a;
        sb2.append(Float.intBitsToFloat((int) (j11 >> 32)));
        sb2.append(", ");
        sb2.append(Float.intBitsToFloat((int) (j11 & 4294967295L)));
        sb2.append(c4.f11940l);
        return sb2.toString();
    }
}
