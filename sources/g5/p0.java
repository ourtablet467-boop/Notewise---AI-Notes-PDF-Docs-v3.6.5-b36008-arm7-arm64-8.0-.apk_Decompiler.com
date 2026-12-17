package g5;

import android.graphics.Rect;
import android.view.View;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f20151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f20152c;

    public p0(int i11, String identityHash, String legacyIdentityHash) {
        Intrinsics.checkNotNullParameter(identityHash, "identityHash");
        Intrinsics.checkNotNullParameter(legacyIdentityHash, "legacyIdentityHash");
        this.f20150a = i11;
        this.f20151b = identityHash;
        this.f20152c = legacyIdentityHash;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static p0 b(androidx.recyclerview.widget.a aVar, int i11) {
        if (i11 == 0) {
            return new o0(aVar, 0);
        }
        if (i11 == 1) {
            return new o0(aVar, 1);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public abstract void a(p5.a aVar);

    public abstract void c(p5.a aVar);

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f(View view);

    public abstract int g(View view);

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m();

    public abstract int n();

    public int o() {
        if (Integer.MIN_VALUE == this.f20150a) {
            return 0;
        }
        return n() - this.f20150a;
    }

    public abstract int p(View view);

    public abstract int q(View view);

    public abstract void r(int i11);

    public abstract void s(p5.a aVar);

    public abstract void t(p5.a aVar);

    public abstract void u(p5.a aVar);

    public abstract void v(p5.a aVar);

    public abstract g9.a w(p5.a aVar);

    public p0(androidx.recyclerview.widget.a aVar) {
        this.f20150a = IntCompanionObject.MIN_VALUE;
        this.f20152c = new Rect();
        this.f20151b = aVar;
    }

    public p0(n1.i iVar) {
        this.f20150a = 0;
        this.f20152c = new n1.d();
        this.f20151b = iVar;
    }
}
