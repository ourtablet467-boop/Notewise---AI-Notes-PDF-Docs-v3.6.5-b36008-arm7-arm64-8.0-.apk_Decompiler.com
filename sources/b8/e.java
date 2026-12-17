package b8;

import android.view.View;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import s1.f0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f2536b = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f2537c;

    @Override // b8.f
    public final void j(f0 f0Var) {
        if (!this.f2537c && this.f2536b.add(f0Var)) {
            View decorView = f0Var.getWindow().getDecorView();
            decorView.getViewTreeObserver().addOnDrawListener(new d(this, decorView));
        }
    }
}
