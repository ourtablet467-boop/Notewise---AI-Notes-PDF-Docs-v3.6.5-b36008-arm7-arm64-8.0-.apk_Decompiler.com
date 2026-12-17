package i3;

import android.content.Context;
import android.graphics.PointF;
import android.opengl.Matrix;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f22991d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final GestureDetector f22993f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PointF f22989b = new PointF();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PointF f22990c = new PointF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f22992e = 25.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile float f22994g = 3.1415927f;

    public l(Context context, j jVar) {
        this.f22991d = jVar;
        this.f22993f = new GestureDetector(context, this);
    }

    @Override // i3.c
    public final void a(float f10, float[] fArr) {
        this.f22994g = -f10;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        this.f22989b.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        float x8 = (motionEvent2.getX() - this.f22989b.x) / this.f22992e;
        float y7 = motionEvent2.getY();
        PointF pointF = this.f22989b;
        float f12 = (y7 - pointF.y) / this.f22992e;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d11 = this.f22994g;
        float fCos = (float) Math.cos(d11);
        float fSin = (float) Math.sin(d11);
        PointF pointF2 = this.f22990c;
        pointF2.x -= (fCos * x8) - (fSin * f12);
        float f13 = (fCos * f12) + (fSin * x8) + pointF2.y;
        pointF2.y = f13;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f13));
        j jVar = this.f22991d;
        PointF pointF3 = this.f22990c;
        synchronized (jVar) {
            float f14 = pointF3.y;
            jVar.f22974h = f14;
            Matrix.setRotateM(jVar.f22972f, 0, -f14, (float) Math.cos(jVar.f22975i), (float) Math.sin(jVar.f22975i), 0.0f);
            Matrix.setRotateM(jVar.f22973g, 0, -pointF3.x, 0.0f, 1.0f, 0.0f);
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return this.f22991d.f22977l.performClick();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f22993f.onTouchEvent(motionEvent);
    }
}
