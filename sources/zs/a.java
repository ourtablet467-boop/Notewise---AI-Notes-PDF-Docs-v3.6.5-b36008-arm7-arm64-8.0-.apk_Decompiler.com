package zs;

import android.graphics.Matrix;
import android.graphics.RectF;
import cy.w3;
import na.td;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w3 f48053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile transient RectF f48054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile transient Matrix f48055c;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public a(w3 w3Var) {
        if (w3Var == null) {
            throw new NullPointerException("Null pageInfo");
        }
        this.f48053a = w3Var;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // zs.b
    public final RectF b() {
        if (this.f48054b == null) {
            synchronized (this) {
                try {
                    if (this.f48054b == null) {
                        this.f48054b = new RectF(0.0f, 0.0f, a().getWidth(), a().getHeight());
                        if (this.f48054b == null) {
                            throw new NullPointerException("entireDisplayPageRect() cannot return null");
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f48054b;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // zs.b
    public final Matrix c() {
        if (this.f48055c == null) {
            synchronized (this) {
                try {
                    if (this.f48055c == null) {
                        w3 w3Var = this.f48053a;
                        Matrix matrixD = td.d(w3Var.A(), w3Var.G());
                        Matrix matrix = new Matrix();
                        if (!matrixD.invert(matrix)) {
                            matrix = new Matrix();
                        }
                        this.f48055c = matrix;
                        if (this.f48055c == null) {
                            throw new NullPointerException("invertedPageRotationMatrix() cannot return null");
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f48055c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        return this.f48053a.equals(((a) ((b) obj)).f48053a);
    }

    public final int hashCode() {
        return this.f48053a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "NoteSinglePageViewData{pageInfo=" + this.f48053a + "}";
    }
}
