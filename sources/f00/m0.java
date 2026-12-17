package f00;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class m0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f18841b = new a("internal:health-checking-config");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f18842c = new i(5);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f18843d = new a("internal:has-health-check-producer-listener");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f18844e = new a("io.grpc.IS_PETIOLE_POLICY");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18845a;

    public k1 a(j0 j0Var) {
        List list = j0Var.f18789a;
        if (!list.isEmpty() || b()) {
            int i11 = this.f18845a;
            this.f18845a = i11 + 1;
            if (i11 == 0) {
                d(j0Var);
            }
            this.f18845a = 0;
            return k1.f18814e;
        }
        k1 k1VarG = k1.f18822n.g("NameResolver returned no usable address. addrs=" + list + ", attrs=" + j0Var.f18790b);
        c(k1VarG);
        return k1VarG;
    }

    public boolean b() {
        return false;
    }

    public abstract void c(k1 k1Var);

    public void d(j0 j0Var) {
        int i11 = this.f18845a;
        this.f18845a = i11 + 1;
        if (i11 == 0) {
            a(j0Var);
        }
        this.f18845a = 0;
    }

    public abstract void f();

    public void e() {
    }
}
