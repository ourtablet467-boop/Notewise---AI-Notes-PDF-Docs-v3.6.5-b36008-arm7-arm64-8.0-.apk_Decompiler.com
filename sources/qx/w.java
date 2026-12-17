package qx;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class w implements com.google.common.util.concurrent.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ uc.c1 f37160b;

    public /* synthetic */ w(uc.c1 c1Var, int i11) {
        this.f37159a = i11;
        this.f37160b = c1Var;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.common.util.concurrent.n
    public final ListenableFuture apply(Object obj) {
        switch (this.f37159a) {
            case 0:
                com.yygg.note.app.api.dto.proto.r0 r0Var = (com.yygg.note.app.api.dto.proto.r0) obj;
                if (r0Var != null) {
                    this.f37160b.d(r0Var);
                }
                break;
            default:
                com.yygg.note.app.api.dto.proto.t0 t0Var = (com.yygg.note.app.api.dto.proto.t0) obj;
                if (t0Var != null) {
                    this.f37160b.d(t0Var);
                }
                break;
        }
        return com.google.common.util.concurrent.f0.f9436c;
    }
}
