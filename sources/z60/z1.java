package z60;

import com.onesignal.common.threading.sag.isCTHrQmz;
import java.util.BitSet;
import java.util.HashMap;
import oa.w9;
import org.scilab.forge.jlatexmath.SymbolMappingNotFoundException;
import org.scilab.forge.jlatexmath.SymbolNotFoundException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class z1 extends n {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final HashMap f47756h = new g2(w9.a("TeXSymbols.xml"), "TeXSymbols.xml").a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f47757f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public char f47758g;

    static {
        BitSet bitSet = new BitSet(16);
        bitSet.set(0);
        bitSet.set(1);
        bitSet.set(2);
        bitSet.set(3);
        bitSet.set(4);
        bitSet.set(5);
        bitSet.set(6);
        bitSet.set(10);
    }

    public z1(String str, int i11) {
        this.f47757f = str;
        this.f47476b = i11;
        if (i11 == 1) {
            this.f47477c = 0;
        }
    }

    @Override // z60.d
    public final h d(a2 a2Var) {
        char c8;
        b2 b2Var = a2Var.f47438d;
        int i11 = a2Var.f47437c;
        r rVar = (r) b2Var;
        j jVarD = rVar.d(i11, this.f47757f);
        h lVar = new l(jVarD);
        if (a2Var.f47442h && (c8 = this.f47758g) != 0 && Character.isLowerCase(c8)) {
            try {
                lVar = new t1(new l(rVar.d(i11, d2.f47490g[Character.toUpperCase(this.f47758g)])), 0.8d, 0.8d);
            } catch (SymbolMappingNotFoundException unused) {
            }
        }
        if (this.f47476b != 1) {
            return lVar;
        }
        if (i11 < 2 && rVar.q(jVarD)) {
            jVarD = rVar.k(jVarD, i11);
        }
        l lVar2 = new l(jVarD);
        lVar2.f47549g = ((-(lVar2.f47547e + lVar2.f47548f)) / 2.0f) - ((r) a2Var.f47438d).c(a2Var.f47437c);
        float f10 = jVarD.f47565c.f47706d;
        j0 j0Var = new j0(lVar2);
        if (f10 > 1.0E-7f) {
            j0Var.b(new g0(f10, 0.0f, 0.0f, 0.0f));
        }
        return j0Var;
    }

    @Override // z60.n
    public final m g(b2 b2Var) {
        j jVarD = ((r) b2Var).d(0, this.f47757f);
        char c8 = jVarD.f47563a;
        int i11 = jVarD.f47566d;
        return new m(i11, i11, c8);
    }

    public static z1 h(String str) {
        Object obj = f47756h.get(str);
        if (obj != null) {
            return (z1) obj;
        }
        throw new SymbolNotFoundException(df.f.l(isCTHrQmz.flrbH, str, "' defined in 'TeXSymbols.xml'!"));
    }
}
