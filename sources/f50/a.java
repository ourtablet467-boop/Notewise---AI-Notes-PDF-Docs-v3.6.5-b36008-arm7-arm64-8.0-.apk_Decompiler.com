package f50;

import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a extends d {
    @Override // f50.d
    public final int a(int i11) {
        return ((-i11) >> 31) & (e().nextInt() >>> (32 - i11));
    }

    @Override // f50.d
    public final int b() {
        return e().nextInt();
    }

    @Override // f50.d
    public final long c() {
        return e().nextLong();
    }

    public abstract Random e();
}
