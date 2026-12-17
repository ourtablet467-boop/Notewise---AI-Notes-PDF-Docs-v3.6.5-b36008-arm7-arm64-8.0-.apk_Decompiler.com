package y0;

import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import java.util.WeakHashMap;
import jc.x;
import p.o1;
import v0.q0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e implements View.OnTouchListener {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f45789s = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f45790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AccelerateInterpolator f45791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o1 f45792d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public x f45793e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f45794f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f45795g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f45796h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f45797i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f45798j;
    public final float[] k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float[] f45799l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f45800m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f45801n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f45802o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f45803p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f45804q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final o1 f45805r;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public e(o1 o1Var) {
        a aVar = new a();
        aVar.f45784e = Long.MIN_VALUE;
        aVar.f45786g = -1L;
        aVar.f45785f = 0L;
        this.f45790b = aVar;
        this.f45791c = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.f45794f = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f45795g = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f45798j = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.k = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f45799l = fArr5;
        this.f45792d = o1Var;
        float f10 = Resources.getSystem().getDisplayMetrics().density;
        float f11 = ((int) ((1575.0f * f10) + 0.5f)) / 1000.0f;
        fArr5[0] = f11;
        fArr5[1] = f11;
        float f12 = ((int) ((f10 * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f12;
        fArr4[1] = f12;
        this.f45796h = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f45797i = f45789s;
        aVar.f45780a = 500;
        aVar.f45781b = 500;
        this.f45805r = o1Var;
    }

    public static float b(float f10, float f11, float f12) {
        if (f10 > f12) {
            return f12;
        }
        return f10 < f11 ? f11 : f10;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0056  */
    /* JADX WARN: Code duplicated, block: B:14:0x0058  */
    /* JADX WARN: Code duplicated, block: B:16:0x006f  */
    /* JADX WARN: Code duplicated, block: B:18:0x0078  */
    public final float a(float f10, float f11, float f12, int i11) {
        float fB;
        float interpolation;
        float fB2 = b(this.f45794f[i11] * f11, 0.0f, this.f45795g[i11]);
        float fC = c(f11 - f10, fB2) - c(f10, fB2);
        AccelerateInterpolator accelerateInterpolator = this.f45791c;
        if (fC >= 0.0f) {
            if (fC > 0.0f) {
                interpolation = accelerateInterpolator.getInterpolation(fC);
            } else {
                fB = 0.0f;
            }
            if (fB == 0.0f) {
                return 0.0f;
            }
            float f13 = this.f45798j[i11];
            float f14 = this.k[i11];
            float f15 = this.f45799l[i11];
            float f16 = f13 * f12;
            return fB > 0.0f ? b(fB * f16, f14, f15) : -b((-fB) * f16, f14, f15);
        }
        interpolation = -accelerateInterpolator.getInterpolation(-fC);
        fB = b(interpolation, -1.0f, 1.0f);
        if (fB == 0.0f) {
            return 0.0f;
        }
        float f17 = this.f45798j[i11];
        float f18 = this.k[i11];
        float f19 = this.f45799l[i11];
        float f110 = f17 * f12;
        if (fB > 0.0f) {
        }
    }

    public final float c(float f10, float f11) {
        if (f11 != 0.0f) {
            int i11 = this.f45796h;
            if (i11 == 0 || i11 == 1) {
                if (f10 < f11) {
                    if (f10 >= 0.0f) {
                        return 1.0f - (f10 / f11);
                    }
                    if (this.f45803p && i11 == 1) {
                        return 1.0f;
                    }
                }
            } else if (i11 == 2 && f10 < 0.0f) {
                return f10 / (-f11);
            }
        }
        return 0.0f;
    }

    public final void d() {
        int i11 = 0;
        if (this.f45801n) {
            this.f45803p = false;
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        a aVar = this.f45790b;
        int i12 = (int) (jCurrentAnimationTimeMillis - aVar.f45784e);
        int i13 = aVar.f45781b;
        if (i12 > i13) {
            i11 = i13;
        } else if (i12 >= 0) {
            i11 = i12;
        }
        aVar.f45788i = i11;
        aVar.f45787h = aVar.a(jCurrentAnimationTimeMillis);
        aVar.f45786g = jCurrentAnimationTimeMillis;
    }

    public final boolean e() {
        o1 o1Var;
        int count;
        a aVar = this.f45790b;
        float f10 = aVar.f45783d;
        int iAbs = (int) (f10 / Math.abs(f10));
        Math.abs(aVar.f45782c);
        if (iAbs != 0 && (count = (o1Var = this.f45805r).getCount()) != 0) {
            int childCount = o1Var.getChildCount();
            int firstVisiblePosition = o1Var.getFirstVisiblePosition();
            int i11 = firstVisiblePosition + childCount;
            if (iAbs > 0) {
                if (i11 >= count && o1Var.getChildAt(childCount - 1).getBottom() <= o1Var.getHeight()) {
                }
                return true;
            }
            if (iAbs < 0) {
                if (firstVisiblePosition <= 0 && o1Var.getChildAt(0).getTop() >= 0) {
                }
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i11;
        if (this.f45804q) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked != 3) {
                        }
                    }
                }
                d();
                return false;
            }
            this.f45802o = true;
            this.f45800m = false;
            float x8 = motionEvent.getX();
            float width = view.getWidth();
            o1 o1Var = this.f45792d;
            float fA = a(x8, width, o1Var.getWidth(), 0);
            float fA2 = a(motionEvent.getY(), view.getHeight(), o1Var.getHeight(), 1);
            a aVar = this.f45790b;
            aVar.f45782c = fA;
            aVar.f45783d = fA2;
            if (!this.f45803p && e()) {
                if (this.f45793e == null) {
                    this.f45793e = new x(this, 22);
                }
                this.f45803p = true;
                this.f45801n = true;
                if (this.f45800m || (i11 = this.f45797i) <= 0) {
                    this.f45793e.run();
                } else {
                    x xVar = this.f45793e;
                    long j11 = i11;
                    WeakHashMap weakHashMap = q0.f41885a;
                    o1Var.postOnAnimationDelayed(xVar, j11);
                }
                this.f45800m = true;
            }
        }
        return false;
    }
}
