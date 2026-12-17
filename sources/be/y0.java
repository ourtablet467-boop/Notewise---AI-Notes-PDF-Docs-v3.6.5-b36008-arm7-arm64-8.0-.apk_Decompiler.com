package be;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class y0 extends b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3023d;

    public y0(String str, int i11, int i12, boolean z5) {
        this.f3020a = str;
        this.f3021b = i11;
        this.f3022c = i12;
        this.f3023d = z5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b2) {
            y0 y0Var = (y0) ((b2) obj);
            if (this.f3020a.equals(y0Var.f3020a) && this.f3021b == y0Var.f3021b && this.f3022c == y0Var.f3022c && this.f3023d == y0Var.f3023d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f3020a.hashCode() ^ 1000003) * 1000003) ^ this.f3021b) * 1000003) ^ this.f3022c) * 1000003) ^ (this.f3023d ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProcessDetails{processName=");
        sb2.append(this.f3020a);
        sb2.append(", pid=");
        sb2.append(this.f3021b);
        sb2.append(", importance=");
        sb2.append(this.f3022c);
        sb2.append(", defaultProcess=");
        return df.f.n(sb2, this.f3023d, "}");
    }
}
