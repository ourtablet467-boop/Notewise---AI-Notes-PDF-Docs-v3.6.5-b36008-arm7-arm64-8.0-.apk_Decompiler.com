package yn;

import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ co.g f46715b;

    public /* synthetic */ q(co.g gVar, int i11) {
        this.f46714a = i11;
        this.f46715b = gVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        co.h hVar = (co.h) obj;
        switch (this.f46714a) {
            case 0:
                this.f46715b.x(hVar.k());
                break;
            case 1:
                this.f46715b.x(hVar.k());
                break;
            case 2:
                this.f46715b.x(hVar.k());
                break;
            case 3:
                this.f46715b.x(hVar.k());
                break;
            default:
                this.f46715b.x(hVar.k());
                break;
        }
    }
}
