package n2;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f29696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f29697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f29698c;

    public o(p pVar, f3.f fVar, Executor executor) {
        this.f29698c = pVar;
        this.f29696a = new WeakReference(fVar);
        this.f29697b = executor;
    }
}
