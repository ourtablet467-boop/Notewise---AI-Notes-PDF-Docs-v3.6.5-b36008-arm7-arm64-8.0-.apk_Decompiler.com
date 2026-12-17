package k2;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u0 f25655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final uc.f1 f25656b;

    static {
        n2.d0.F(0);
        n2.d0.F(1);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public v0(u0 u0Var, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= u0Var.f25649a)) {
            throw new IndexOutOfBoundsException();
        }
        this.f25655a = u0Var;
        this.f25656b = uc.f1.n(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && v0.class == obj.getClass()) {
            v0 v0Var = (v0) obj;
            if (this.f25655a.equals(v0Var.f25655a) && this.f25656b.equals(v0Var.f25656b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f25656b.hashCode() * 31) + this.f25655a.hashCode();
    }
}
