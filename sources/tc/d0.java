package tc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d0 implements b0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h3.p f40201e = new h3.p(3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f40202b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile b0 f40203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f40204d;

    public d0(b0 b0Var) {
        b0Var.getClass();
        this.f40203c = b0Var;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.Supplier
    public final Object get() {
        b0 b0Var = this.f40203c;
        h3.p pVar = f40201e;
        if (b0Var != pVar) {
            synchronized (this.f40202b) {
                try {
                    if (this.f40203c != pVar) {
                        Object obj = this.f40203c.get();
                        this.f40204d = obj;
                        this.f40203c = pVar;
                        return obj;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f40204d;
    }

    public final String toString() {
        Object obj = this.f40203c;
        StringBuilder sb2 = new StringBuilder("Suppliers.memoize(");
        if (obj == f40201e) {
            obj = "<supplier that returned " + this.f40204d + ">";
        }
        sb2.append(obj);
        sb2.append(")");
        return sb2.toString();
    }
}
