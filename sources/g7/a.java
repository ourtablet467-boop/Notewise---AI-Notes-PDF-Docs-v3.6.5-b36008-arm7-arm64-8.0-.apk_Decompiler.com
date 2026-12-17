package g7;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import t6.h;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f20371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f20372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f20373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Interpolator f20374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Interpolator f20375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Interpolator f20376f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f20377g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Float f20378h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f20379i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f20380j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f20381l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f20382m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f20383n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public PointF f20384o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public PointF f20385p;

    public a(h hVar, Object obj, Object obj2, Interpolator interpolator, float f10, Float f11) {
        this.f20379i = -3987645.8f;
        this.f20380j = -3987645.8f;
        this.k = 784923401;
        this.f20381l = 784923401;
        this.f20382m = Float.MIN_VALUE;
        this.f20383n = Float.MIN_VALUE;
        this.f20384o = null;
        this.f20385p = null;
        this.f20371a = hVar;
        this.f20372b = obj;
        this.f20373c = obj2;
        this.f20374d = interpolator;
        this.f20375e = null;
        this.f20376f = null;
        this.f20377g = f10;
        this.f20378h = f11;
    }

    public final float a() {
        h hVar = this.f20371a;
        if (hVar == null) {
            return 1.0f;
        }
        if (this.f20383n == Float.MIN_VALUE) {
            if (this.f20378h == null) {
                this.f20383n = 1.0f;
            } else {
                this.f20383n = (float) (((double) b()) + (((double) (this.f20378h.floatValue() - this.f20377g)) / ((double) (hVar.f39998m - hVar.f39997l))));
            }
        }
        return this.f20383n;
    }

    public final float b() {
        h hVar = this.f20371a;
        if (hVar == null) {
            return 0.0f;
        }
        if (this.f20382m == Float.MIN_VALUE) {
            float f10 = hVar.f39997l;
            this.f20382m = (this.f20377g - f10) / (hVar.f39998m - f10);
        }
        return this.f20382m;
    }

    public final boolean c() {
        return this.f20374d == null && this.f20375e == null && this.f20376f == null;
    }

    public final String toString() {
        return "Keyframe{startValue=" + this.f20372b + ", endValue=" + this.f20373c + ", startFrame=" + this.f20377g + ", endFrame=" + this.f20378h + ", interpolator=" + this.f20374d + '}';
    }

    public a(h hVar, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, float f10) {
        this.f20379i = -3987645.8f;
        this.f20380j = -3987645.8f;
        this.k = 784923401;
        this.f20381l = 784923401;
        this.f20382m = Float.MIN_VALUE;
        this.f20383n = Float.MIN_VALUE;
        this.f20384o = null;
        this.f20385p = null;
        this.f20371a = hVar;
        this.f20372b = obj;
        this.f20373c = obj2;
        this.f20374d = null;
        this.f20375e = interpolator;
        this.f20376f = interpolator2;
        this.f20377g = f10;
        this.f20378h = null;
    }

    public a(h hVar, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f10, Float f11) {
        this.f20379i = -3987645.8f;
        this.f20380j = -3987645.8f;
        this.k = 784923401;
        this.f20381l = 784923401;
        this.f20382m = Float.MIN_VALUE;
        this.f20383n = Float.MIN_VALUE;
        this.f20384o = null;
        this.f20385p = null;
        this.f20371a = hVar;
        this.f20372b = obj;
        this.f20373c = obj2;
        this.f20374d = interpolator;
        this.f20375e = interpolator2;
        this.f20376f = interpolator3;
        this.f20377g = f10;
        this.f20378h = f11;
    }

    public a(Object obj) {
        this.f20379i = -3987645.8f;
        this.f20380j = -3987645.8f;
        this.k = 784923401;
        this.f20381l = 784923401;
        this.f20382m = Float.MIN_VALUE;
        this.f20383n = Float.MIN_VALUE;
        this.f20384o = null;
        this.f20385p = null;
        this.f20371a = null;
        this.f20372b = obj;
        this.f20373c = obj;
        this.f20374d = null;
        this.f20375e = null;
        this.f20376f = null;
        this.f20377g = Float.MIN_VALUE;
        this.f20378h = Float.valueOf(Float.MAX_VALUE);
    }

    public a(a7.c cVar, a7.c cVar2) {
        this.f20379i = -3987645.8f;
        this.f20380j = -3987645.8f;
        this.k = 784923401;
        this.f20381l = 784923401;
        this.f20382m = Float.MIN_VALUE;
        this.f20383n = Float.MIN_VALUE;
        this.f20384o = null;
        this.f20385p = null;
        this.f20371a = null;
        this.f20372b = cVar;
        this.f20373c = cVar2;
        this.f20374d = null;
        this.f20375e = null;
        this.f20376f = null;
        this.f20377g = Float.MIN_VALUE;
        this.f20378h = Float.valueOf(Float.MAX_VALUE);
    }
}
