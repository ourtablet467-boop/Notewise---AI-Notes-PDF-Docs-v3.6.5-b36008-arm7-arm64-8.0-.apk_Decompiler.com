package a00;

import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;
import oa.xd;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f26a = new HashSet();

    public final void a() {
        if (xd.f32468a == null) {
            xd.f32468a = Looper.getMainLooper().getThread();
        }
        if (Thread.currentThread() != xd.f32468a) {
            throw new IllegalStateException("Must be called on the Main thread.");
        }
        Iterator it = this.f26a.iterator();
        if (it.hasNext()) {
            throw df.f.f(it);
        }
    }
}
