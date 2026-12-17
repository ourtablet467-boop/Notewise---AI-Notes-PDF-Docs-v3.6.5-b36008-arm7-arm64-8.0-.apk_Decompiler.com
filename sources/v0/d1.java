package v0;

import android.view.View;
import android.view.WindowInsetsAnimation;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d1 extends e1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WindowInsetsAnimation f41807e;

    public d1(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.f41807e = windowInsetsAnimation;
    }

    public static m0.b e(WindowInsetsAnimation.Bounds bounds) {
        return m0.b.c(bounds.getUpperBound());
    }

    public static m0.b f(WindowInsetsAnimation.Bounds bounds) {
        return m0.b.c(bounds.getLowerBound());
    }

    public static void g(View view, hb.h hVar) {
        view.setWindowInsetsAnimationCallback(new c1(hVar));
    }

    @Override // v0.e1
    public final long a() {
        return this.f41807e.getDurationMillis();
    }

    @Override // v0.e1
    public final float b() {
        return this.f41807e.getInterpolatedFraction();
    }

    @Override // v0.e1
    public final int c() {
        return this.f41807e.getTypeMask();
    }

    @Override // v0.e1
    public final void d(float f10) {
        this.f41807e.setFraction(f10);
    }
}
