package u1;

import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f40651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f40652c;

    public /* synthetic */ g(CountDownLatch countDownLatch, int i11) {
        this.f40651b = i11;
        this.f40652c = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f40651b) {
            case 0:
                CountDownLatch countDownLatch = this.f40652c;
                Intrinsics.checkNotNullParameter(countDownLatch, "$countDownLatch");
                countDownLatch.countDown();
                break;
            default:
                this.f40652c.countDown();
                break;
        }
    }
}
