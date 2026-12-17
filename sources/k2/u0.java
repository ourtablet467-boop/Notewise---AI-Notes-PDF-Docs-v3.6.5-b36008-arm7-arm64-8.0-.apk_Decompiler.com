package k2;

import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f25650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t[] f25652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25653e;

    static {
        n2.d0.F(0);
        n2.d0.F(1);
    }

    public u0(String str, t... tVarArr) {
        tc.b.e(tVarArr.length > 0);
        this.f25650b = str;
        this.f25652d = tVarArr;
        this.f25649a = tVarArr.length;
        String str2 = tVarArr[0].f25634o;
        this.f25651c = TextUtils.isEmpty(str2) ? i0.h(tVarArr[0].f25633n) : i0.h(str2);
        String str3 = tVarArr[0].f25624d;
        str3 = (str3 == null || str3.equals("und")) ? "" : str3;
        int i11 = tVarArr[0].f25626f | 16384;
        for (int i12 = 1; i12 < tVarArr.length; i12++) {
            String str4 = tVarArr[i12].f25624d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : str4)) {
                a("languages", tVarArr[0].f25624d, tVarArr[i12].f25624d, i12);
                return;
            } else {
                if (i11 != (tVarArr[i12].f25626f | 16384)) {
                    a("role flags", Integer.toBinaryString(tVarArr[0].f25626f), Integer.toBinaryString(tVarArr[i12].f25626f), i12);
                    return;
                }
            }
        }
    }

    public static void a(String str, String str2, String str3, int i11) {
        StringBuilder sbY = a.Y("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        sbY.append(str3);
        sbY.append("' (track ");
        sbY.append(i11);
        sbY.append(")");
        n2.a.h("", new IllegalStateException(sbY.toString()));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && u0.class == obj.getClass()) {
            u0 u0Var = (u0) obj;
            if (this.f25650b.equals(u0Var.f25650b) && Arrays.equals(this.f25652d, u0Var.f25652d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f25653e == 0) {
            this.f25653e = Arrays.hashCode(this.f25652d) + a.T(527, 31, this.f25650b);
        }
        return this.f25653e;
    }

    public final String toString() {
        return this.f25650b + ": " + Arrays.toString(this.f25652d);
    }
}
