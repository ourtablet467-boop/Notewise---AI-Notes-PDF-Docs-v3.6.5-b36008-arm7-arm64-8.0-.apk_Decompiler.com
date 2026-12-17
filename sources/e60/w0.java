package e60;

import com.huawei.hms.network.embedded.c4;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class w0 implements c60.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c60.e f17911b;

    public w0(String serialName, c60.e kind) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.f17910a = serialName;
        this.f17911b = kind;
    }

    @Override // c60.f
    public final String a() {
        return this.f17910a;
    }

    @Override // c60.f
    public final boolean c() {
        return false;
    }

    @Override // c60.f
    public final int d(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // c60.f
    public final la.u e() {
        return this.f17911b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        return Intrinsics.areEqual(this.f17910a, w0Var.f17910a) && Intrinsics.areEqual(this.f17911b, w0Var.f17911b);
    }

    @Override // c60.f
    public final int f() {
        return 0;
    }

    @Override // c60.f
    public final String g(int i11) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // c60.f
    public final List getAnnotations() {
        return p40.s.f34277b;
    }

    @Override // c60.f
    public final List h(int i11) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int hashCode() {
        return (this.f17911b.hashCode() * 31) + this.f17910a.hashCode();
    }

    @Override // c60.f
    public final c60.f i(int i11) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // c60.f
    public final boolean isInline() {
        return false;
    }

    @Override // c60.f
    public final boolean j(int i11) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final String toString() {
        return n2.q.k(new StringBuilder("PrimitiveDescriptor("), this.f17910a, c4.f11940l);
    }
}
