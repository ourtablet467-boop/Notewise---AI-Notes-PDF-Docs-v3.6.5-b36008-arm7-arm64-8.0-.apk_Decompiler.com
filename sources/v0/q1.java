package v0;

import android.os.Build;
import android.view.View;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class q1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s1 f41891b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s1 f41892a;

    static {
        k1 i1Var;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 30) {
            i1Var = new j1();
        } else {
            i1Var = i11 >= 29 ? new i1() : new g1();
        }
        f41891b = i1Var.b().f41902a.a().f41902a.b().f41902a.c();
    }

    public q1(s1 s1Var) {
        this.f41892a = s1Var;
    }

    public s1 a() {
        return this.f41892a;
    }

    public s1 b() {
        return this.f41892a;
    }

    public s1 c() {
        return this.f41892a;
    }

    public void d(View view) {
    }

    public j e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q1)) {
            return false;
        }
        q1 q1Var = (q1) obj;
        return o() == q1Var.o() && n() == q1Var.n() && Objects.equals(k(), q1Var.k()) && Objects.equals(i(), q1Var.i()) && Objects.equals(e(), q1Var.e());
    }

    public m0.b f(int i11) {
        return m0.b.f28189e;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public m0.b g(int i11) {
        if ((i11 & 8) == 0) {
            return m0.b.f28189e;
        }
        throw new IllegalArgumentException("Unable to query the maximum insets for IME");
    }

    public m0.b h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e());
    }

    public m0.b i() {
        return m0.b.f28189e;
    }

    public m0.b j() {
        return k();
    }

    public m0.b k() {
        return m0.b.f28189e;
    }

    public m0.b l() {
        return k();
    }

    public s1 m(int i11, int i12, int i13, int i14) {
        return f41891b;
    }

    public boolean n() {
        return false;
    }

    public boolean o() {
        return false;
    }

    public boolean p(int i11) {
        return true;
    }

    public void q(m0.b[] bVarArr) {
    }

    public void r(s1 s1Var) {
    }

    public void s(m0.b bVar) {
    }
}
