package v0;

import android.view.animation.Interpolator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f41815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f41816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Interpolator f41817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f41818d;

    public e1(int i11, Interpolator interpolator, long j11) {
        this.f41815a = i11;
        this.f41817c = interpolator;
        this.f41818d = j11;
    }

    public long a() {
        return this.f41818d;
    }

    public float b() {
        Interpolator interpolator = this.f41817c;
        return interpolator != null ? interpolator.getInterpolation(this.f41816b) : this.f41816b;
    }

    public int c() {
        return this.f41815a;
    }

    public void d(float f10) {
        this.f41816b = f10;
    }
}
