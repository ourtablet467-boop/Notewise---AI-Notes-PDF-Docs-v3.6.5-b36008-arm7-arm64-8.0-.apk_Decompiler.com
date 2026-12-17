package rc;

import w70.kPhI.mpuninjbYrVp;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class l implements n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f38019c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile n f38020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f38021b;

    /* JADX WARN: Multi-variable type inference failed */
    public static l b(m mVar) {
        if (mVar instanceof l) {
            return (l) mVar;
        }
        l lVar = new l();
        lVar.f38021b = f38019c;
        lVar.f38020a = mVar;
        return lVar;
    }

    @Override // rc.p
    public final Object a() {
        Object obj = this.f38021b;
        Object obj2 = f38019c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                Object obj3 = this.f38021b;
                if (obj3 != obj2) {
                    return obj3;
                }
                Object objA = this.f38020a.a();
                Object obj4 = this.f38021b;
                if (obj4 != obj2 && obj4 != objA) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + objA + mpuninjbYrVp.BbiPCGxUAdocZpQ);
                }
                this.f38021b = objA;
                this.f38020a = null;
                return objA;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
