package jc;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g extends dc.j {
    public static final /* synthetic */ int J = 0;
    public f I;

    public final void C(float f10, float f11, float f12, float f13) {
        RectF rectF = this.I.f24994s;
        if (f10 == rectF.left && f11 == rectF.top && f12 == rectF.right && f13 == rectF.bottom) {
            return;
        }
        rectF.set(f10, f11, f12, f13);
        invalidateSelf();
    }

    @Override // dc.j
    public final void g(Canvas canvas) {
        if (this.I.f24994s.isEmpty()) {
            super.g(canvas);
            return;
        }
        canvas.save();
        canvas.clipOutRect(this.I.f24994s);
        super.g(canvas);
        canvas.restore();
    }

    @Override // dc.j, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.I = new f(this.I);
        return this;
    }
}
