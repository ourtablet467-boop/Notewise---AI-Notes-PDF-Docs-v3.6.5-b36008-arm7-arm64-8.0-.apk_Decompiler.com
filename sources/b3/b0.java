package b3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f2106d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2107e;

    public b0(Object obj) {
        this(-1L, obj);
    }

    public final b0 a(Object obj) {
        if (this.f2103a.equals(obj)) {
            return this;
        }
        return new b0(obj, this.f2104b, this.f2105c, this.f2106d, this.f2107e);
    }

    public final boolean b() {
        return this.f2104b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f2103a.equals(b0Var.f2103a) && this.f2104b == b0Var.f2104b && this.f2105c == b0Var.f2105c && this.f2106d == b0Var.f2106d && this.f2107e == b0Var.f2107e;
    }

    public final int hashCode() {
        return ((((((((this.f2103a.hashCode() + 527) * 31) + this.f2104b) * 31) + this.f2105c) * 31) + ((int) this.f2106d)) * 31) + this.f2107e;
    }

    public b0(long j11, Object obj) {
        this(obj, -1, -1, j11, -1);
    }

    public b0(Object obj, long j11, int i11) {
        this(obj, -1, -1, j11, i11);
    }

    public b0(Object obj, int i11, int i12, long j11, int i13) {
        this.f2103a = obj;
        this.f2104b = i11;
        this.f2105c = i12;
        this.f2106d = j11;
        this.f2107e = i13;
    }
}
