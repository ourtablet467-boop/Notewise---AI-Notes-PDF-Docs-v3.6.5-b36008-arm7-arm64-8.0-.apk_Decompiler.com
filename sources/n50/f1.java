package n50;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public interface f1 extends t40.g {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final /* synthetic */ int f29819b0 = 0;

    q attachChild(s sVar);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    j50.i getChildren();

    p0 invokeOnCompletion(d50.a aVar);

    p0 invokeOnCompletion(boolean z5, boolean z11, d50.a aVar);

    boolean isActive();

    boolean isCancelled();

    Object join(t40.c cVar);

    boolean start();
}
