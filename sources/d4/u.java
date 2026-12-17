package d4;

import j3.f0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f16522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f16523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f0 f16524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f16525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f16526e;

    public u(boolean z5, String str, int i11, byte[] bArr, int i12, int i13, byte[] bArr2) {
        byte b11 = 0;
        int i14 = 1;
        tc.b.e((i11 == 0) ^ (bArr2 == null));
        this.f16522a = z5;
        this.f16523b = str;
        this.f16525d = i11;
        this.f16526e = bArr2;
        if (str != null) {
            switch (str.hashCode()) {
                case 3046605:
                    if (!str.equals("cbc1")) {
                    }
                    break;
                case 3046671:
                    b11 = !str.equals("cbcs") ? (byte) -1 : (byte) 1;
                    break;
                case 3049879:
                    if (str.equals("cenc")) {
                        b11 = 2;
                    }
                    break;
                case 3049895:
                    if (str.equals("cens")) {
                        b11 = 3;
                    }
                    break;
                default:
                    break;
            }
            switch (b11) {
                case 0:
                case 1:
                    i14 = 2;
                    break;
                case 2:
                case 3:
                    break;
                default:
                    n2.a.u("Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
                    break;
            }
        }
        this.f16524c = new f0(i14, bArr, i12, i13);
    }
}
