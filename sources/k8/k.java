package k8;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f25991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f25992b;

    public k(boolean z5, String str) {
        this.f25991a = z5;
        this.f25992b = str;
    }

    @Override // k8.e
    public final boolean a(x0 x0Var) {
        int i11;
        boolean z5 = this.f25991a;
        String strN = this.f25992b;
        if (z5 && strN == null) {
            strN = x0Var.n();
        }
        v0 v0Var = x0Var.f26158b;
        if (v0Var != null) {
            Iterator it = v0Var.getChildren().iterator();
            i11 = 0;
            loop0: while (true) {
                while (true) {
                    if (!it.hasNext()) {
                        break loop0;
                    }
                    x0 x0Var2 = (x0) ((z0) it.next());
                    if (strN != null && !x0Var2.n().equals(strN)) {
                        break;
                    }
                    i11++;
                }
            }
        } else {
            i11 = 1;
        }
        return i11 == 1;
    }

    public final String toString() {
        return this.f25991a ? df.f.l("only-of-type <", this.f25992b, ">") : "only-child";
    }
}
