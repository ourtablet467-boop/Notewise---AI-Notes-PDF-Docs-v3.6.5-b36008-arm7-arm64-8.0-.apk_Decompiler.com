package e60;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class n0 implements c60.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n0 f17858a = new n0();

    @Override // c60.f
    public final String a() {
        return "kotlin.Nothing";
    }

    @Override // c60.f
    public final boolean c() {
        return false;
    }

    @Override // c60.f
    public final int d(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override // c60.f
    public final la.u e() {
        return c60.n.f4141e;
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // c60.f
    public final int f() {
        return 0;
    }

    @Override // c60.f
    public final String g(int i11) {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override // c60.f
    public final List getAnnotations() {
        return p40.s.f34277b;
    }

    @Override // c60.f
    public final List h(int i11) {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    public final int hashCode() {
        return (c60.n.f4141e.hashCode() * 31) - 1818355776;
    }

    @Override // c60.f
    public final c60.f i(int i11) {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override // c60.f
    public final boolean isInline() {
        return false;
    }

    @Override // c60.f
    public final boolean j(int i11) {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    public final String toString() {
        return "NothingSerialDescriptor";
    }
}
