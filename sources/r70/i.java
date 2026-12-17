package r70;

import java.util.concurrent.CompletableFuture;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends CompletableFuture {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0 f37853b;

    public i(b0 b0Var) {
        this.f37853b = b0Var;
    }

    @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
    public final boolean cancel(boolean z5) {
        if (z5) {
            this.f37853b.cancel();
        }
        return super.cancel(z5);
    }
}
