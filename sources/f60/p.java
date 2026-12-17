package f60;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import na.rc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class p implements c60.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o40.l f19033a;

    public p(Function0 function0) {
        this.f19033a = rc.b(function0);
    }

    @Override // c60.f
    public final String a() {
        return b().a();
    }

    public final c60.f b() {
        return (c60.f) this.f19033a.getValue();
    }

    @Override // c60.f
    public final boolean c() {
        return false;
    }

    @Override // c60.f
    public final int d(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return b().d(name);
    }

    @Override // c60.f
    public final la.u e() {
        return b().e();
    }

    @Override // c60.f
    public final int f() {
        return b().f();
    }

    @Override // c60.f
    public final String g(int i11) {
        return b().g(i11);
    }

    @Override // c60.f
    public final List getAnnotations() {
        return p40.s.f34277b;
    }

    @Override // c60.f
    public final List h(int i11) {
        return b().h(i11);
    }

    @Override // c60.f
    public final c60.f i(int i11) {
        return b().i(i11);
    }

    @Override // c60.f
    public final boolean isInline() {
        return false;
    }

    @Override // c60.f
    public final boolean j(int i11) {
        return b().j(i11);
    }
}
