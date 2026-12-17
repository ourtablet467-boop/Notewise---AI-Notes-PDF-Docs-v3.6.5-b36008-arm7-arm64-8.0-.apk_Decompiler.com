package v8;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements n40.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f42405c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile b f42406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f42407b;

    public static n40.a a(b bVar) {
        if (bVar instanceof a) {
            return bVar;
        }
        a aVar = new a();
        aVar.f42407b = f42405c;
        aVar.f42406a = bVar;
        return aVar;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // n40.a
    public final Object get() {
        Object obj;
        Object obj2 = this.f42407b;
        Object obj3 = f42405c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f42407b;
                if (obj == obj3) {
                    obj = this.f42406a.get();
                    Object obj4 = this.f42407b;
                    if (obj4 != obj3 && obj4 != obj) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                    }
                    this.f42407b = obj;
                    this.f42406a = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }
}
