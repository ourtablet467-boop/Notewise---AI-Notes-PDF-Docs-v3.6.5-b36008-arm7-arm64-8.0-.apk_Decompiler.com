package re;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double[] f38133a;

    public o0(double[] dArr) {
        this.f38133a = (double[]) dArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o0.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f38133a, ((o0) obj).f38133a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f38133a);
    }
}
