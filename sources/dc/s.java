package dc;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class s extends x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f16822c;

    public s(u uVar) {
        this.f16822c = uVar;
    }

    @Override // dc.x
    public final void a(Matrix matrix, cc.a aVar, int i11, Canvas canvas) {
        u uVar = this.f16822c;
        float f10 = uVar.f16831f;
        float f11 = uVar.f16832g;
        RectF rectF = new RectF(uVar.f16827b, uVar.f16828c, uVar.f16829d, uVar.f16830e);
        Paint paint = aVar.f4191b;
        boolean z5 = f11 < 0.0f;
        Path path = aVar.f4196g;
        int[] iArr = cc.a.k;
        if (z5) {
            iArr[0] = 0;
            iArr[1] = aVar.f4195f;
            iArr[2] = aVar.f4194e;
            iArr[3] = aVar.f4193d;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f10, f11);
            path.close();
            float f12 = -i11;
            rectF.inset(f12, f12);
            iArr[0] = 0;
            iArr[1] = aVar.f4193d;
            iArr[2] = aVar.f4194e;
            iArr[3] = aVar.f4195f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0) {
            return;
        }
        float f13 = 1.0f - (i11 / fWidth);
        float[] fArr = cc.a.f4189l;
        fArr[1] = f13;
        fArr[2] = ((1.0f - f13) / 2.0f) + f13;
        paint.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, iArr, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z5) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, aVar.f4197h);
        }
        canvas.drawArc(rectF, f10, f11, true, paint);
        canvas.restore();
    }
}
