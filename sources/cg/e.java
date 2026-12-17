package cg;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f4267b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference f4268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final wf.a f4269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final wf.a f4270e;

    public e(View view, wf.a aVar, wf.a aVar2) {
        this.f4268c = new AtomicReference(view);
        this.f4269d = aVar;
        this.f4270e = aVar2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        View view = (View) this.f4268c.getAndSet(null);
        if (view == null) {
            return true;
        }
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        wf.a aVar = this.f4269d;
        Handler handler = this.f4267b;
        handler.post(aVar);
        handler.postAtFrontOfQueue(this.f4270e);
        return true;
    }
}
