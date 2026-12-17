package be;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class n0 extends u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f2915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f2916e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f2917f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2918g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f2919h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f2920i;

    public n0(int i11, String str, int i12, long j11, long j12, boolean z5, int i13, String str2, String str3) {
        this.f2912a = i11;
        this.f2913b = str;
        this.f2914c = i12;
        this.f2915d = j11;
        this.f2916e = j12;
        this.f2917f = z5;
        this.f2918g = i13;
        this.f2919h = str2;
        this.f2920i = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u1) {
            n0 n0Var = (n0) ((u1) obj);
            if (this.f2912a == n0Var.f2912a && this.f2913b.equals(n0Var.f2913b) && this.f2914c == n0Var.f2914c && this.f2915d == n0Var.f2915d && this.f2916e == n0Var.f2916e && this.f2917f == n0Var.f2917f && this.f2918g == n0Var.f2918g && this.f2919h.equals(n0Var.f2919h) && this.f2920i.equals(n0Var.f2920i)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((this.f2912a ^ 1000003) * 1000003) ^ this.f2913b.hashCode()) * 1000003) ^ this.f2914c) * 1000003;
        long j11 = this.f2915d;
        int i11 = (iHashCode ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f2916e;
        return ((((((((i11 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003) ^ (this.f2917f ? 1231 : 1237)) * 1000003) ^ this.f2918g) * 1000003) ^ this.f2919h.hashCode()) * 1000003) ^ this.f2920i.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Device{arch=");
        sb2.append(this.f2912a);
        sb2.append(", model=");
        sb2.append(this.f2913b);
        sb2.append(", cores=");
        sb2.append(this.f2914c);
        sb2.append(", ram=");
        sb2.append(this.f2915d);
        sb2.append(", diskSpace=");
        sb2.append(this.f2916e);
        sb2.append(", simulator=");
        sb2.append(this.f2917f);
        sb2.append(", state=");
        sb2.append(this.f2918g);
        sb2.append(", manufacturer=");
        sb2.append(this.f2919h);
        sb2.append(", modelClass=");
        return a2.b.k(sb2, this.f2920i, "}");
    }
}
