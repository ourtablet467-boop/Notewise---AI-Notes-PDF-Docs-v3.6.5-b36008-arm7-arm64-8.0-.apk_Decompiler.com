package mu;

import android.graphics.Matrix;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f29414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f29415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f29416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile transient Matrix f29417d;

    public d(float f10, float f11, float f12) {
        this.f29414a = f10;
        this.f29415b = f11;
        this.f29416c = f12;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // mu.e
    public final Matrix a() {
        if (this.f29417d == null) {
            synchronized (this) {
                try {
                    if (this.f29417d == null) {
                        Matrix matrix = new Matrix();
                        matrix.setRotate(this.f29414a, this.f29415b, this.f29416c);
                        this.f29417d = matrix;
                        if (this.f29417d == null) {
                            throw new NullPointerException("matrix() cannot return null");
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f29417d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (Float.floatToIntBits(this.f29414a) == Float.floatToIntBits(dVar.f29414a) && Float.floatToIntBits(this.f29415b) == Float.floatToIntBits(dVar.f29415b) && Float.floatToIntBits(this.f29416c) == Float.floatToIntBits(dVar.f29416c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Float.floatToIntBits(this.f29414a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f29415b)) * 1000003) ^ Float.floatToIntBits(this.f29416c);
    }

    public final String toString() {
        return "SketchBlockRotateInfo{degreeCW=" + this.f29414a + ", px=" + this.f29415b + ", py=" + this.f29416c + "}";
    }
}
