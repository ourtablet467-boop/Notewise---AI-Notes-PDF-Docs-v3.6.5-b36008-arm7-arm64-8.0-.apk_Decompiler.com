package h00;

import java.net.ProxySelector;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class z0 implements tc.b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21501b;

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f21501b) {
            case 0:
                return new tc.a0();
            default:
                return ProxySelector.getDefault();
        }
    }
}
