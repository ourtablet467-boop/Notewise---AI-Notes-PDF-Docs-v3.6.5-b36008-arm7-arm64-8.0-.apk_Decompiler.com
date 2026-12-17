package k2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e1 f25491d = new e1(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f25494c;

    static {
        n2.d0.F(0);
        n2.d0.F(1);
        n2.d0.F(3);
    }

    public e1(int i11, int i12) {
        this(i11, 1.0f, i12);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e1) {
            e1 e1Var = (e1) obj;
            if (this.f25492a == e1Var.f25492a && this.f25493b == e1Var.f25493b && this.f25494c == e1Var.f25494c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f25494c) + ((((217 + this.f25492a) * 31) + this.f25493b) * 31);
    }

    public e1(int i11, float f10, int i12) {
        this.f25492a = i11;
        this.f25493b = i12;
        this.f25494c = f10;
    }
}
