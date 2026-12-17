package yn;

import java.util.Optional;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Optional f46587b;

    public /* synthetic */ j(Optional optional, int i11) {
        this.f46586a = i11;
        this.f46587b = optional;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        co.h hVar = (co.h) obj;
        switch (this.f46586a) {
            case 0:
                ((co.g) this.f46587b.get()).x(hVar.k());
                break;
            default:
                ((co.g) this.f46587b.get()).x(hVar.k());
                break;
        }
    }
}
