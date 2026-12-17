package e60;

import com.huawei.hms.network.embedded.c4;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class g0 implements c60.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c60.f f17825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c60.f f17826b;

    public g0(c60.f keyDesc, c60.f valueDesc) {
        Intrinsics.checkNotNullParameter(keyDesc, "keyDesc");
        Intrinsics.checkNotNullParameter(valueDesc, "valueDesc");
        this.f17825a = keyDesc;
        this.f17826b = valueDesc;
    }

    @Override // c60.f
    public final String a() {
        return "kotlin.collections.LinkedHashMap";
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
        throw new IllegalArgumentException(name.concat(" is not a valid map index"));
    }

    @Override // c60.f
    public final la.u e() {
        return c60.n.f4140d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return Intrinsics.areEqual("kotlin.collections.LinkedHashMap", "kotlin.collections.LinkedHashMap") && Intrinsics.areEqual(this.f17825a, g0Var.f17825a) && Intrinsics.areEqual(this.f17826b, g0Var.f17826b);
    }

    @Override // c60.f
    public final int f() {
        return 2;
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
        throw new IllegalArgumentException(a2.b.f(i11, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices").toString());
    }

    public final int hashCode() {
        return this.f17826b.hashCode() + ((this.f17825a.hashCode() + 710441009) * 31);
    }

    @Override // c60.f
    public final c60.f i(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException(a2.b.f(i11, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices").toString());
        }
        int i12 = i11 % 2;
        if (i12 == 0) {
            return this.f17825a;
        }
        if (i12 == 1) {
            return this.f17826b;
        }
        throw new IllegalStateException("Unreached");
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
        throw new IllegalArgumentException(a2.b.f(i11, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices").toString());
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.f17825a + ", " + this.f17826b + c4.f11940l;
    }
}
