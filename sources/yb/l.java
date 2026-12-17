package yb;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.provider.Settings;
import na.jf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l extends n {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final ib.a f46106z = new ib.a(1);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final q f46107o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final m1.h f46108p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final m1.g f46109q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final o f46110r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f46111s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f46112t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ValueAnimator f46113u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ValueAnimator f46114v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public TimeInterpolator f46115w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public TimeInterpolator f46116x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public TimeInterpolator f46117y;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public l(Context context, e eVar, q qVar) {
        super(context, eVar);
        this.f46112t = false;
        this.f46107o = qVar;
        o oVar = new o();
        this.f46110r = oVar;
        oVar.f46139h = true;
        m1.h hVar = new m1.h();
        this.f46108p = hVar;
        hVar.a(1.0f);
        hVar.b(50.0f);
        m1.g gVar = new m1.g(this, f46106z);
        this.f46109q = gVar;
        gVar.f28250m = hVar;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f46113u = valueAnimator;
        valueAnimator.setDuration(1000L);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        valueAnimator.setRepeatCount(-1);
        valueAnimator.addUpdateListener(new bc.n(4, this, eVar));
        if (eVar.b(true) && eVar.f46060m != 0) {
            valueAnimator.start();
        }
        if (this.f46129j != 1.0f) {
            this.f46129j = 1.0f;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (!getBounds().isEmpty() && isVisible()) {
            if (!canvas.getClipBounds(this.f46131m)) {
                return;
            }
            canvas.save();
            Rect bounds = getBounds();
            float fB = b();
            ObjectAnimator objectAnimator = this.f46124e;
            boolean z5 = objectAnimator != null && objectAnimator.isRunning();
            ObjectAnimator objectAnimator2 = this.f46125f;
            boolean z11 = objectAnimator2 != null && objectAnimator2.isRunning();
            q qVar = this.f46107o;
            qVar.f46143a.d();
            qVar.a(canvas, bounds, fB, z5, z11);
            float fC = c();
            o oVar = this.f46110r;
            oVar.f46137f = fC;
            Paint.Style style = Paint.Style.FILL;
            Paint paint = this.k;
            paint.setStyle(style);
            paint.setAntiAlias(true);
            e eVar = this.f46122c;
            oVar.f46134c = eVar.f46053e[0];
            int iA = eVar.f46057i;
            if (iA > 0) {
                if (!(this.f46107o instanceof s)) {
                    iA = (int) ((jf.a(oVar.f46133b, 0.0f, 0.01f) * iA) / 0.01f);
                }
                this.f46107o.d(canvas, paint, oVar.f46133b, 1.0f, eVar.f46054f, this.f46130l, iA);
            } else {
                this.f46107o.d(canvas, paint, 0.0f, 1.0f, eVar.f46054f, this.f46130l, 0);
            }
            this.f46107o.c(canvas, paint, oVar, this.f46130l);
            this.f46107o.b(eVar.f46053e[0], this.f46130l, canvas, paint);
            canvas.restore();
        }
    }

    @Override // yb.n
    public final boolean e(boolean z5, boolean z11, boolean z12) {
        boolean zE = super.e(z5, z11, z12);
        a aVar = this.f46123d;
        ContentResolver contentResolver = this.f46121b.getContentResolver();
        aVar.getClass();
        float f10 = Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
        if (f10 == 0.0f) {
            this.f46112t = true;
            return zE;
        }
        this.f46112t = false;
        this.f46108p.b(50.0f / f10);
        return zE;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f46107o.e();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f46107o.f();
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        this.f46109q.d();
        this.f46110r.f46133b = getLevel() / 10000.0f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i11) {
        float f10 = i11;
        float f11 = (f10 < 1000.0f || f10 > 9000.0f) ? 0.0f : 1.0f;
        boolean z5 = this.f46112t;
        o oVar = this.f46110r;
        m1.g gVar = this.f46109q;
        if (z5) {
            gVar.d();
            oVar.f46133b = f10 / 10000.0f;
            invalidateSelf();
            oVar.f46136e = f11;
            invalidateSelf();
        } else {
            gVar.f28240b = oVar.f46133b * 10000.0f;
            gVar.f28241c = true;
            gVar.a(f10);
        }
        return true;
    }
}
