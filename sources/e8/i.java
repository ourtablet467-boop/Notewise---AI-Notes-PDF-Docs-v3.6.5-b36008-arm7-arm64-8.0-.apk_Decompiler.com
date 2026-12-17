package e8;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i implements d, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f18002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f18003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile h f18004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile c f18005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f18006e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f18007f = 3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f18008g;

    public i(Object obj, d dVar) {
        this.f18003b = obj;
        this.f18002a = dVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // e8.d, e8.c
    public final boolean a() {
        boolean z5;
        synchronized (this.f18003b) {
            try {
                z5 = this.f18005d.a() || this.f18004c.a();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z5;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002b  */
    /* JADX WARN: Code duplicated, block: B:16:0x0031  */
    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:19:0x0041  */
    @Override // e8.c
    public final boolean b(c cVar) {
        if (cVar instanceof i) {
            i iVar = (i) cVar;
            if (this.f18004c == null) {
                if (iVar.f18004c == null) {
                    if (this.f18005d == null) {
                        if (iVar.f18005d == null) {
                            return true;
                        }
                    } else if (this.f18005d.b(iVar.f18005d)) {
                        return true;
                    }
                }
            } else if (this.f18004c.b(iVar.f18004c)) {
                if (this.f18005d == null) {
                    if (iVar.f18005d == null) {
                        return true;
                    }
                } else if (this.f18005d.b(iVar.f18005d)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // e8.c
    public final void c() {
        synchronized (this.f18003b) {
            try {
                if (!df.f.b(this.f18007f)) {
                    this.f18007f = 2;
                    this.f18005d.c();
                }
                if (!df.f.b(this.f18006e)) {
                    this.f18006e = 2;
                    this.f18004c.c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // e8.c
    public final void clear() {
        synchronized (this.f18003b) {
            this.f18008g = false;
            this.f18006e = 3;
            this.f18007f = 3;
            this.f18005d.clear();
            this.f18004c.clear();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // e8.d
    public final void d(c cVar) {
        synchronized (this.f18003b) {
            try {
                if (!cVar.equals(this.f18004c)) {
                    this.f18007f = 5;
                    return;
                }
                this.f18006e = 5;
                d dVar = this.f18002a;
                if (dVar != null) {
                    dVar.d(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002d  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // e8.d
    public final boolean e(c cVar) {
        boolean z5;
        synchronized (this.f18003b) {
            try {
                d dVar = this.f18002a;
                if (dVar != null && !dVar.e(this)) {
                    z5 = false;
                } else if (!cVar.equals(this.f18004c) || a()) {
                    z5 = false;
                } else {
                    z5 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z5;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // e8.c
    public final boolean f() {
        boolean z5;
        synchronized (this.f18003b) {
            z5 = this.f18006e == 3;
        }
        return z5;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0029  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // e8.d
    public final boolean g(c cVar) {
        boolean z5;
        synchronized (this.f18003b) {
            try {
                d dVar = this.f18002a;
                if (dVar != null && !dVar.g(this)) {
                    z5 = false;
                } else if (cVar.equals(this.f18004c) || this.f18006e != 4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z5;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // e8.d
    public final d getRoot() {
        d root;
        synchronized (this.f18003b) {
            try {
                d dVar = this.f18002a;
                root = dVar != null ? dVar.getRoot() : this;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return root;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // e8.c
    public final void h() {
        synchronized (this.f18003b) {
            try {
                this.f18008g = true;
                try {
                    if (this.f18006e != 4 && this.f18007f != 1) {
                        this.f18007f = 1;
                        this.f18005d.h();
                    }
                    if (this.f18008g && this.f18006e != 1) {
                        this.f18006e = 1;
                        this.f18004c.h();
                    }
                    this.f18008g = false;
                } catch (Throwable th2) {
                    this.f18008g = false;
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // e8.d
    public final void i(c cVar) {
        synchronized (this.f18003b) {
            try {
                if (cVar.equals(this.f18005d)) {
                    this.f18007f = 4;
                    return;
                }
                this.f18006e = 4;
                d dVar = this.f18002a;
                if (dVar != null) {
                    dVar.i(this);
                }
                if (!df.f.b(this.f18007f)) {
                    this.f18005d.clear();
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
        synchronized (this.f18003b) {
            z5 = true;
            if (this.f18006e != 1) {
                z5 = false;
            }
        }
        return z5;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // e8.c
    public final boolean j() {
        boolean z5;
        synchronized (this.f18003b) {
            z5 = this.f18006e == 4;
        }
        return z5;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002d  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // e8.d
    public final boolean k(c cVar) {
        boolean z5;
        synchronized (this.f18003b) {
            try {
                d dVar = this.f18002a;
                if (dVar != null && !dVar.k(this)) {
                    z5 = false;
                } else if (!cVar.equals(this.f18004c) || this.f18006e == 2) {
                    z5 = false;
                } else {
                    z5 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z5;
    }
}
