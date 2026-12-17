package mu;

import android.graphics.Matrix;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f29410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f29411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile transient Matrix f29412c;

    public b(float f10, float f11) {
        this.f29410a = f10;
        this.f29411b = f11;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // mu.e
    public final Matrix a() {
        if (this.f29412c == null) {
            synchronized (this) {
                try {
                    if (this.f29412c == null) {
                        Matrix matrix = new Matrix();
                        matrix.setTranslate(this.f29410a, this.f29411b);
                        this.f29412c = matrix;
                        if (this.f29412c == null) {
                            throw new NullPointerException("matrix() cannot return null");
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f29412c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (Float.floatToIntBits(this.f29410a) == Float.floatToIntBits(bVar.f29410a) && Float.floatToIntBits(this.f29411b) == Float.floatToIntBits(bVar.f29411b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Float.floatToIntBits(this.f29410a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f29411b);
    }

    public final String toString() {
        return "SketchBlockMoveInfo{dx=" + this.f29410a + ", dy=" + this.f29411b + "}";
    }
}
