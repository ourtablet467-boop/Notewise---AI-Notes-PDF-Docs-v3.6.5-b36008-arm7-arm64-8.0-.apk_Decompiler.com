package xq;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements com.google.common.util.concurrent.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t f45350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ yq.f f45351c;

    public /* synthetic */ e(t tVar, yq.f fVar, int i11) {
        this.f45349a = i11;
        this.f45350b = tVar;
        this.f45351c = fVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.common.util.concurrent.n
    public final ListenableFuture apply(Object obj) {
        switch (this.f45349a) {
            case 0:
                t tVar = this.f45350b;
                tVar.getClass();
                return tVar.j(this.f45351c.d());
            default:
                return this.f45350b.B(this.f45351c, false);
        }
    }
}
