package l70;

import na.f0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f27250b = null;

    public c(int i11) {
        boolean z5 = true;
        if (i11 != 3 && i11 != 1) {
            z5 = false;
        }
        f0.a("Illegal data type for TensorImage: Only FLOAT32 and UINT8 are accepted", z5);
        this.f27249a = i11;
    }
}
