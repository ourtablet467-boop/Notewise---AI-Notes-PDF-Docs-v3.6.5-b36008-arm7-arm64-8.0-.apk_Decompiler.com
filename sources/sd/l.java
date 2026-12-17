package sd;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l implements jf.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f39272c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f39273a = f39272c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile jf.b f39274b;

    public l(jf.b bVar) {
        this.f39274b = bVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // jf.b
    public final Object get() {
        Object obj;
        Object obj2 = this.f39273a;
        Object obj3 = f39272c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f39273a;
                if (obj == obj3) {
                    obj = this.f39274b.get();
                    this.f39273a = obj;
                    this.f39274b = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }
}
