package n50;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class u0 implements Runnable, Comparable, p0 {
    private volatile Object _heap;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f29878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f29879c = -1;

    public u0(long j11) {
        this.f29878b = j11;
    }

    public final int b(long j11, v0 v0Var, w0 w0Var) {
        synchronized (this) {
            if (this._heap == e0.f29801b) {
                return 2;
            }
            synchronized (v0Var) {
                try {
                    u0[] u0VarArr = v0Var.f38993a;
                    u0 u0Var = u0VarArr != null ? u0VarArr[0] : null;
                    if (w0.f29891j.get(w0Var) != 0) {
                        return 1;
                    }
                    if (u0Var == null) {
                        v0Var.f29886c = j11;
                    } else {
                        long j12 = u0Var.f29878b;
                        if (j12 - j11 < 0) {
                            j11 = j12;
                        }
                        if (j11 - v0Var.f29886c > 0) {
                            v0Var.f29886c = j11;
                        }
                    }
                    long j13 = this.f29878b;
                    long j14 = v0Var.f29886c;
                    if (j13 - j14 < 0) {
                        this.f29878b = j14;
                    }
                    v0Var.a(this);
                    return 0;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void c(v0 v0Var) {
        if (this._heap == e0.f29801b) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this._heap = v0Var;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j11 = this.f29878b - ((u0) obj).f29878b;
        if (j11 > 0) {
            return 1;
        }
        return j11 < 0 ? -1 : 0;
    }

    @Override // n50.p0
    public final void dispose() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                g60.v vVar = e0.f29801b;
                if (obj == vVar) {
                    return;
                }
                v0 v0Var = obj instanceof v0 ? (v0) obj : null;
                if (v0Var != null) {
                    synchronized (v0Var) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof s50.y ? (s50.y) obj2 : null) != null) {
                            v0Var.b(this.f29879c);
                        }
                    }
                }
                this._heap = vVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.f29878b + ']';
    }
}
