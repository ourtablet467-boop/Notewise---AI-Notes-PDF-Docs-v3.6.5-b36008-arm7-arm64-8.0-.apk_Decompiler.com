package bf;

import com.google.protobuf.w0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g0 extends la.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f3092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f3093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final we.h f3094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final we.k f3095d;

    public g0(List list, w0 w0Var, we.h hVar, we.k kVar) {
        this.f3092a = list;
        this.f3093b = w0Var;
        this.f3094c = hVar;
        this.f3095d = kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g0.class == obj.getClass()) {
            g0 g0Var = (g0) obj;
            we.k kVar = g0Var.f3095d;
            if (this.f3092a.equals(g0Var.f3092a) && this.f3093b.equals(g0Var.f3093b) && this.f3094c.equals(g0Var.f3094c)) {
                we.k kVar2 = this.f3095d;
                if (kVar2 != null) {
                    return kVar2.equals(kVar);
                }
                if (kVar == null) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f3094c.f44207b.hashCode() + ((this.f3093b.hashCode() + (this.f3092a.hashCode() * 31)) * 31)) * 31;
        we.k kVar = this.f3095d;
        return iHashCode + (kVar != null ? kVar.hashCode() : 0);
    }

    public final String toString() {
        return "DocumentChange{updatedTargetIds=" + this.f3092a + ", removedTargetIds=" + this.f3093b + ", key=" + this.f3094c + ", newDocument=" + this.f3095d + '}';
    }
}
