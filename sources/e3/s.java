package e3;

import java.util.Objects;
import k2.a1;
import r2.d1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d1[] f17700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p[] f17701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a1 f17702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f17703e;

    public s(d1[] d1VarArr, p[] pVarArr, a1 a1Var, Object obj) {
        tc.b.e(d1VarArr.length == pVarArr.length);
        this.f17700b = d1VarArr;
        this.f17701c = (p[]) pVarArr.clone();
        this.f17702d = a1Var;
        this.f17703e = obj;
        this.f17699a = d1VarArr.length;
    }

    public final boolean a(s sVar, int i11) {
        if (sVar == null) {
            return false;
        }
        return Objects.equals(this.f17700b[i11], sVar.f17700b[i11]) && Objects.equals(this.f17701c[i11], sVar.f17701c[i11]);
    }

    public final boolean b(int i11) {
        return this.f17700b[i11] != null;
    }
}
