package g5;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g implements n0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n0 f20023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f20024c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f20025d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f20026e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f20027f = null;

    public g(n0 n0Var) {
        this.f20023b = n0Var;
    }

    public final void a() {
        int i11 = this.f20024c;
        if (i11 == 0) {
            return;
        }
        n0 n0Var = this.f20023b;
        if (i11 == 1) {
            n0Var.g(this.f20025d, this.f20026e);
        } else if (i11 == 2) {
            n0Var.k(this.f20025d, this.f20026e);
        } else if (i11 == 3) {
            n0Var.q(this.f20025d, this.f20026e, this.f20027f);
        }
        this.f20027f = null;
        this.f20024c = 0;
    }

    @Override // g5.n0
    public final void d(int i11, int i12) {
        a();
        this.f20023b.d(i11, i12);
    }

    @Override // g5.n0
    public final void g(int i11, int i12) {
        int i13;
        if (this.f20024c == 1 && i11 >= (i13 = this.f20025d)) {
            int i14 = this.f20026e;
            if (i11 <= i13 + i14) {
                this.f20026e = i14 + i12;
                this.f20025d = Math.min(i11, i13);
                return;
            }
        }
        a();
        this.f20025d = i11;
        this.f20026e = i12;
        this.f20024c = 1;
    }

    @Override // g5.n0
    public final void k(int i11, int i12) {
        int i13;
        if (this.f20024c == 2 && (i13 = this.f20025d) >= i11 && i13 <= i11 + i12) {
            this.f20026e += i12;
            this.f20025d = i11;
        } else {
            a();
            this.f20025d = i11;
            this.f20026e = i12;
            this.f20024c = 2;
        }
    }

    @Override // g5.n0
    public final void q(int i11, int i12, Object obj) {
        int i13;
        int i14;
        int i15;
        if (this.f20024c == 3 && i11 <= (i14 = this.f20026e + (i13 = this.f20025d)) && (i15 = i11 + i12) >= i13 && this.f20027f == obj) {
            this.f20025d = Math.min(i11, i13);
            this.f20026e = Math.max(i14, i15) - this.f20025d;
            return;
        }
        a();
        this.f20025d = i11;
        this.f20026e = i12;
        this.f20027f = obj;
        this.f20024c = 3;
    }
}
