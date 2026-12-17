package mu;

import android.graphics.Matrix;
import cy.d2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d2 f29406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f29407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f29408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile transient Matrix f29409d;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public a(d2 d2Var, float f10, float f11) {
        if (d2Var == null) {
            throw new NullPointerException("Null direction");
        }
        this.f29406a = d2Var;
        this.f29407b = f10;
        this.f29408c = f11;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003e A[Catch: all -> 0x005a, TryCatch #0 {all -> 0x005a, blocks: (B:6:0x0008, B:8:0x000e, B:17:0x0043, B:26:0x005d, B:20:0x004d, B:21:0x0058, B:15:0x0038, B:16:0x003e), top: B:34:0x0008 }] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // mu.e
    public final Matrix a() {
        if (this.f29409d == null) {
            synchronized (this) {
                try {
                    if (this.f29409d == null) {
                        Matrix matrix = new Matrix();
                        float f10 = this.f29408c;
                        float f11 = this.f29407b;
                        int iOrdinal = this.f29406a.ordinal();
                        if (iOrdinal == 0) {
                            matrix.setScale(1.0f, -1.0f, f11, f10);
                        } else if (iOrdinal == 1) {
                            matrix.setScale(-1.0f, 1.0f, f11, f10);
                        } else if (iOrdinal == 2) {
                            matrix.setScale(1.0f, -1.0f, f11, f10);
                        }
                        this.f29409d = matrix;
                        if (this.f29409d == null) {
                            throw new NullPointerException("matrix() cannot return null");
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f29409d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f29406a.equals(aVar.f29406a) && Float.floatToIntBits(this.f29407b) == Float.floatToIntBits(aVar.f29407b) && Float.floatToIntBits(this.f29408c) == Float.floatToIntBits(aVar.f29408c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f29406a.hashCode() ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f29407b)) * 1000003) ^ Float.floatToIntBits(this.f29408c);
    }

    public final String toString() {
        return "SketchBlockFlipInfo{direction=" + this.f29406a + ", pivotX=" + this.f29407b + ", pivotY=" + this.f29408c + "}";
    }
}
