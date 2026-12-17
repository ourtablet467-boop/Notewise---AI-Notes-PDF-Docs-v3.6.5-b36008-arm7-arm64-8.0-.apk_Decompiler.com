package yn;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i1 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f46582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t2 f46583c;

    public /* synthetic */ i1(t2 t2Var, int i11) {
        this.f46582b = i11;
        this.f46583c = t2Var;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f46582b) {
            case 0:
                t2 t2Var = this.f46583c;
                io.realm.s1 s1Var = t2Var.f46820z;
                if (s1Var != null) {
                    s1Var.f();
                }
                t2Var.f46820z = null;
                break;
            case 1:
                t2 t2Var2 = this.f46583c;
                io.realm.s1 s1Var2 = t2Var2.B;
                if (s1Var2 != null) {
                    s1Var2.f();
                }
                t2Var2.B = null;
                break;
            case 2:
                t2 t2Var3 = this.f46583c;
                HashMap map = t2Var3.f46812r;
                map.values().forEach(new qx.y(14, (byte) 0));
                HashMap map2 = t2Var3.f46813s;
                map2.values().forEach(new qx.y(15, (byte) 0));
                HashMap map3 = t2Var3.f46810p;
                map3.values().forEach(new qx.y(16, (byte) 0));
                map.clear();
                map2.clear();
                map3.clear();
                t2Var3.f46811q.clear();
                break;
            case 3:
                t2 t2Var4 = this.f46583c;
                io.realm.s1 s1Var3 = t2Var4.f46818x;
                if (s1Var3 != null) {
                    s1Var3.f();
                }
                t2Var4.f46818x = null;
                break;
            case 4:
                t2 t2Var5 = this.f46583c;
                io.realm.s1 s1Var4 = t2Var5.D;
                if (s1Var4 != null) {
                    s1Var4.f();
                }
                t2Var5.D = null;
                break;
            case 5:
                t2 t2Var6 = this.f46583c;
                io.realm.s1 s1Var5 = t2Var6.f46819y;
                if (s1Var5 != null) {
                    s1Var5.f();
                }
                t2Var6.f46819y = null;
                break;
            case 6:
                t2 t2Var7 = this.f46583c;
                io.realm.s1 s1Var6 = t2Var7.E;
                if (s1Var6 != null) {
                    s1Var6.f();
                }
                t2Var7.E = null;
                break;
            case 7:
                t2 t2Var8 = this.f46583c;
                io.realm.s1 s1Var7 = t2Var8.f46817w;
                if (s1Var7 != null) {
                    s1Var7.f();
                }
                t2Var8.f46817w = null;
                break;
            case 8:
                t2 t2Var9 = this.f46583c;
                io.realm.s1 s1Var8 = t2Var9.f46816v;
                if (s1Var8 != null) {
                    s1Var8.f();
                }
                t2Var9.f46816v = null;
                break;
            case 9:
                t2 t2Var10 = this.f46583c;
                io.realm.s1 s1Var9 = t2Var10.A;
                if (s1Var9 != null) {
                    s1Var9.f();
                }
                t2Var10.A = null;
                break;
            default:
                t2 t2Var11 = this.f46583c;
                io.realm.s1 s1Var10 = t2Var11.C;
                if (s1Var10 != null) {
                    s1Var10.f();
                }
                t2Var11.C = null;
                break;
        }
    }
}
