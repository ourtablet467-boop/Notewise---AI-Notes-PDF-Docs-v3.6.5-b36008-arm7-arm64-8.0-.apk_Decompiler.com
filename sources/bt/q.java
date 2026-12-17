package bt;

import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i0 f3599b;

    public /* synthetic */ q(i0 i0Var, int i11) {
        this.f3598a = i11;
        this.f3599b = i0Var;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        es.c cVar = (es.c) obj;
        switch (this.f3598a) {
            case 0:
                this.f3599b.i(cVar, false);
                break;
            default:
                this.f3599b.i(cVar, true);
                break;
        }
    }
}
