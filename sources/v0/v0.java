package v0;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f41914a;

    public v0(View view) {
        this.f41914a = new WeakReference(view);
    }

    public final void a(float f10) {
        View view = (View) this.f41914a.get();
        if (view != null) {
            view.animate().alpha(f10);
        }
    }

    public final void b() {
        View view = (View) this.f41914a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public final void c(long j11) {
        View view = (View) this.f41914a.get();
        if (view != null) {
            view.animate().setDuration(j11);
        }
    }

    public final void d(w0 w0Var) {
        View view = (View) this.f41914a.get();
        if (view != null) {
            if (w0Var != null) {
                view.animate().setListener(new u0(w0Var, view, 0));
                return;
            }
            view.animate().setListener(null);
        }
    }

    public final void e(float f10) {
        View view = (View) this.f41914a.get();
        if (view != null) {
            view.animate().translationY(f10);
        }
    }
}
