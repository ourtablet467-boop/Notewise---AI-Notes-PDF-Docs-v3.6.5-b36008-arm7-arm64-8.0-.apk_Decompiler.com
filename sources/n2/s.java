package n2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s f29713c = new s(-1, -1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29715b;

    static {
        new s(0, 0);
        d0.F(0);
        d0.F(1);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0015  */
    public s(int i11, int i12) {
        boolean z5;
        if (i11 != -1 && i11 < 0) {
            z5 = false;
        } else if (i12 == -1 || i12 >= 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        tc.b.e(z5);
        this.f29714a = i11;
        this.f29715b = i12;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof s) {
            s sVar = (s) obj;
            if (this.f29714a == sVar.f29714a && this.f29715b == sVar.f29715b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i11 = this.f29714a;
        return ((i11 >>> 16) | (i11 << 16)) ^ this.f29715b;
    }

    public final String toString() {
        return this.f29714a + "x" + this.f29715b;
    }
}
