package ma;

import com.google.android.gms.internal.mlkit_vision_digital_ink_common.zzcq;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class s1 extends g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v1 f29053a;

    public s1(v1 v1Var) {
        this.f29053a = v1Var;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // ma.g0
    public final Object a(k2 k2Var) {
        if (k2Var.b1() == 9) {
            k2Var.X0();
            return null;
        }
        Object objC = c();
        Map map = this.f29053a.f29085a;
        try {
            k2Var.U0();
            while (k2Var.Z0()) {
                r1 r1Var = (r1) map.get(k2Var.K0());
                if (r1Var == null) {
                    k2Var.Y0();
                } else {
                    e(objC, k2Var, r1Var);
                }
            }
            k2Var.W0();
            return d(objC);
        } catch (IllegalAccessException e10) {
            t0 t0Var = f2.f28740a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.12.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e10);
        } catch (IllegalStateException e11) {
            throw new zzcq(e11);
        }
    }

    public abstract Object c();

    public abstract Object d(Object obj);

    public abstract void e(Object obj, k2 k2Var, r1 r1Var);
}
