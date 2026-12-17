package e;

import android.os.Build;
import android.window.BackEvent;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f17314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f17315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f17316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f17317d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f17318e;

    public c(BackEvent backEvent) {
        Intrinsics.checkNotNullParameter(backEvent, "backEvent");
        float fM = a.m(backEvent);
        float fN = a.n(backEvent);
        float fI = a.i(backEvent);
        int iL = a.l(backEvent);
        long jA = Build.VERSION.SDK_INT >= 36 ? b.a(backEvent) : 0L;
        this.f17314a = fM;
        this.f17315b = fN;
        this.f17316c = fI;
        this.f17317d = iL;
        this.f17318e = jA;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.f17314a + ", touchY=" + this.f17315b + ", progress=" + this.f17316c + ", swipeEdge=" + this.f17317d + ", frameTimeMillis=" + this.f17318e + '}';
    }
}
