package k8;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class r0 implements Cloneable {
    public a1 A;
    public Float B;
    public a1 C;
    public Float D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int X;
    public int Y;
    public int Z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f26057b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a1 f26058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Float f26059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a1 f26060e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Float f26061f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d0 f26062g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Float f26063h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d0[] f26064i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d0 f26065j;
    public Float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public u f26066l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f26067l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f26068m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public d0 f26069n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Integer f26070o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Boolean f26071p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public pf.p f26072q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f26073r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f26074s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f26075t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Boolean f26076u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Boolean f26077v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public a1 f26078w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Float f26079x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f26080y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f26081z;

    public static r0 a() {
        r0 r0Var = new r0();
        r0Var.f26057b = -1L;
        u uVar = u.f26100c;
        r0Var.f26058c = uVar;
        r0Var.E = 1;
        Float fValueOf = Float.valueOf(1.0f);
        r0Var.f26059d = fValueOf;
        r0Var.f26060e = null;
        r0Var.f26061f = fValueOf;
        r0Var.f26062g = new d0(1.0f);
        r0Var.F = 1;
        r0Var.G = 1;
        r0Var.f26063h = Float.valueOf(4.0f);
        r0Var.f26064i = null;
        r0Var.f26065j = new d0(0.0f);
        r0Var.k = fValueOf;
        r0Var.f26066l = uVar;
        r0Var.f26068m = null;
        r0Var.f26069n = new d0(7, 12.0f);
        r0Var.f26070o = 400;
        r0Var.H = 1;
        r0Var.I = 1;
        r0Var.J = 1;
        r0Var.X = 1;
        Boolean bool = Boolean.TRUE;
        r0Var.f26071p = bool;
        r0Var.f26072q = null;
        r0Var.f26073r = null;
        r0Var.f26074s = null;
        r0Var.f26075t = null;
        r0Var.f26076u = bool;
        r0Var.f26077v = bool;
        r0Var.f26078w = uVar;
        r0Var.f26079x = fValueOf;
        r0Var.f26080y = null;
        r0Var.Y = 1;
        r0Var.f26081z = null;
        r0Var.A = null;
        r0Var.B = fValueOf;
        r0Var.C = null;
        r0Var.D = fValueOf;
        r0Var.Z = 1;
        r0Var.f26067l0 = 1;
        return r0Var;
    }

    public final Object clone() {
        r0 r0Var = (r0) super.clone();
        d0[] d0VarArr = this.f26064i;
        if (d0VarArr != null) {
            r0Var.f26064i = (d0[]) d0VarArr.clone();
        }
        return r0Var;
    }
}
