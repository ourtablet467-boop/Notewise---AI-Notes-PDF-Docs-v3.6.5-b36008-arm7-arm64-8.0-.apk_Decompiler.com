package eh;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f18117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f18118b;

    public f(float f10, float f11) {
        this.f18117a = f10;
        this.f18118b = f11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (Float.floatToIntBits(this.f18117a) == Float.floatToIntBits(fVar.f18117a) && Float.floatToIntBits(this.f18118b) == Float.floatToIntBits(fVar.f18118b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((Float.floatToIntBits(this.f18117a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f18118b)) * 1000003;
    }

    public final String toString() {
        return "Point{x=" + this.f18117a + ", y=" + this.f18118b + ", timestamp=null}";
    }
}
