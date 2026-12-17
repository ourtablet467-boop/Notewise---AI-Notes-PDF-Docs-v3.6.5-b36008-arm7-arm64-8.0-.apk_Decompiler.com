package yb;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class w extends e {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f46179o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f46180p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f46181q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f46182r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Integer f46183s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f46184t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f46185u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f46186v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f46187w;

    @Override // yb.e
    public final boolean c() {
        return super.c() && e() == a();
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    @Override // yb.e
    public final void d() {
        super.d();
        if (this.f46182r < 0) {
            throw new IllegalArgumentException("Stop indicator size must be >= 0.");
        }
        if (this.f46179o == 0) {
            if (a() > 0 || (this.f46187w && e() > 0)) {
                if (this.f46057i == 0) {
                    throw new IllegalArgumentException("Rounded corners without gap are not supported in contiguous indeterminate animation.");
                }
            }
            if (this.f46053e.length < 3) {
                throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
            }
        }
    }

    public final int e() {
        if (this.f46187w) {
            return this.f46186v ? (int) (this.f46049a * this.f46185u) : this.f46184t;
        }
        return a();
    }
}
