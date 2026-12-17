package b3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m1 f2236d = new m1(new k2.u0[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final uc.f1 f2238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2239c;

    static {
        n2.d0.F(0);
    }

    public m1(k2.u0... u0VarArr) {
        uc.f1 f1VarO = uc.f1.o(u0VarArr);
        this.f2238b = f1VarO;
        this.f2237a = u0VarArr.length;
        int i11 = 0;
        while (i11 < f1VarO.size()) {
            int i12 = i11 + 1;
            for (int i13 = i12; i13 < f1VarO.size(); i13++) {
                if (((k2.u0) f1VarO.get(i11)).equals(f1VarO.get(i13))) {
                    n2.a.h("", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i11 = i12;
        }
    }

    public final k2.u0 a(int i11) {
        return (k2.u0) this.f2238b.get(i11);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m1.class == obj.getClass()) {
            m1 m1Var = (m1) obj;
            if (this.f2237a == m1Var.f2237a && this.f2238b.equals(m1Var.f2238b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f2239c == 0) {
            this.f2239c = this.f2238b.hashCode();
        }
        return this.f2239c;
    }

    public final String toString() {
        return this.f2238b.toString();
    }
}
