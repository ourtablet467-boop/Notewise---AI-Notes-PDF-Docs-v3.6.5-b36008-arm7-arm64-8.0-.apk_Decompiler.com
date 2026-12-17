package my;

import android.content.res.Resources;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import cy.i9;
import pu.b0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i9 f29490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f29491b = b0.h(1.0f, Paint.Style.FILL);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BitmapShader f29492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f29493d;

    public c(int i11, i9 i9Var) {
        this.f29490a = i9Var;
        this.f29493d = i11;
        a();
    }

    public final void a() {
        float f10;
        int iWidth = getBounds().width();
        int iHeight = getBounds().height();
        if (getBounds().isEmpty()) {
            f10 = 1.0f;
        } else {
            f10 = getCallback() instanceof View ? ((View) getCallback()).getResources().getDisplayMetrics().density : Resources.getSystem().getDisplayMetrics().density;
        }
        float f11 = f10 * 0.104166664f;
        float f12 = 64.0f * f11;
        this.f29492c = b0.o(this.f29490a, (iWidth % f12) / 2.0f, (iHeight % f12) / 2.0f, f11);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int iWidth = getBounds().width();
        int iHeight = getBounds().height();
        int i11 = this.f29493d;
        Paint paint = this.f29491b;
        paint.setColor(i11);
        paint.setShader(null);
        float f10 = iWidth;
        float f11 = iHeight;
        canvas.drawRect(0.0f, 0.0f, f10, f11, paint);
        paint.setShader(this.f29492c);
        canvas.drawRect(0.0f, 0.0f, f10, f11, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        a();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i11) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
