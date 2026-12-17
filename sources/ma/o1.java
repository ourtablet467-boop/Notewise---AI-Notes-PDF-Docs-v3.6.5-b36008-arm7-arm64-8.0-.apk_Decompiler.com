package ma;

import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o1 implements h0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f28839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g0 f28840c;

    public /* synthetic */ o1(g0 g0Var, int i11) {
        this.f28839b = i11;
        this.f28840c = g0Var;
    }

    @Override // ma.h0
    public final g0 a(z zVar, j2 j2Var) {
        switch (this.f28839b) {
            case 0:
                if (j2Var.f28769a == Number.class) {
                    return (p1) this.f28840c;
                }
                return null;
            default:
                Class cls = j2Var.f28769a;
                if (cls == Calendar.class || cls == GregorianCalendar.class) {
                    return (n1) this.f28840c;
                }
                return null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public String toString() {
        switch (this.f28839b) {
            case 1:
                n1 n1Var = (n1) this.f28840c;
                String name = Calendar.class.getName();
                String name2 = GregorianCalendar.class.getName();
                return a2.b.k(k2.a.Y("Factory[type=", name, "+", name2, ",adapter="), String.valueOf(n1Var), "]");
            default:
                return super.toString();
        }
    }
}
