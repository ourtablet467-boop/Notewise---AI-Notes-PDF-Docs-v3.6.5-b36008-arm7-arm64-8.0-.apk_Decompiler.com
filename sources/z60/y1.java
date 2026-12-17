package z60;

import com.huawei.hms.mlsdk.objects.internal.client.GQfX.kcUYe;
import java.util.HashMap;
import org.scilab.forge.jlatexmath.InvalidUnitException;
import rs.tYZV.rDwfgPvJwavdOj;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class y1 extends d {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final HashMap f47745l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final x1[] f47746m;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f47747e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f47748f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f47749g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f47750h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f47751i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f47752j;
    public final int k;

    public y1() {
        this.f47747e = true;
    }

    public static void g(int i11) {
        if (i11 < 0 || i11 >= f47746m.length) {
            throw new InvalidUnitException();
        }
    }

    public static float h(int i11, a2 a2Var) {
        return f47746m[i11].g(a2Var);
    }

    public static float[] i(String str) {
        Integer num;
        if (str == null) {
            return new float[]{2.0f, 0.0f};
        }
        int i11 = 0;
        while (i11 < str.length() && !Character.isLetter(str.charAt(i11))) {
            i11++;
        }
        try {
            return new float[]{(i11 == str.length() || (num = (Integer) f47745l.get(str.substring(i11).toLowerCase())) == null) ? 2 : num.intValue(), Float.parseFloat(str.substring(0, i11))};
        } catch (NumberFormatException unused) {
            return new float[]{Float.NaN};
        }
    }

    @Override // z60.d
    public final h d(a2 a2Var) {
        g0 g0VarA;
        if (!this.f47747e) {
            return new g0(h(this.f47751i, a2Var) * this.f47749g, h(this.f47752j, a2Var) * this.f47750h, h(this.k, a2Var) * 0.0f, 0.0f);
        }
        int i11 = this.f47748f;
        if (i11 == 0) {
            b2 b2Var = a2Var.f47438d;
            int i12 = a2Var.f47437c;
            ((r) b2Var).getClass();
            b0 b0Var = r.f47662j[((Number) r.f47663l.get("spacefontid")).intValue()];
            float fM = r.m(i12);
            HashMap map = d2.f47487d;
            return new g0(b0Var.f47457m * fM * 1.0f * 1.0f, 0.0f, 0.0f, 0.0f);
        }
        int i13 = i11 < 0 ? -i11 : i11;
        if (i13 == 1) {
            g0VarA = f0.a(7, 1, a2Var);
        } else {
            g0VarA = i13 == 2 ? f0.a(2, 1, a2Var) : f0.a(3, 1, a2Var);
        }
        if (i11 < 0) {
            g0VarA.f47546d = -g0VarA.f47546d;
        }
        return g0VarA;
    }

    static {
        HashMap map = new HashMap();
        f47745l = map;
        k2.a.d0(0, map, rDwfgPvJwavdOj.ttRoktfda, 1, "ex");
        map.put("px", 2);
        map.put("pix", 2);
        map.put("pixel", 2);
        k2.a.d0(10, map, "pt", 3, "bp");
        map.put("pica", 4);
        map.put(kcUYe.XcxylKDbt, 4);
        k2.a.h0(map, "mu", 5, 6, "cm");
        k2.a.d0(7, map, "mm", 8, "in");
        k2.a.d0(9, map, "sp", 11, "dd");
        map.put("cc", 12);
        int i11 = 23;
        int i12 = 24;
        int i13 = 22;
        f47746m = new x1[]{new v0.k(i11), new v00.a(i11), new v1.b(23), new v1.s(i11), new v7.m(i11), new uo.d(i12), new v.a(i12), new v0.k(i12), new v00.a(i12), new v1.b(22), new v1.s(i13), new v7.m(i13), new uo.d(i11), new v.a(i11)};
    }

    public y1(int i11) {
        this.f47747e = true;
        this.f47748f = i11;
    }

    public y1(float f10, float f11, int i11) {
        g(i11);
        this.f47751i = i11;
        this.f47752j = i11;
        this.k = i11;
        this.f47749g = f10;
        this.f47750h = f11;
    }
}
