package av;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import cy.a7;
import cy.u7;
import na.wd;
import pu.v;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f1654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f1655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f1656c;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public a(u7 u7Var, float f10, float f11) {
        if (!u7Var.v().equals(a7.POINTER_MODE_DELAY)) {
            throw new IllegalArgumentException("Invalid pointer mode, delay mode expected");
        }
        Path path = new Path();
        this.f1654a = path;
        path.moveTo(f10, f11);
        this.f1655b = v.d(wd.v(u7Var.q()));
        this.f1656c = v.a(wd.v(u7Var.q()));
    }

    @Override // av.e
    public final void a(Canvas canvas) {
        Path path = this.f1654a;
        canvas.drawPath(path, this.f1655b);
        canvas.drawPath(path, this.f1656c);
        canvas.drawPath(path, v.f35801c);
    }

    @Override // av.e
    public final void b(float[] fArr, float[] fArr2, double d11) {
        for (int i11 = 0; i11 < Math.min(fArr.length, fArr2.length); i11++) {
            this.f1654a.lineTo(fArr[i11], fArr2[i11]);
        }
    }
}
