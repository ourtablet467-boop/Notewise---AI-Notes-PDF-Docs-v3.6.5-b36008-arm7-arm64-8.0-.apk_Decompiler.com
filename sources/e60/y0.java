package e60;

import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class y0 implements c60.f, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c60.f f17916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f17918c;

    public y0(c60.f original) {
        Intrinsics.checkNotNullParameter(original, "original");
        this.f17916a = original;
        this.f17917b = original.a() + '?';
        this.f17918c = q0.b(original);
    }

    @Override // c60.f
    public final String a() {
        return this.f17917b;
    }

    @Override // e60.k
    public final Set b() {
        return this.f17918c;
    }

    @Override // c60.f
    public final boolean c() {
        return true;
    }

    @Override // c60.f
    public final int d(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f17916a.d(name);
    }

    @Override // c60.f
    public final la.u e() {
        return this.f17916a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y0) {
            return Intrinsics.areEqual(this.f17916a, ((y0) obj).f17916a);
        }
        return false;
    }

    @Override // c60.f
    public final int f() {
        return this.f17916a.f();
    }

    @Override // c60.f
    public final String g(int i11) {
        return this.f17916a.g(i11);
    }

    @Override // c60.f
    public final List getAnnotations() {
        return this.f17916a.getAnnotations();
    }

    @Override // c60.f
    public final List h(int i11) {
        return this.f17916a.h(i11);
    }

    public final int hashCode() {
        return this.f17916a.hashCode() * 31;
    }

    @Override // c60.f
    public final c60.f i(int i11) {
        return this.f17916a.i(i11);
    }

    @Override // c60.f
    public final boolean isInline() {
        return this.f17916a.isInline();
    }

    @Override // c60.f
    public final boolean j(int i11) {
        return this.f17916a.j(i11);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f17916a);
        sb2.append('?');
        return sb2.toString();
    }
}
