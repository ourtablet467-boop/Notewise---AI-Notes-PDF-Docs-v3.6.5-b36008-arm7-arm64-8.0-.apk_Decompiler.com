package li;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends View {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bitmap f27721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f27722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f27723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Matrix f27724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f27725f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ViewGroup f27726g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f27727h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f27728i;

    public d(Context context, View view) {
        super(context);
        this.f27728i = 0;
        this.f27721b = null;
        this.f27725f = 1.0f;
        this.f27724e = new Matrix();
        this.f27727h = view;
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            this.f27726g = (ViewGroup) parent;
            view.post(new h3.b(this, 21));
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f27721b == null) {
            return;
        }
        Matrix matrix = this.f27724e;
        matrix.reset();
        matrix.postRotate(this.f27728i);
        float f10 = this.f27725f;
        matrix.postScale(f10, f10);
        Bitmap bitmap = this.f27721b;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), this.f27721b.getHeight(), matrix, true);
        matrix.reset();
        matrix.postTranslate(this.f27722c - (bitmapCreateBitmap.getWidth() / 2), this.f27723d - (bitmapCreateBitmap.getHeight() / 2));
        canvas.drawBitmap(bitmapCreateBitmap, matrix, null);
        bitmapCreateBitmap.recycle();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        if (this.f27721b == null) {
            return super.onHoverEvent(motionEvent);
        }
        if (motionEvent.getToolType(0) == 2) {
            if (motionEvent.getAction() == 10) {
                this.f27721b.eraseColor(0);
            } else {
                this.f27722c = motionEvent.getX();
                this.f27723d = motionEvent.getY();
                this.f27721b.eraseColor(Color.parseColor("#FF0000"));
            }
            invalidate();
        }
        return super.onHoverEvent(motionEvent);
    }

    public void setHoverBrush(Bitmap bitmap) {
        Bitmap bitmap2 = this.f27721b;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.f27721b = null;
        }
        this.f27721b = Bitmap.createBitmap(bitmap);
    }
}
