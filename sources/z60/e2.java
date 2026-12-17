package z60;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class e2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final w70.b f47505e = new w70.b(0, 0, 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static float f47506f = -1.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static float f47507g = 0.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f47508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f47509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m8.e f47510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public w70.b f47511d;

    public e2(h hVar, float f10) {
        m8.e eVar = new m8.e();
        eVar.f28602a = 0;
        eVar.f28603b = 0;
        eVar.f28604c = 0;
        eVar.f28605d = 0;
        this.f47510c = eVar;
        this.f47511d = null;
        this.f47508a = hVar;
        float f11 = f47506f;
        f10 = f11 != -1.0f ? f11 : f10;
        float f12 = f47507g;
        if (f12 != 0.0f) {
            this.f47509b = Math.abs(f12) * f10;
        } else {
            this.f47509b = f10;
        }
        m8.e eVar2 = this.f47510c;
        int i11 = (int) (f10 * 0.18f);
        eVar2.f28602a += i11;
        eVar2.f28604c += i11;
        eVar2.f28603b += i11;
        eVar2.f28605d += i11;
    }

    public final void a(w70.a aVar) {
        aVar.getClass();
        y70.a aVarD = aVar.d();
        w70.b bVarB = aVar.b();
        float f10 = this.f47509b;
        double d11 = f10;
        aVar.e(d11, d11);
        w70.b bVar = this.f47511d;
        if (bVar != null) {
            aVar.f(bVar);
        } else {
            aVar.f(f47505e);
        }
        m8.e eVar = this.f47510c;
        float f11 = eVar.f28603b / f10;
        float f12 = eVar.f28602a / f10;
        h hVar = this.f47508a;
        hVar.c(aVar, f11, f12 + hVar.f47547e);
        aVar.h(aVarD);
        aVar.f(bVarB);
    }
}
