package vh;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f43264d = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hd.d f43265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadPoolExecutor f43266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hd.d f43267c;

    public f() {
        wh.a aVar = wh.a.f44268b;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(wh.a.f44269c, wh.a.f44270d, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f43266b = threadPoolExecutor;
        this.f43265a = new hd.d(4);
        this.f43267c = wh.a.f44268b.f44271a;
    }
}
