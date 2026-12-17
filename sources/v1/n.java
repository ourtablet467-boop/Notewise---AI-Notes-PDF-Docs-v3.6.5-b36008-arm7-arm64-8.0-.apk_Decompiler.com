package v1;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f42007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f42008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f42009d;

    public /* synthetic */ n(r rVar, k kVar, int i11) {
        this.f42007b = i11;
        this.f42008c = rVar;
        this.f42009d = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f42007b) {
            case 0:
                r this$0 = this.f42008c;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                k callbacks = this.f42009d;
                Intrinsics.checkNotNullParameter(callbacks, "$callbacks");
                this$0.f42029h.add(callbacks);
                w1.b bVar = this$0.f42026e;
                if (bVar != null) {
                    callbacks.b(bVar);
                }
                break;
            default:
                r this$1 = this.f42008c;
                Intrinsics.checkNotNullParameter(this$1, "this$0");
                k callbacks2 = this.f42009d;
                Intrinsics.checkNotNullParameter(callbacks2, "$callbacks");
                this$1.f42029h.remove(callbacks2);
                break;
        }
    }
}
