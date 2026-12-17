package dc;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class t extends x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v f16823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f16824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f16825e;

    public t(v vVar, float f10, float f11) {
        this.f16823c = vVar;
        this.f16824d = f10;
        this.f16825e = f11;
    }

    @Override // dc.x
    public final void a(Matrix matrix, cc.a aVar, int i11, Canvas canvas) {
        v vVar = this.f16823c;
        float f10 = vVar.f16834c;
        float f11 = this.f16825e;
        float f12 = vVar.f16833b;
        float f13 = this.f16824d;
        RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f10 - f11, f12 - f13), 0.0f);
        Matrix matrix2 = this.f16837a;
        matrix2.set(matrix);
        matrix2.preTranslate(f13, f11);
        matrix2.preRotate(b());
        aVar.getClass();
        rectF.bottom += i11;
        rectF.offset(0.0f, -i11);
        int i12 = aVar.f4195f;
        int[] iArr = cc.a.f4187i;
        iArr[0] = i12;
        iArr[1] = aVar.f4194e;
        iArr[2] = aVar.f4193d;
        Paint paint = aVar.f4192c;
        float f14 = rectF.left;
        paint.setShader(new LinearGradient(f14, rectF.top, f14, rectF.bottom, iArr, cc.a.f4188j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawRect(rectF, paint);
        canvas.restore();
    }

    public final float b() {
        v vVar = this.f16823c;
        return (float) Math.toDegrees(Math.atan((vVar.f16834c - this.f16825e) / (vVar.f16833b - this.f16824d)));
    }
}
