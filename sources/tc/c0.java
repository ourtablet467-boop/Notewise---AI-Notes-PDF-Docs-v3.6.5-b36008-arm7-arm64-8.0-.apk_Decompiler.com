package tc;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c0 implements b0, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient Object f40197b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b0 f40198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile transient boolean f40199d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient Object f40200e;

    public c0(b0 b0Var) {
        b0Var.getClass();
        this.f40198c = b0Var;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.Supplier
    public final Object get() {
        if (!this.f40199d) {
            synchronized (this.f40197b) {
                try {
                    if (!this.f40199d) {
                        Object obj = this.f40198c.get();
                        this.f40200e = obj;
                        this.f40199d = true;
                        return obj;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f40200e;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb2 = new StringBuilder("Suppliers.memoize(");
        if (this.f40199d) {
            obj = "<supplier that returned " + this.f40200e + ">";
        } else {
            obj = this.f40198c;
        }
        sb2.append(obj);
        sb2.append(")");
        return sb2.toString();
    }
}
