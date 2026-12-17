package z60;

import com.huawei.hms.network.embedded.va;
import java.util.HashMap;
import java.util.LinkedList;
import oa.w9;
import org.scilab.forge.jlatexmath.FormulaNotFoundException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class d2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashMap f47487d = new HashMap(com.huawei.hms.network.ai.z.f11586t);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HashMap f47488e = new HashMap(com.huawei.hms.network.ai.z.f11586t);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String[] f47489f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f47490g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String[] f47491h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final HashMap f47492i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinkedList f47493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f47494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f47495c;

    static {
        String[] strArr = new String[va.f14034h];
        f47489f = strArr;
        String[] strArr2 = new String[va.f14034h];
        f47490g = strArr2;
        String[] strArr3 = new String[va.f14034h];
        f47491h = strArr3;
        f47492i = new HashMap();
        sd.d dVar = new sd.d(w9.a("TeXFormulaSettings.xml"), "TeXFormulaSettings.xml");
        dVar.s(strArr, strArr2);
        dVar.t(strArr3, strArr2);
        try {
            b bVar = (b) a70.a.class.newInstance();
            String[] strArr4 = r.f47659g;
            for (Character.UnicodeBlock unicodeBlock : bVar.c()) {
                r.f47665n.put(unicodeBlock, bVar);
            }
            b bVar2 = (b) b70.a.class.newInstance();
            for (Character.UnicodeBlock unicodeBlock2 : bVar2.c()) {
                r.f47665n.put(unicodeBlock2, bVar2);
            }
        } catch (Exception unused) {
        }
    }

    public d2() {
        this.f47493a = new LinkedList();
        this.f47494b = null;
        this.f47495c = null;
        new f2(false, "", this, false);
    }

    public static d2 b(String str) {
        HashMap map = f47487d;
        d2 d2Var = (d2) map.get(str);
        if (d2Var == null) {
            String str2 = (String) f47488e.get(str);
            if (str2 == null) {
                throw new FormulaNotFoundException(df.f.l("There's no predefined TeXFormula with the name '", str, "' defined in 'PredefinedTeXFormulas.xml'!"));
            }
            d2 d2Var2 = new d2(str2);
            if (!(d2Var2.f47494b instanceof q1)) {
                map.put(str, d2Var2);
            }
            return d2Var2;
        }
        d2 d2Var3 = new d2();
        d2Var3.f47493a = new LinkedList();
        d2Var3.f47494b = null;
        d2Var3.f47495c = null;
        d dVar = d2Var.f47494b;
        if (dVar != null) {
            if (dVar instanceof q1) {
                d2Var3.a(new q1(d2Var.f47494b));
                return d2Var3;
            }
            d2Var3.a(dVar);
        }
        return d2Var3;
    }

    public final void a(d dVar) {
        if (dVar != null) {
            if (dVar instanceof u0) {
                this.f47493a.add((u0) dVar);
            }
            d dVar2 = this.f47494b;
            if (dVar2 == null) {
                this.f47494b = dVar;
                return;
            }
            if (!(dVar2 instanceof q1)) {
                this.f47494b = new q1(this.f47494b);
            }
            ((q1) this.f47494b).g(dVar);
            if (dVar instanceof i2) {
                int i11 = ((i2) dVar).f47561f;
                if (i11 == 2 || i11 == 3) {
                    ((q1) this.f47494b).g(new i());
                }
            }
        }
    }

    public d2(String str) {
        this.f47493a = new LinkedList();
        this.f47494b = null;
        this.f47495c = null;
        new f2(false, str, this, true).q();
    }

    public d2(f2 f2Var, String str, int i11) {
        this.f47493a = new LinkedList();
        this.f47494b = null;
        this.f47495c = null;
        f2Var.f47525a.getClass();
        boolean z5 = f2Var.f47536m;
        f2 f2Var2 = new f2(z5, str, this, false);
        if (z5) {
            try {
                f2Var2.q();
            } catch (Exception unused) {
            }
        } else {
            f2Var2.q();
        }
    }

    public d2(f2 f2Var, String str) {
        this.f47493a = new LinkedList();
        this.f47494b = null;
        this.f47495c = null;
        f2Var.f47525a.getClass();
        boolean z5 = f2Var.f47536m;
        f2 f2Var2 = new f2(z5, str, this);
        if (z5) {
            try {
                f2Var2.q();
                return;
            } catch (Exception unused) {
                if (this.f47494b == null) {
                    this.f47494b = new q(1);
                    return;
                }
                return;
            }
        }
        f2Var2.q();
    }

    public d2(f2 f2Var, String str, String str2, boolean z5) {
        this.f47493a = new LinkedList();
        this.f47494b = null;
        this.f47495c = str2;
        f2Var.f47525a.getClass();
        boolean z11 = f2Var.f47536m;
        f2 f2Var2 = new f2(z11, str, this, z5, 0);
        if (z11) {
            try {
                f2Var2.q();
                return;
            } catch (Exception unused) {
                if (this.f47494b == null) {
                    this.f47494b = new q(1);
                    return;
                }
                return;
            }
        }
        f2Var2.q();
    }
}
