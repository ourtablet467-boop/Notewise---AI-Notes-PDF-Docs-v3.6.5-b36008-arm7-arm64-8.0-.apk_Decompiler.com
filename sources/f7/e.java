package f7;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.Choreographer;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e extends ValueAnimator implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public t6.h f19066m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArraySet f19056b = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArraySet f19057c = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArraySet f19058d = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f19059e = 1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f19060f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f19061g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f19062h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f19063i = 0.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f19064j = 0;
    public float k = -2.1474836E9f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f19065l = 2.1474836E9f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f19067n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f19068o = false;

    public final float a() {
        t6.h hVar = this.f19066m;
        if (hVar == null) {
            return 0.0f;
        }
        float f10 = this.f19063i;
        float f11 = hVar.f39997l;
        return (f10 - f11) / (hVar.f39998m - f11);
    }

    @Override // android.animation.Animator
    public final void addListener(Animator.AnimatorListener animatorListener) {
        this.f19057c.add(animatorListener);
    }

    @Override // android.animation.Animator
    public final void addPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f19058d.add(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public final void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f19056b.add(animatorUpdateListener);
    }

    public final float c() {
        t6.h hVar = this.f19066m;
        if (hVar == null) {
            return 0.0f;
        }
        float f10 = this.f19065l;
        return f10 == 2.1474836E9f ? hVar.f39998m : f10;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void cancel() {
        Iterator it = this.f19057c.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationCancel(this);
        }
        f(e());
        h(true);
    }

    public final float d() {
        t6.h hVar = this.f19066m;
        if (hVar == null) {
            return 0.0f;
        }
        float f10 = this.k;
        return f10 == -2.1474836E9f ? hVar.f39997l : f10;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j11) {
        boolean z5 = false;
        if (this.f19067n) {
            h(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
        t6.h hVar = this.f19066m;
        if (hVar != null && this.f19067n) {
            long j12 = this.f19061g;
            long j13 = 0;
            if (j12 != 0) {
                j13 = j11 - j12;
            }
            float fAbs = j13 / ((1.0E9f / hVar.f39999n) / Math.abs(this.f19059e));
            float f10 = this.f19062h;
            if (e()) {
                fAbs = -fAbs;
            }
            float f11 = f10 + fAbs;
            float fD = d();
            float fC = c();
            PointF pointF = g.f19070a;
            if (f11 >= fD && f11 <= fC) {
                z5 = true;
            }
            float f12 = this.f19062h;
            float fB = g.b(f11, d(), c());
            this.f19062h = fB;
            if (this.f19068o) {
                fB = (float) Math.floor(fB);
            }
            this.f19063i = fB;
            this.f19061g = j11;
            if (z5) {
                if (!this.f19068o || this.f19062h != f12) {
                    g();
                }
            } else if (getRepeatCount() == -1 || this.f19064j < getRepeatCount()) {
                if (getRepeatMode() == 2) {
                    this.f19060f = !this.f19060f;
                    this.f19059e = -this.f19059e;
                } else {
                    float fC2 = e() ? c() : d();
                    this.f19062h = fC2;
                    this.f19063i = fC2;
                }
                this.f19061g = j11;
                if (!this.f19068o || this.f19062h != f12) {
                    g();
                }
                Iterator it = this.f19057c.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorListener) it.next()).onAnimationRepeat(this);
                }
                this.f19064j++;
            } else {
                float fD2 = this.f19059e < 0.0f ? d() : c();
                this.f19062h = fD2;
                this.f19063i = fD2;
                h(true);
                if (!this.f19068o || this.f19062h != f12) {
                    g();
                }
                f(e());
            }
            if (this.f19066m == null) {
                return;
            }
            float f13 = this.f19063i;
            if (f13 < this.k || f13 > this.f19065l) {
                throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.k), Float.valueOf(this.f19065l), Float.valueOf(this.f19063i)));
            }
        }
    }

    public final boolean e() {
        return this.f19059e < 0.0f;
    }

    public final void f(boolean z5) {
        Iterator it = this.f19057c.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationEnd(this, z5);
        }
    }

    public final void g() {
        Iterator it = this.f19056b.iterator();
        while (it.hasNext()) {
            ((ValueAnimator.AnimatorUpdateListener) it.next()).onAnimationUpdate(this);
        }
    }

    @Override // android.animation.ValueAnimator
    public final float getAnimatedFraction() {
        float fD;
        float fC;
        float fD2;
        if (this.f19066m == null) {
            return 0.0f;
        }
        if (e()) {
            fD = c() - this.f19063i;
            fC = c();
            fD2 = d();
        } else {
            fD = this.f19063i - d();
            fC = c();
            fD2 = d();
        }
        return fD / (fC - fD2);
    }

    @Override // android.animation.ValueAnimator
    public final Object getAnimatedValue() {
        return Float.valueOf(a());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getDuration() {
        t6.h hVar = this.f19066m;
        if (hVar == null) {
            return 0L;
        }
        return (long) hVar.b();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getStartDelay() {
        throw new UnsupportedOperationException("LottieAnimator does not support getStartDelay.");
    }

    public final void h(boolean z5) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z5) {
            this.f19067n = false;
        }
    }

    public final void i(float f10) {
        if (this.f19062h == f10) {
            return;
        }
        float fB = g.b(f10, d(), c());
        this.f19062h = fB;
        if (this.f19068o) {
            fB = (float) Math.floor(fB);
        }
        this.f19063i = fB;
        this.f19061g = 0L;
        g();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final boolean isRunning() {
        return this.f19067n;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void j(float f10, float f11) {
        if (f10 > f11) {
            throw new IllegalArgumentException("minFrame (" + f10 + ") must be <= maxFrame (" + f11 + ")");
        }
        t6.h hVar = this.f19066m;
        float f12 = hVar == null ? -3.4028235E38f : hVar.f39997l;
        float f13 = hVar == null ? Float.MAX_VALUE : hVar.f39998m;
        float fB = g.b(f10, f12, f13);
        float fB2 = g.b(f11, f12, f13);
        if (fB == this.k && fB2 == this.f19065l) {
            return;
        }
        this.k = fB;
        this.f19065l = fB2;
        i((int) g.b(this.f19063i, fB, fB2));
    }

    @Override // android.animation.Animator
    public final void removeAllListeners() {
        this.f19057c.clear();
    }

    @Override // android.animation.ValueAnimator
    public final void removeAllUpdateListeners() {
        this.f19056b.clear();
    }

    @Override // android.animation.Animator
    public final void removeListener(Animator.AnimatorListener animatorListener) {
        this.f19057c.remove(animatorListener);
    }

    @Override // android.animation.Animator
    public final void removePauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f19058d.remove(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public final void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f19056b.remove(animatorUpdateListener);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final /* bridge */ /* synthetic */ Animator setDuration(long j11) {
        setDuration(j11);
        throw null;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void setInterpolator(TimeInterpolator timeInterpolator) {
        throw new UnsupportedOperationException("LottieAnimator does not support setInterpolator.");
    }

    @Override // android.animation.ValueAnimator
    public final void setRepeatMode(int i11) {
        super.setRepeatMode(i11);
        if (i11 != 2 && this.f19060f) {
            this.f19060f = false;
            this.f19059e = -this.f19059e;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void setStartDelay(long j11) {
        throw new UnsupportedOperationException("LottieAnimator does not support setStartDelay.");
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final ValueAnimator setDuration(long j11) {
        throw new UnsupportedOperationException("LottieAnimator does not support setDuration.");
    }
}
