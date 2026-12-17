package ag;

import cg.j;
import dg.k;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f364d;

    public /* synthetic */ a(b bVar, j jVar, int i11) {
        this.f362b = i11;
        this.f363c = bVar;
        this.f364d = jVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f362b) {
            case 0:
                j jVar = this.f364d;
                b bVar = this.f363c;
                k kVarB = bVar.b(jVar);
                if (kVarB != null) {
                    bVar.f367a.add(kVarB);
                }
                break;
            default:
                j jVar2 = this.f364d;
                b bVar2 = this.f363c;
                k kVarB2 = bVar2.b(jVar2);
                if (kVarB2 != null) {
                    bVar2.f367a.add(kVarB2);
                }
                break;
        }
    }
}
