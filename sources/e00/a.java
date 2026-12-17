package e00;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f17546c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile b f17547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f17548b = f17546c;

    public a(b bVar) {
        this.f17547a = bVar;
    }

    public static b a(b bVar) {
        return bVar instanceof a ? bVar : new a(bVar);
    }

    @Override // n40.a
    public final Object get() {
        Object obj;
        Object obj2 = this.f17548b;
        Object obj3 = f17546c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            obj = this.f17548b;
            if (obj == obj3) {
                obj = this.f17547a.get();
                Object obj4 = this.f17548b;
                if (obj4 != obj3 && obj4 != obj) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                }
                this.f17548b = obj;
                this.f17547a = null;
            }
        }
        return obj;
    }
}
