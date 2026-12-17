package j3;

import io.ably.lib.platform.Oq.tgIawRYiTG;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f24680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a0 f24681b;

    public y(a0 a0Var, a0 a0Var2) {
        this.f24680a = a0Var;
        this.f24681b = a0Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && y.class == obj.getClass()) {
            y yVar = (y) obj;
            if (this.f24680a.equals(yVar.f24680a) && this.f24681b.equals(yVar.f24681b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f24681b.hashCode() + (this.f24680a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder(tgIawRYiTG.rUEOAJ);
        a0 a0Var = this.f24680a;
        sb2.append(a0Var);
        a0 a0Var2 = this.f24681b;
        if (a0Var.equals(a0Var2)) {
            str = "";
        } else {
            str = ", " + a0Var2;
        }
        return a2.b.k(sb2, str, "]");
    }
}
