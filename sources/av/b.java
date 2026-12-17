package av;

import android.graphics.Canvas;
import android.graphics.Paint;
import cy.a7;
import cy.u7;
import na.wd;
import pu.v;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f1657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f1658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f1659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f1660d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1661e;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public b(u7 u7Var, float f10, float f11) {
        if (!u7Var.v().equals(a7.POINTER_MODE_DOT)) {
            throw new IllegalArgumentException("Invalid pointer mode, dot mode expected");
        }
        int iIntValue = ((Integer) v.f35800b.clamp(Integer.valueOf(u7Var.t()))).intValue() * 4;
        int i11 = iIntValue + 10;
        this.f1660d = f10;
        this.f1661e = f11;
        this.f1657a = v.e(wd.v(u7Var.q()), i11, iIntValue + 14);
        this.f1658b = v.b(wd.v(u7Var.q()), i11);
        this.f1659c = v.c(iIntValue + 2);
    }

    @Override // av.e
    public final void a(Canvas canvas) {
        float f10 = this.f1660d;
        float f11 = this.f1661e;
        canvas.drawPoint(f10, f11, this.f1657a);
        canvas.drawPoint(f10, f11, this.f1658b);
        canvas.drawPoint(f10, f11, this.f1659c);
    }

    @Override // av.e
    public final void b(float[] fArr, float[] fArr2, double d11) {
        if (fArr.length > 0 && fArr2.length > 0) {
            this.f1660d = fArr[fArr.length - 1];
            this.f1661e = fArr2[fArr2.length - 1];
        }
    }
}
