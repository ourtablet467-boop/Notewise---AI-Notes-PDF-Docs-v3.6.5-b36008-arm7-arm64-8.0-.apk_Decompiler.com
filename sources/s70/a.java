package s70;

import com.google.common.util.concurrent.d;
import r70.b0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b0 f39067f;

    public a(b0 b0Var) {
        this.f39067f = b0Var;
    }

    @Override // com.google.common.util.concurrent.d
    public final void s() {
        this.f39067f.cancel();
    }
}
