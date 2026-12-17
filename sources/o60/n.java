package o60;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class n extends t60.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r60.o f31621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f31622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31623c;

    public n(r60.o oVar) {
        this.f31621a = oVar;
    }

    @Override // t60.a
    public final boolean b(r60.a aVar) {
        if (!(aVar instanceof r60.p)) {
            return false;
        }
        if (this.f31622b && this.f31623c == 1) {
            this.f31621a.f37790g = false;
            this.f31622b = false;
        }
        return true;
    }

    @Override // t60.a
    public final r60.a d() {
        return this.f31621a;
    }

    @Override // t60.a
    public final boolean e() {
        return true;
    }

    @Override // t60.a
    public final nc.c g(f fVar) {
        if (fVar.f31570h) {
            this.f31622b = true;
            this.f31623c = 0;
        } else if (this.f31622b) {
            this.f31623c++;
        }
        return nc.c.a(fVar.f31564b);
    }
}
