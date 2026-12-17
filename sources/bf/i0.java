package bf;

import com.google.protobuf.w0;
import f00.k1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i0 extends la.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0 f3106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f3107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.protobuf.m f3108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k1 f3109d;

    public i0(j0 j0Var, w0 w0Var, com.google.protobuf.m mVar, k1 k1Var) {
        la.y.b(k1Var == null || j0Var == j0.f3115d, "Got cause for a target change that was not a removal", new Object[0]);
        this.f3106a = j0Var;
        this.f3107b = w0Var;
        this.f3108c = mVar;
        if (k1Var == null || k1Var.e()) {
            this.f3109d = null;
        } else {
            this.f3109d = k1Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i0.class == obj.getClass()) {
            i0 i0Var = (i0) obj;
            k1 k1Var = i0Var.f3109d;
            if (this.f3106a == i0Var.f3106a && this.f3107b.equals(i0Var.f3107b) && this.f3108c.equals(i0Var.f3108c)) {
                k1 k1Var2 = this.f3109d;
                if (k1Var2 != null) {
                    return k1Var != null && k1Var2.f18825a.equals(k1Var.f18825a);
                }
                if (k1Var == null) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f3108c.hashCode() + ((this.f3107b.hashCode() + (this.f3106a.hashCode() * 31)) * 31)) * 31;
        k1 k1Var = this.f3109d;
        return iHashCode + (k1Var != null ? k1Var.f18825a.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("WatchTargetChange{changeType=");
        sb2.append(this.f3106a);
        sb2.append(", targetIds=");
        return n2.q.l(sb2, this.f3107b, '}');
    }
}
