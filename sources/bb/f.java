package bb;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f2607a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TimeInterpolator f2609c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2610d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2611e = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f2608b = 150;

    public f(long j11) {
        this.f2607a = j11;
    }

    public final void a(ObjectAnimator objectAnimator) {
        objectAnimator.setStartDelay(this.f2607a);
        objectAnimator.setDuration(this.f2608b);
        objectAnimator.setInterpolator(b());
        objectAnimator.setRepeatCount(this.f2610d);
        objectAnimator.setRepeatMode(this.f2611e);
    }

    public final TimeInterpolator b() {
        TimeInterpolator timeInterpolator = this.f2609c;
        return timeInterpolator != null ? timeInterpolator : a.f2598b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f2607a == fVar.f2607a && this.f2608b == fVar.f2608b && this.f2610d == fVar.f2610d && this.f2611e == fVar.f2611e) {
            return b().getClass().equals(fVar.b().getClass());
        }
        return false;
    }

    public final int hashCode() {
        long j11 = this.f2607a;
        int i11 = ((int) (j11 ^ (j11 >>> 32))) * 31;
        long j12 = this.f2608b;
        return ((((b().getClass().hashCode() + ((i11 + ((int) ((j12 >>> 32) ^ j12))) * 31)) * 31) + this.f2610d) * 31) + this.f2611e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("\n");
        sb2.append(f.class.getName());
        sb2.append('{');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" delay: ");
        sb2.append(this.f2607a);
        sb2.append(" duration: ");
        sb2.append(this.f2608b);
        sb2.append(" interpolator: ");
        sb2.append(b().getClass());
        sb2.append(" repeatCount: ");
        sb2.append(this.f2610d);
        sb2.append(" repeatMode: ");
        return a2.b.g(this.f2611e, "}\n", sb2);
    }
}
