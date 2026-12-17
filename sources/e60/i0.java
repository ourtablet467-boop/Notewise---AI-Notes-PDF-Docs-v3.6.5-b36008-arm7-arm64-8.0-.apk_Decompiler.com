package e60;

import com.huawei.hms.network.embedded.c4;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class i0 implements c60.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c60.f f17835a;

    public i0(c60.f fVar) {
        this.f17835a = fVar;
    }

    @Override // c60.f
    public final boolean c() {
        return false;
    }

    @Override // c60.f
    public final int d(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Integer numP = k50.r.P(name);
        if (numP != null) {
            return numP.intValue();
        }
        throw new IllegalArgumentException(name.concat(" is not a valid list index"));
    }

    @Override // c60.f
    public final la.u e() {
        return c60.n.f4139c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return Intrinsics.areEqual(this.f17835a, i0Var.f17835a) && Intrinsics.areEqual(a(), i0Var.a());
    }

    @Override // c60.f
    public final int f() {
        return 1;
    }

    @Override // c60.f
    public final String g(int i11) {
        return String.valueOf(i11);
    }

    @Override // c60.f
    public final List getAnnotations() {
        return p40.s.f34277b;
    }

    @Override // c60.f
    public final List h(int i11) {
        if (i11 >= 0) {
            return p40.s.f34277b;
        }
        StringBuilder sbM = a2.b.m(i11, "Illegal index ", ", ");
        sbM.append(a());
        sbM.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbM.toString().toString());
    }

    public final int hashCode() {
        return a().hashCode() + (this.f17835a.hashCode() * 31);
    }

    @Override // c60.f
    public final c60.f i(int i11) {
        if (i11 >= 0) {
            return this.f17835a;
        }
        StringBuilder sbM = a2.b.m(i11, "Illegal index ", ", ");
        sbM.append(a());
        sbM.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbM.toString().toString());
    }

    @Override // c60.f
    public final boolean isInline() {
        return false;
    }

    @Override // c60.f
    public final boolean j(int i11) {
        if (i11 >= 0) {
            return false;
        }
        StringBuilder sbM = a2.b.m(i11, "Illegal index ", ", ");
        sbM.append(a());
        sbM.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbM.toString().toString());
    }

    public final String toString() {
        return a() + c4.k + this.f17835a + c4.f11940l;
    }
}
