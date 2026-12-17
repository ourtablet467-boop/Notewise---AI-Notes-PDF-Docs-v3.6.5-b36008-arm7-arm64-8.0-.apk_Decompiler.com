package ef;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f18077c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile b f18078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f18079b;

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // n40.a
    public final Object get() {
        Object obj;
        Object obj2 = this.f18079b;
        Object obj3 = f18077c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f18079b;
                if (obj == obj3) {
                    obj = this.f18078a.get();
                    Object obj4 = this.f18079b;
                    if (obj4 != obj3 && obj4 != obj) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                    }
                    this.f18079b = obj;
                    this.f18078a = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }
}
