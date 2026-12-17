package ag;

import cg.j;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f383d;

    public /* synthetic */ f(g gVar, j jVar, int i11) {
        this.f381b = i11;
        this.f382c = gVar;
        this.f383d = jVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f381b) {
            case 0:
                j jVar = this.f383d;
                g gVar = this.f382c;
                dg.d dVarB = gVar.b(jVar);
                if (dVarB != null) {
                    gVar.f386b.add(dVarB);
                }
                break;
            default:
                j jVar2 = this.f383d;
                g gVar2 = this.f382c;
                dg.d dVarB2 = gVar2.b(jVar2);
                if (dVarB2 != null) {
                    gVar2.f386b.add(dVarB2);
                }
                break;
        }
    }
}
