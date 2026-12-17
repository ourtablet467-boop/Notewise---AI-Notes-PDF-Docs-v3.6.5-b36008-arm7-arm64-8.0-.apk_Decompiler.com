package ma;

import com.google.android.gms.internal.mlkit_vision_digital_ink_common.zzck;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class u1 extends s1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b1 f29081b;

    public u1(b1 b1Var, v1 v1Var) {
        super(v1Var);
        this.f29081b = b1Var;
    }

    @Override // ma.s1
    public final Object c() {
        return this.f29081b.zza();
    }

    @Override // ma.s1
    public final Object d(Object obj) {
        return obj;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // ma.s1
    public final void e(Object obj, k2 k2Var, r1 r1Var) throws IllegalAccessException {
        Field field = r1Var.f29042a;
        Object objA = r1Var.f29044c.a(k2Var);
        if (objA == null && r1Var.f29045d) {
            return;
        }
        if (r1Var.f29046e) {
            throw new zzck("Cannot set value of 'static final' ".concat(f2.c(field, false)));
        }
        field.set(obj, objA);
    }
}
