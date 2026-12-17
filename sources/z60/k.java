package z60;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends n {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final char f47572f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f47573g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f47574h;

    public k(boolean z5, String str, char c8) {
        this.f47572f = c8;
        this.f47573g = str;
        this.f47574h = z5;
    }

    @Override // z60.d
    public final h d(a2 a2Var) {
        String str;
        if (this.f47573g == null && (str = a2Var.f47441g) != null) {
            this.f47573g = str;
        }
        boolean z5 = a2Var.f47442h;
        l lVar = new l(h(a2Var.f47438d, a2Var.f47437c, z5));
        return (z5 && Character.isLowerCase(this.f47572f)) ? new t1(lVar, 0.800000011920929d, 0.800000011920929d) : lVar;
    }

    @Override // z60.n
    public final m g(b2 b2Var) {
        j jVarH = h(b2Var, 0, false);
        char c8 = jVarH.f47563a;
        int i11 = jVarH.f47566d;
        return new m(i11, i11, c8);
    }

    public final j h(b2 b2Var, int i11, boolean z5) {
        char upperCase = this.f47572f;
        if (z5 && Character.isLowerCase(upperCase)) {
            upperCase = Character.toUpperCase(upperCase);
        }
        String str = this.f47573g;
        return str == null ? ((r) b2Var).g(upperCase, i11) : ((r) b2Var).e(str, i11, upperCase);
    }

    public final String toString() {
        return "CharAtom: '" + this.f47572f + "'";
    }
}
