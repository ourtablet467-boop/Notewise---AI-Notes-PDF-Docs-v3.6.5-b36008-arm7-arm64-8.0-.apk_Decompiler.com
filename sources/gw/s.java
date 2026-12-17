package gw;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s implements com.google.common.util.concurrent.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t f20850b;

    public /* synthetic */ s(t tVar, int i11) {
        this.f20849a = i11;
        this.f20850b = tVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.common.util.concurrent.n
    public final ListenableFuture apply(Object obj) {
        switch (this.f20849a) {
            case 0:
                return this.f20850b.H();
            default:
                t tVar = this.f20850b;
                tVar.f20857h = -1;
                tVar.f20856g = null;
                return tVar.H();
        }
    }
}
