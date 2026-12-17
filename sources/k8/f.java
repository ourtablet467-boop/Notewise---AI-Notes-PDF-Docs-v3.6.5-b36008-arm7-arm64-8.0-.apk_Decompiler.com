package k8;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f25946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f25947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f25948e;

    public f(String str, int i11, int i12, boolean z5, boolean z11) {
        this.f25944a = i11;
        this.f25945b = i12;
        this.f25946c = z5;
        this.f25947d = z11;
        this.f25948e = str;
    }

    @Override // k8.e
    public final boolean a(x0 x0Var) {
        int i11;
        int i12;
        boolean z5 = this.f25947d;
        String strN = this.f25948e;
        if (z5 && strN == null) {
            strN = x0Var.n();
        }
        v0 v0Var = x0Var.f26158b;
        if (v0Var != null) {
            Iterator it = v0Var.getChildren().iterator();
            i11 = 0;
            i12 = 0;
            loop0: while (true) {
                while (true) {
                    if (!it.hasNext()) {
                        break loop0;
                    }
                    x0 x0Var2 = (x0) ((z0) it.next());
                    if (x0Var2 == x0Var) {
                        i11 = i12;
                    }
                    if (strN != null && !x0Var2.n().equals(strN)) {
                        break;
                    }
                    i12++;
                }
            }
        } else {
            i11 = 0;
            i12 = 1;
        }
        int i13 = this.f25946c ? i11 + 1 : i12 - i11;
        int i14 = this.f25944a;
        int i15 = this.f25945b;
        if (i14 == 0) {
            if (i13 == i15) {
                return true;
            }
            return false;
        }
        int i16 = i13 - i15;
        if (i16 % i14 == 0) {
            if (Integer.signum(i16) != 0) {
                if (Integer.signum(i16) == Integer.signum(i14)) {
                }
            }
            return true;
        }
        return false;
    }

    public final String toString() {
        Object obj = this.f25946c ? "" : "last-";
        boolean z5 = this.f25947d;
        int i11 = this.f25945b;
        int i12 = this.f25944a;
        return z5 ? String.format("nth-%schild(%dn%+d of type <%s>)", obj, Integer.valueOf(i12), Integer.valueOf(i11), this.f25948e) : String.format("nth-%schild(%dn%+d)", obj, Integer.valueOf(i12), Integer.valueOf(i11));
    }
}
