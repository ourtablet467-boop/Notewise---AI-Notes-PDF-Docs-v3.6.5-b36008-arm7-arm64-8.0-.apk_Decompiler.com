package u00;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements Drawable.Callback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Drawable.Callback f40619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f40620c;

    public a(b bVar, Drawable.Callback callback) {
        this.f40620c = bVar;
        this.f40619b = callback;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        this.f40619b.invalidateDrawable(this.f40620c);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j11) {
        this.f40619b.scheduleDrawable(this.f40620c, runnable, j11);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        this.f40619b.unscheduleDrawable(this.f40620c, runnable);
    }
}
