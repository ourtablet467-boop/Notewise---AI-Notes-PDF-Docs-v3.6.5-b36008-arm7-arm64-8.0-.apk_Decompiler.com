package ub;

import android.animation.TimeInterpolator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l implements TimeInterpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TimeInterpolator f41085a;

    public l(TimeInterpolator timeInterpolator) {
        this.f41085a = timeInterpolator;
    }

    public static TimeInterpolator a(boolean z5, TimeInterpolator timeInterpolator) {
        return z5 ? timeInterpolator : new l(timeInterpolator);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        return 1.0f - this.f41085a.getInterpolation(f10);
    }
}
