package n9;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m extends l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f29965c;

    public m(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f29965c = bArr;
    }

    @Override // n9.l
    public final byte[] M() {
        return this.f29965c;
    }
}
