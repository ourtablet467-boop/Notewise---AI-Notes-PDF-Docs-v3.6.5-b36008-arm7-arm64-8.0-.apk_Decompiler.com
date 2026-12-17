package k2;

import c9.tz.ShkgrRFrwilc;
import java.util.Arrays;
import java.util.List;
import oa.vc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g0[] f25522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f25523b;

    public h0(g0... g0VarArr) {
        this(-9223372036854775807L, g0VarArr);
    }

    public final h0 a(g0... g0VarArr) {
        if (g0VarArr.length == 0) {
            return this;
        }
        String str = n2.d0.f29648a;
        g0[] g0VarArr2 = this.f25522a;
        Object[] objArrCopyOf = Arrays.copyOf(g0VarArr2, g0VarArr2.length + g0VarArr.length);
        System.arraycopy(g0VarArr, 0, objArrCopyOf, g0VarArr2.length, g0VarArr.length);
        return new h0(this.f25523b, (g0[]) objArrCopyOf);
    }

    public final h0 b(h0 h0Var) {
        return h0Var == null ? this : a(h0Var.f25522a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && h0.class == obj.getClass()) {
            h0 h0Var = (h0) obj;
            if (Arrays.equals(this.f25522a, h0Var.f25522a) && this.f25523b == h0Var.f25523b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return vc.b(this.f25523b) + (Arrays.hashCode(this.f25522a) * 31);
    }

    public h0(long j11, g0... g0VarArr) {
        this.f25523b = j11;
        this.f25522a = g0VarArr;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder(ShkgrRFrwilc.DpUFOjP);
        sb2.append(Arrays.toString(this.f25522a));
        long j11 = this.f25523b;
        if (j11 == -9223372036854775807L) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + j11;
        }
        sb2.append(str);
        return sb2.toString();
    }

    public h0(List list) {
        this((g0[]) list.toArray(new g0[0]));
    }
}
