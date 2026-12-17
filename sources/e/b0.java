package e;

import android.window.OnBackInvokedCallback;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b0 implements OnBackInvokedCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17313b;

    public /* synthetic */ b0(Object obj, int i11) {
        this.f17312a = i11;
        this.f17313b = obj;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void onBackInvoked() {
        switch (this.f17312a) {
            case 0:
                ((a0) this.f17313b).invoke();
                break;
            case 1:
                ((j.x) this.f17313b).G();
                break;
            case 2:
                ((Runnable) this.f17313b).run();
                break;
            default:
                ((wb.b) this.f17313b).b();
                break;
        }
    }
}
