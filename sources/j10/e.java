package j10;

import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e[] f24454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f24455d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f24457b;

    static {
        e[] eVarArr = new e[256];
        for (int i11 = 0; i11 < 256; i11++) {
            eVarArr[i11] = new e((byte) i11);
        }
        f24454c = eVarArr;
        f24455d = eVarArr[0];
    }

    public e(byte b11) {
        int i11 = b11 & MessagePack.Code.EXT_TIMESTAMP;
        char[] cArr = g10.e.f19841a;
        this.f24456a = new String(new char[]{cArr[i11], cArr[i11 | 256]});
        this.f24457b = b11;
    }

    public final String toString() {
        return this.f24456a;
    }
}
