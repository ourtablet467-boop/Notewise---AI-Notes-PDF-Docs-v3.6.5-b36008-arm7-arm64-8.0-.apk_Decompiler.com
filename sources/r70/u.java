package r70;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class u extends Lambda implements d50.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f37940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f37941c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u(d dVar, int i11) {
        super(1);
        this.f37940b = i11;
        this.f37941c = dVar;
    }

    @Override // d50.a
    public final Object invoke(Object obj) {
        switch (this.f37940b) {
            case 0:
                this.f37941c.cancel();
                break;
            case 1:
                this.f37941c.cancel();
                break;
            default:
                this.f37941c.cancel();
                break;
        }
        return o40.w.f31517a;
    }
}
