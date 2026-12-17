package k2;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import uc.w3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25663a = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25664b = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25665c = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25666d = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25667e = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25668f = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f25669g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f25670h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public uc.f1 f25671i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public uc.f1 f25672j;
    public uc.f1 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public uc.f1 f25673l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public uc.f1 f25674m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f25675n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f25676o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public uc.f1 f25677p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public w0 f25678q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public uc.f1 f25679r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f25680s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public uc.f1 f25681t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f25682u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public HashMap f25683v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public HashSet f25684w;

    public x0() {
        int i11 = uc.f1.f41183c;
        w3 w3Var = w3.f41348e;
        this.f25671i = w3Var;
        this.f25672j = w3Var;
        this.k = w3Var;
        this.f25673l = w3Var;
        this.f25674m = w3Var;
        this.f25675n = Integer.MAX_VALUE;
        this.f25676o = Integer.MAX_VALUE;
        this.f25677p = w3Var;
        this.f25678q = w0.f25657a;
        this.f25679r = w3Var;
        this.f25680s = true;
        this.f25681t = w3Var;
        this.f25682u = 0;
        this.f25683v = new HashMap();
        this.f25684w = new HashSet();
    }

    public y0 a() {
        return new y0(this);
    }

    public x0 b(int i11) {
        Iterator it = this.f25683v.values().iterator();
        while (true) {
            while (it.hasNext()) {
                if (((v0) it.next()).f25655a.f25651c == i11) {
                    it.remove();
                }
            }
            return this;
        }
    }

    public final void c(y0 y0Var) {
        this.f25663a = y0Var.f25690a;
        this.f25664b = y0Var.f25691b;
        this.f25665c = y0Var.f25692c;
        this.f25666d = y0Var.f25693d;
        this.f25667e = y0Var.f25694e;
        this.f25668f = y0Var.f25695f;
        this.f25669g = y0Var.f25696g;
        this.f25670h = y0Var.f25697h;
        this.f25672j = y0Var.f25699j;
        this.f25671i = y0Var.f25698i;
        this.k = y0Var.k;
        this.f25673l = y0Var.f25700l;
        this.f25674m = y0Var.f25701m;
        this.f25675n = y0Var.f25702n;
        this.f25676o = y0Var.f25703o;
        this.f25677p = y0Var.f25704p;
        this.f25678q = y0Var.f25705q;
        this.f25679r = y0Var.f25706r;
        this.f25680s = y0Var.f25708t;
        this.f25681t = y0Var.f25707s;
        this.f25682u = y0Var.f25709u;
        this.f25684w = new HashSet(y0Var.f25711w);
        this.f25683v = new HashMap(y0Var.f25710v);
    }

    public x0 d() {
        this.f25682u = -3;
        return this;
    }

    public x0 e(v0 v0Var) {
        u0 u0Var = v0Var.f25655a;
        b(u0Var.f25651c);
        this.f25683v.put(u0Var, v0Var);
        return this;
    }

    public x0 f() {
        return g(new String[0]);
    }

    public x0 g(String... strArr) {
        uc.c1 c1VarK = uc.f1.k();
        for (String str : strArr) {
            str.getClass();
            c1VarK.d(n2.d0.L(str));
        }
        this.f25679r = c1VarK.g();
        this.f25680s = false;
        return this;
    }

    public x0 h() {
        this.f25680s = false;
        return this;
    }

    public x0 i(int i11, boolean z5) {
        if (z5) {
            this.f25684w.add(Integer.valueOf(i11));
            return this;
        }
        this.f25684w.remove(Integer.valueOf(i11));
        return this;
    }
}
