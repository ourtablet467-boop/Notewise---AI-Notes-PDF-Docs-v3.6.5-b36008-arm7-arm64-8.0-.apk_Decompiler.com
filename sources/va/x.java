package va;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f42982f = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f42983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f42984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f42985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f42986d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Object f42987e = null;

    public /* synthetic */ x(String str, Object obj, u uVar) {
        this.f42983a = str;
        this.f42985c = obj;
        this.f42984b = uVar;
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public final Object a(Object obj) {
        synchronized (this.f42986d) {
            try {
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (obj != null) {
            return obj;
        }
        if (t1.f42891n == null) {
            return this.f42985c;
        }
        synchronized (f42982f) {
            try {
                if (v1.b.a()) {
                    return this.f42987e == null ? this.f42985c : this.f42987e;
                }
                try {
                    Iterator it = y.f42996a.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        x xVar = (x) it.next();
                        if (v1.b.a()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        Object objZza = null;
                        try {
                            u uVar = xVar.f42984b;
                            if (uVar != null) {
                                objZza = uVar.zza();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (f42982f) {
                            try {
                                xVar.f42987e = objZza;
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    }
                } catch (SecurityException unused2) {
                }
                u uVar2 = this.f42984b;
                if (uVar2 != null) {
                    try {
                        return uVar2.zza();
                    } catch (IllegalStateException | SecurityException unused3) {
                    }
                }
                return this.f42985c;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
