package fu;

import android.graphics.Matrix;
import android.graphics.RectF;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RectF f19436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Matrix f19437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Float f19439d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Float f19440e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public f1 f19441f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d50.c f19442g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f19443h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte f19444i;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final c a() {
        RectF rectF;
        Matrix matrix;
        int i11;
        f1 f1Var;
        d50.c cVar;
        if (this.f19444i == 1 && (rectF = this.f19436a) != null && (matrix = this.f19437b) != null && (i11 = this.f19438c) != 0 && (f1Var = this.f19441f) != null && (cVar = this.f19442g) != null) {
            return new c(rectF, matrix, i11, this.f19439d, this.f19440e, f1Var, cVar, this.f19443h);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f19436a == null) {
            sb2.append(" constraint");
        }
        if (this.f19437b == null) {
            sb2.append(" displayMatrix");
        }
        if (this.f19438c == 0) {
            sb2.append(" selectedControlPoint");
        }
        if (this.f19441f == null) {
            sb2.append(" referenceAspectRatios");
        }
        if (this.f19442g == null) {
            sb2.append(" referenceAspectRatiosGuidelinesGetter");
        }
        if ((1 & this.f19444i) == 0) {
            sb2.append(" shouldKeepAspectRatio");
        }
        throw new IllegalStateException(xt.c.f(sb2, "Missing required properties:"));
    }

    public final void b(boolean z5) {
        this.f19443h = z5;
        this.f19444i = (byte) (this.f19444i | 1);
    }
}
