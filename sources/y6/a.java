package y6;

import android.graphics.PointF;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PointF f45970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PointF f45971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PointF f45972c;

    public a() {
        this.f45970a = new PointF();
        this.f45971b = new PointF();
        this.f45972c = new PointF();
    }

    public final String toString() {
        PointF pointF = this.f45972c;
        Float fValueOf = Float.valueOf(pointF.x);
        Float fValueOf2 = Float.valueOf(pointF.y);
        PointF pointF2 = this.f45970a;
        Float fValueOf3 = Float.valueOf(pointF2.x);
        Float fValueOf4 = Float.valueOf(pointF2.y);
        PointF pointF3 = this.f45971b;
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", fValueOf, fValueOf2, fValueOf3, fValueOf4, Float.valueOf(pointF3.x), Float.valueOf(pointF3.y));
    }

    public a(PointF pointF, PointF pointF2, PointF pointF3) {
        this.f45970a = pointF;
        this.f45971b = pointF2;
        this.f45972c = pointF3;
    }
}
