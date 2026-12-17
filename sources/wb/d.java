package wb;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f44155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f44156b;

    public d(e eVar, b bVar) {
        this.f44156b = eVar;
        this.f44155a = bVar;
    }

    public final void onBackCancelled() {
        if (this.f44156b.f44154a != null) {
            this.f44155a.d();
        }
    }

    public final void onBackInvoked() {
        this.f44155a.b();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        if (this.f44156b.f44154a != null) {
            this.f44155a.c(new e.c(backEvent));
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        if (this.f44156b.f44154a != null) {
            this.f44155a.a(new e.c(backEvent));
        }
    }
}
