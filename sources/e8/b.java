package e8;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements d, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f17964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f17965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile c f17966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile c f17967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17968e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17969f = 3;

    public b(Object obj, d dVar) {
        this.f17964a = obj;
        this.f17965b = dVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // e8.d, e8.c
    public final boolean a() {
        boolean z5;
        synchronized (this.f17964a) {
            try {
                z5 = this.f17966c.a() || this.f17967d.a();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z5;
    }

    @Override // e8.c
    public final boolean b(c cVar) {
        if (cVar instanceof b) {
            b bVar = (b) cVar;
            if (this.f17966c.b(bVar.f17966c) && this.f17967d.b(bVar.f17967d)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // e8.c
    public final void c() {
        synchronized (this.f17964a) {
            try {
                if (this.f17968e == 1) {
                    this.f17968e = 2;
                    this.f17966c.c();
                }
                if (this.f17969f == 1) {
                    this.f17969f = 2;
                    this.f17967d.c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // e8.c
    public final void clear() {
        synchronized (this.f17964a) {
            try {
                this.f17968e = 3;
                this.f17966c.clear();
                if (this.f17969f != 3) {
                    this.f17969f = 3;
                    this.f17967d.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // e8.d
    public final void d(c cVar) {
        synchronized (this.f17964a) {
            try {
                if (cVar.equals(this.f17967d)) {
                    this.f17969f = 5;
                    d dVar = this.f17965b;
                    if (dVar != null) {
                        dVar.d(this);
                    }
                    return;
                }
                this.f17968e = 5;
                if (this.f17969f != 1) {
                    this.f17969f = 1;
                    this.f17967d.h();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // e8.d
    public final boolean e(c cVar) {
        boolean z5;
        boolean zEquals;
        int i11;
        synchronized (this.f17964a) {
            d dVar = this.f17965b;
            z5 = false;
            if (dVar == null || dVar.e(this)) {
                if (this.f17968e != 5) {
                    zEquals = cVar.equals(this.f17966c);
                } else {
                    zEquals = cVar.equals(this.f17967d) && ((i11 = this.f17969f) == 4 || i11 == 5);
                }
                if (zEquals) {
                    z5 = true;
                }
            }
        }
        return z5;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // e8.c
    public final boolean f() {
        boolean z5;
        synchronized (this.f17964a) {
            try {
                z5 = this.f17968e == 3 && this.f17969f == 3;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z5;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // e8.d
    public final boolean g(c cVar) {
        boolean z5;
        synchronized (this.f17964a) {
            d dVar = this.f17965b;
            z5 = dVar == null || dVar.g(this);
        }
        return z5;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // e8.d
    public final d getRoot() {
        d root;
        synchronized (this.f17964a) {
            try {
                d dVar = this.f17965b;
                root = dVar != null ? dVar.getRoot() : this;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return root;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // e8.c
    public final void h() {
        synchronized (this.f17964a) {
            try {
                if (this.f17968e != 1) {
                    this.f17968e = 1;
                    this.f17966c.h();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // e8.d
    public final void i(c cVar) {
        synchronized (this.f17964a) {
            try {
                if (cVar.equals(this.f17966c)) {
                    this.f17968e = 4;
                } else if (cVar.equals(this.f17967d)) {
                    this.f17969f = 4;
                }
                d dVar = this.f17965b;
                if (dVar != null) {
                    dVar.i(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // e8.c
    public final boolean isRunning() {
        boolean z5;
        synchronized (this.f17964a) {
            try {
                z5 = true;
                if (this.f17968e != 1 && this.f17969f != 1) {
                    z5 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z5;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // e8.c
    public final boolean j() {
        boolean z5;
        synchronized (this.f17964a) {
            try {
                z5 = this.f17968e == 4 || this.f17969f == 4;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z5;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0023  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // e8.d
    public final boolean k(c cVar) {
        boolean z5;
        synchronized (this.f17964a) {
            d dVar = this.f17965b;
            if (dVar != null && !dVar.k(this)) {
                z5 = false;
            } else if (cVar.equals(this.f17966c)) {
                z5 = true;
            } else {
                z5 = false;
            }
        }
        return z5;
    }
}
