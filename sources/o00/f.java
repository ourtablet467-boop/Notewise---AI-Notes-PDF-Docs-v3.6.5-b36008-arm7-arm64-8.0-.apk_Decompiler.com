package o00;

import f00.l0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0 f31260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f31261c;

    public /* synthetic */ f(b bVar, l0 l0Var, int i11) {
        this.f31259a = i11;
        this.f31261c = bVar;
        this.f31260b = l0Var;
    }

    @Override // f00.l0
    public final void a(f00.m mVar) {
        switch (this.f31259a) {
            case 0:
                this.f31260b.a(mVar);
                ((g) this.f31261c).f31263b.a(mVar);
                break;
            default:
                t tVar = (t) this.f31261c;
                tVar.f31309d = mVar;
                if (!tVar.f31308c) {
                    this.f31260b.a(mVar);
                }
                break;
        }
    }
}
