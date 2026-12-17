package x7;

import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import i8.l;
import o7.y;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AnimatedImageDrawable f45097b;

    public a(AnimatedImageDrawable animatedImageDrawable) {
        this.f45097b = animatedImageDrawable;
    }

    @Override // o7.y
    public final void b() {
        this.f45097b.stop();
        this.f45097b.clearAnimationCallbacks();
    }

    @Override // o7.y
    public final int c() {
        return l.d(Bitmap.Config.ARGB_8888) * this.f45097b.getIntrinsicHeight() * this.f45097b.getIntrinsicWidth() * 2;
    }

    @Override // o7.y
    public final Class e() {
        return Drawable.class;
    }

    @Override // o7.y
    public final Object get() {
        return this.f45097b;
    }
}
