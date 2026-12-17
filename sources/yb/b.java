package yb;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f46032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f46033c;

    public /* synthetic */ b(d dVar, int i11) {
        this.f46032b = i11;
        this.f46033c = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f46032b) {
            case 0:
                d dVar = this.f46033c;
                if (dVar.f46041f > 0) {
                    SystemClock.uptimeMillis();
                }
                dVar.setVisibility(0);
                break;
            default:
                d dVar2 = this.f46033c;
                ((n) dVar2.getCurrentDrawable()).d(false, false, true);
                if (dVar2.getProgressDrawable() == null || !dVar2.getProgressDrawable().isVisible()) {
                    if (dVar2.getIndeterminateDrawable() == null || !dVar2.getIndeterminateDrawable().isVisible()) {
                        dVar2.setVisibility(4);
                    }
                }
                dVar2.getClass();
                break;
        }
    }
}
