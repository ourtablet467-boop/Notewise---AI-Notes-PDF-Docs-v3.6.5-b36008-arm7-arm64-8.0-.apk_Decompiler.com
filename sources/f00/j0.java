package f00;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f18789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f18790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f18791c;

    public j0(List list, b bVar, Object obj) {
        tc.b.k(list, "addresses");
        this.f18789a = Collections.unmodifiableList(new ArrayList(list));
        tc.b.k(bVar, "attributes");
        this.f18790b = bVar;
        this.f18791c = obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return tc.b.r(this.f18789a, j0Var.f18789a) && tc.b.r(this.f18790b, j0Var.f18790b) && tc.b.r(this.f18791c, j0Var.f18791c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18789a, this.f18790b, this.f18791c});
    }

    public final String toString() {
        ae.s sVarX = tc.b.x(this);
        sVarX.d(this.f18789a, "addresses");
        sVarX.d(this.f18790b, "attributes");
        sVarX.d(this.f18791c, "loadBalancingPolicyConfig");
        return sVarX.toString();
    }
}
