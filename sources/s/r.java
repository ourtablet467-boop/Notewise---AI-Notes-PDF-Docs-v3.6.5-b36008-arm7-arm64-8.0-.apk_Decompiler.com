package s;

import androidx.lifecycle.k0;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class r implements androidx.lifecycle.v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference f38460b;

    public r(v vVar) {
        this.f38460b = new WeakReference(vVar);
    }

    @k0(androidx.lifecycle.n.ON_DESTROY)
    public void resetCallback() {
        WeakReference weakReference = this.f38460b;
        if (weakReference.get() != null) {
            ((v) weakReference.get()).f38464b = null;
        }
    }
}
