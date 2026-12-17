package yb;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.provider.Settings;
import java.util.ArrayList;
import p.l2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class n extends Drawable implements Animatable {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final l2 f46120n = new l2(Float.class, "growFraction", 16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f46121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f46122c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObjectAnimator f46124e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ObjectAnimator f46125f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f46127h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f46128i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f46129j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f46130l;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f46126g = -1.0f;
    public final Paint k = new Paint();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Rect f46131m = new Rect();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f46123d = new a();

    public n(Context context, e eVar) {
        this.f46121b = context;
        this.f46122c = eVar;
        setAlpha(255);
    }

    public final float b() {
        e eVar = this.f46122c;
        if (eVar.f46055g == 0 && eVar.f46056h == 0) {
            return 1.0f;
        }
        return this.f46129j;
    }

    public final float c() {
        float f10 = this.f46126g;
        if (f10 > 0.0f) {
            return f10;
        }
        boolean z5 = this instanceof l;
        e eVar = this.f46122c;
        if (eVar.b(z5) && eVar.f46060m != 0) {
            a aVar = this.f46123d;
            ContentResolver contentResolver = this.f46121b.getContentResolver();
            aVar.getClass();
            float f11 = Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
            if (f11 > 0.0f) {
                int i11 = (int) ((((z5 ? eVar.f46058j : eVar.k) * 1000.0f) / eVar.f46060m) * f11);
                float fUptimeMillis = (SystemClock.uptimeMillis() % ((long) i11)) / i11;
                if (fUptimeMillis < 0.0f) {
                    fUptimeMillis = (fUptimeMillis % 1.0f) + 1.0f;
                }
                return fUptimeMillis;
            }
        }
        return 0.0f;
    }

    public final boolean d(boolean z5, boolean z11, boolean z12) {
        a aVar = this.f46123d;
        ContentResolver contentResolver = this.f46121b.getContentResolver();
        aVar.getClass();
        return e(z5, z11, z12 && Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) > 0.0f);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public boolean e(boolean z5, boolean z11, boolean z12) {
        ObjectAnimator objectAnimator = this.f46124e;
        int i11 = 0;
        l2 l2Var = f46120n;
        if (objectAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, l2Var, 0.0f, 1.0f);
            this.f46124e = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.f46124e.setInterpolator(bb.a.f2598b);
            ObjectAnimator objectAnimator2 = this.f46124e;
            if (objectAnimator2 != null && objectAnimator2.isRunning()) {
                throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
            }
            this.f46124e = objectAnimator2;
            objectAnimator2.addListener(new m(this, i11));
        }
        int i12 = 1;
        if (this.f46125f == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, l2Var, 1.0f, 0.0f);
            this.f46125f = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(500L);
            this.f46125f.setInterpolator(bb.a.f2598b);
            ObjectAnimator objectAnimator3 = this.f46125f;
            if (objectAnimator3 != null && objectAnimator3.isRunning()) {
                throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
            }
            this.f46125f = objectAnimator3;
            objectAnimator3.addListener(new m(this, i12));
        }
        if (isVisible() || z5) {
            ObjectAnimator objectAnimator4 = z5 ? this.f46124e : this.f46125f;
            ObjectAnimator objectAnimator5 = z5 ? this.f46125f : this.f46124e;
            if (!z12) {
                if (objectAnimator5.isRunning()) {
                    boolean z13 = this.f46128i;
                    this.f46128i = true;
                    new ValueAnimator[]{objectAnimator5}[0].cancel();
                    this.f46128i = z13;
                }
                if (objectAnimator4.isRunning()) {
                    objectAnimator4.end();
                } else {
                    boolean z14 = this.f46128i;
                    this.f46128i = true;
                    new ValueAnimator[]{objectAnimator4}[0].end();
                    this.f46128i = z14;
                }
                return super.setVisible(z5, false);
            }
            if (!objectAnimator4.isRunning()) {
                boolean z15 = !z5 || super.setVisible(z5, false);
                e eVar = this.f46122c;
                if (!z5) {
                    if (eVar.f46056h != 0) {
                        if (z11) {
                        }
                        objectAnimator4.start();
                        return z15;
                    }
                    boolean z16 = this.f46128i;
                    this.f46128i = true;
                    new ValueAnimator[]{objectAnimator4}[0].end();
                    this.f46128i = z16;
                    return z15;
                }
                if (eVar.f46055g != 0) {
                    if (z11 && objectAnimator4.isPaused()) {
                        objectAnimator4.resume();
                        return z15;
                    }
                    objectAnimator4.start();
                    return z15;
                }
                boolean z17 = this.f46128i;
                this.f46128i = true;
                new ValueAnimator[]{objectAnimator4}[0].end();
                this.f46128i = z17;
                return z15;
            }
        }
        return false;
    }

    public final void f(c cVar) {
        ArrayList arrayList = this.f46127h;
        if (arrayList != null && arrayList.contains(cVar)) {
            this.f46127h.remove(cVar);
            if (this.f46127h.isEmpty()) {
                this.f46127h = null;
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f46130l;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        ObjectAnimator objectAnimator = this.f46124e;
        if (objectAnimator == null || !objectAnimator.isRunning()) {
            ObjectAnimator objectAnimator2 = this.f46125f;
            if (objectAnimator2 == null || !objectAnimator2.isRunning()) {
                return false;
            }
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i11) {
        this.f46130l = i11;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.k.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z5, boolean z11) {
        return d(z5, z11, true);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        e(true, true, false);
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        e(false, true, false);
    }
}
