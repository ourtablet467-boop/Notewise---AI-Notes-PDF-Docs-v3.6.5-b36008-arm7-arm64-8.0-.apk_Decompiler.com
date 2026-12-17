package pt;

import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ mu.d f35612b;

    public /* synthetic */ b(mu.d dVar, int i11) {
        this.f35611a = i11;
        this.f35612b = dVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f35611a) {
            case 0:
                ((wt.b) obj).p(this.f35612b);
                break;
            default:
                ((wt.b) obj).p(this.f35612b);
                break;
        }
    }
}
