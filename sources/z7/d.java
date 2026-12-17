package z7;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d extends f8.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f47776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f47777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f47778g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Bitmap f47779h;

    public d(Handler handler, int i11, long j11) {
        this.f47776e = handler;
        this.f47777f = i11;
        this.f47778g = j11;
    }

    @Override // f8.f
    public final void h(Object obj, g8.c cVar) {
        this.f47779h = (Bitmap) obj;
        Handler handler = this.f47776e;
        handler.sendMessageAtTime(handler.obtainMessage(1, this), this.f47778g);
    }

    @Override // f8.f
    public final void k(Drawable drawable) {
        this.f47779h = null;
    }
}
