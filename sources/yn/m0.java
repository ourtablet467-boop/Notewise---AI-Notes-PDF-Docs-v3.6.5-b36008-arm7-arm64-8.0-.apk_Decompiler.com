package yn;

import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ uc.j1 f46649b;

    public /* synthetic */ m0(uc.j1 j1Var, int i11) {
        this.f46648a = i11;
        this.f46649b = j1Var;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f46648a) {
            case 0:
                String strB = iy.a.b();
                this.f46649b.c(((co.h) obj).k(), strB);
                break;
            case 1:
                co.d dVar = (co.d) obj;
                if (dVar.j() != null) {
                    this.f46649b.c(dVar.h(), dVar.j());
                }
                break;
            case 2:
                co.j jVar = (co.j) obj;
                if (jVar.j() != null) {
                    this.f46649b.c(jVar.h(), jVar.j());
                }
                break;
            case 3:
                co.r rVar = (co.r) obj;
                if (rVar.k() != null) {
                    this.f46649b.c(rVar.h(), rVar.k());
                }
                break;
            default:
                this.f46649b.c(((co.h) obj).k(), iy.a.b());
                break;
        }
    }
}
