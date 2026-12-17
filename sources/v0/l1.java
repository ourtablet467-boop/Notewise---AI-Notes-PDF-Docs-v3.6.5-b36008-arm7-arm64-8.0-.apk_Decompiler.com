package v0;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import oa.t9;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class l1 extends q1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f41859h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Method f41860i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Class f41861j;
    public static Field k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Field f41862l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WindowInsets f41863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m0.b[] f41864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m0.b f41865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public s1 f41866f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public m0.b f41867g;

    public l1(s1 s1Var, WindowInsets windowInsets) {
        super(s1Var);
        this.f41865e = null;
        this.f41863c = windowInsets;
    }

    private m0.b t(int i11, boolean z5) {
        m0.b bVarA = m0.b.f28189e;
        for (int i12 = 1; i12 <= 256; i12 <<= 1) {
            if ((i11 & i12) != 0) {
                bVarA = m0.b.a(bVarA, u(i12, z5));
            }
        }
        return bVarA;
    }

    private m0.b v() {
        s1 s1Var = this.f41866f;
        return s1Var != null ? s1Var.f41902a.i() : m0.b.f28189e;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private m0.b w(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!f41859h) {
            y();
        }
        Method method = f41860i;
        if (method != null && f41861j != null && k != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke != null) {
                    Rect rect = (Rect) k.get(f41862l.get(objInvoke));
                    if (rect != null) {
                        return m0.b.b(rect.left, rect.top, rect.right, rect.bottom);
                    }
                }
            } catch (ReflectiveOperationException e10) {
                e10.getMessage();
            }
        }
        return null;
    }

    private static void y() {
        try {
            f41860i = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f41861j = cls;
            k = cls.getDeclaredField("mVisibleInsets");
            f41862l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            k.setAccessible(true);
            f41862l.setAccessible(true);
        } catch (ReflectiveOperationException e10) {
            e10.getMessage();
        }
        f41859h = true;
    }

    @Override // v0.q1
    public void d(View view) {
        m0.b bVarW = w(view);
        if (bVarW == null) {
            bVarW = m0.b.f28189e;
        }
        z(bVarW);
    }

    @Override // v0.q1
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return Objects.equals(this.f41867g, ((l1) obj).f41867g);
        }
        return false;
    }

    @Override // v0.q1
    public m0.b f(int i11) {
        return t(i11, false);
    }

    @Override // v0.q1
    public m0.b g(int i11) {
        return t(i11, true);
    }

    @Override // v0.q1
    public final m0.b k() {
        if (this.f41865e == null) {
            WindowInsets windowInsets = this.f41863c;
            this.f41865e = m0.b.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f41865e;
    }

    @Override // v0.q1
    public s1 m(int i11, int i12, int i13, int i14) {
        k1 i1Var;
        s1 s1VarG = s1.g(null, this.f41863c);
        int i15 = Build.VERSION.SDK_INT;
        if (i15 >= 30) {
            i1Var = new j1(s1VarG);
        } else {
            i1Var = i15 >= 29 ? new i1(s1VarG) : new g1(s1VarG);
        }
        i1Var.g(s1.e(k(), i11, i12, i13, i14));
        i1Var.e(s1.e(i(), i11, i12, i13, i14));
        return i1Var.b();
    }

    @Override // v0.q1
    public boolean o() {
        return this.f41863c.isRound();
    }

    @Override // v0.q1
    public boolean p(int i11) {
        for (int i12 = 1; i12 <= 256; i12 <<= 1) {
            if ((i11 & i12) != 0 && !x(i12)) {
                return false;
            }
        }
        return true;
    }

    @Override // v0.q1
    public void q(m0.b[] bVarArr) {
        this.f41864d = bVarArr;
    }

    @Override // v0.q1
    public void r(s1 s1Var) {
        this.f41866f = s1Var;
    }

    public m0.b u(int i11, boolean z5) {
        int i12;
        int i13 = 0;
        if (i11 == 1) {
            return z5 ? m0.b.b(0, Math.max(v().f28191b, k().f28191b), 0, 0) : m0.b.b(0, k().f28191b, 0, 0);
        }
        m0.b bVarI = null;
        if (i11 == 2) {
            if (z5) {
                m0.b bVarV = v();
                m0.b bVarI2 = i();
                return m0.b.b(Math.max(bVarV.f28190a, bVarI2.f28190a), 0, Math.max(bVarV.f28192c, bVarI2.f28192c), Math.max(bVarV.f28193d, bVarI2.f28193d));
            }
            m0.b bVarK = k();
            s1 s1Var = this.f41866f;
            if (s1Var != null) {
                bVarI = s1Var.f41902a.i();
            }
            int iMin = bVarK.f28193d;
            if (bVarI != null) {
                iMin = Math.min(iMin, bVarI.f28193d);
            }
            return m0.b.b(bVarK.f28190a, 0, bVarK.f28192c, iMin);
        }
        m0.b bVar = m0.b.f28189e;
        if (i11 != 8) {
            if (i11 == 16) {
                return j();
            }
            if (i11 == 32) {
                return h();
            }
            if (i11 == 64) {
                return l();
            }
            if (i11 == 128) {
                s1 s1Var2 = this.f41866f;
                j jVarE = s1Var2 != null ? s1Var2.f41902a.e() : e();
                if (jVarE != null) {
                    int i14 = Build.VERSION.SDK_INT;
                    int iJ = i14 >= 28 ? g6.e.j(jVarE.f41839a) : 0;
                    int iL = i14 >= 28 ? g6.e.l(jVarE.f41839a) : 0;
                    int iK = i14 >= 28 ? g6.e.k(jVarE.f41839a) : 0;
                    if (i14 >= 28) {
                        i13 = g6.e.i(jVarE.f41839a);
                    }
                    return m0.b.b(iJ, iL, iK, i13);
                }
            }
            return bVar;
        }
        m0.b[] bVarArr = this.f41864d;
        if (bVarArr != null) {
            bVarI = bVarArr[t9.a(8)];
        }
        if (bVarI != null) {
            return bVarI;
        }
        m0.b bVarK2 = k();
        m0.b bVarV2 = v();
        int i15 = bVarK2.f28193d;
        if (i15 > bVarV2.f28193d) {
            return m0.b.b(0, 0, 0, i15);
        }
        m0.b bVar2 = this.f41867g;
        if (bVar2 != null && !bVar2.equals(bVar) && (i12 = this.f41867g.f28193d) > bVarV2.f28193d) {
            return m0.b.b(0, 0, 0, i12);
        }
        return bVar;
    }

    public boolean x(int i11) {
        if (i11 != 1 && i11 != 2) {
            if (i11 == 4) {
                return false;
            }
            if (i11 != 8 && i11 != 128) {
                return true;
            }
        }
        return !u(i11, false).equals(m0.b.f28189e);
    }

    public void z(m0.b bVar) {
        this.f41867g = bVar;
    }
}
