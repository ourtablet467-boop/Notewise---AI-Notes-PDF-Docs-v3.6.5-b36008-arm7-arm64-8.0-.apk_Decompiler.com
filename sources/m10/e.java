package m10;

import aa.i;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f28267d = new i(27);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f28268c;

    static {
        new AtomicLong();
    }

    public e(boolean z5, ConcurrentHashMap concurrentHashMap) {
        super(concurrentHashMap);
        this.f28268c = z5;
    }

    @Override // m10.b
    public c b(Object obj) {
        c cVar = this.f28268c ? (c) f28267d.get() : new c();
        cVar.f28265a = obj;
        cVar.f28266b = System.identityHashCode(obj);
        return cVar;
    }

    @Override // m10.b
    public void d(Object obj) {
        c cVar = (c) obj;
        cVar.f28265a = null;
        cVar.f28266b = 0;
    }
}
