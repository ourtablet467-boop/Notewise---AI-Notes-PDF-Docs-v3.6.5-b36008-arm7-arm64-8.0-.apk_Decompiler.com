package v0;

import android.graphics.Rect;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g1 extends k1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Field f41824e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f41825f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Constructor f41826g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f41827h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WindowInsets f41828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m0.b f41829d;

    public g1() {
        this.f41828c = i();
    }

    private static WindowInsets i() {
        if (!f41825f) {
            try {
                f41824e = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException unused) {
            }
            f41825f = true;
        }
        Field field = f41824e;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException unused2) {
            }
        }
        if (!f41827h) {
            try {
                f41826g = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException unused3) {
            }
            f41827h = true;
        }
        Constructor constructor = f41826g;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException unused4) {
            }
        }
        return null;
    }

    @Override // v0.k1
    public s1 b() {
        a();
        s1 s1VarG = s1.g(null, this.f41828c);
        m0.b[] bVarArr = this.f41858b;
        q1 q1Var = s1VarG.f41902a;
        q1Var.q(bVarArr);
        q1Var.s(this.f41829d);
        return s1VarG;
    }

    @Override // v0.k1
    public void e(m0.b bVar) {
        this.f41829d = bVar;
    }

    @Override // v0.k1
    public void g(m0.b bVar) {
        WindowInsets windowInsets = this.f41828c;
        if (windowInsets != null) {
            this.f41828c = windowInsets.replaceSystemWindowInsets(bVar.f28190a, bVar.f28191b, bVar.f28192c, bVar.f28193d);
        }
    }

    public g1(s1 s1Var) {
        super(s1Var);
        this.f41828c = s1Var.f();
    }
}
