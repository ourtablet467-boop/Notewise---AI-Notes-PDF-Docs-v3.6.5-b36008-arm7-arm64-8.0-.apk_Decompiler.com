package q4;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f36277f = {0, 0, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f36278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f36282e;

    public final void a(byte[] bArr, int i11, int i12) {
        if (this.f36278a) {
            int i13 = i12 - i11;
            byte[] bArr2 = this.f36282e;
            int length = bArr2.length;
            int i14 = this.f36280c + i13;
            if (length < i14) {
                this.f36282e = Arrays.copyOf(bArr2, i14 * 2);
            }
            System.arraycopy(bArr, i11, this.f36282e, this.f36280c, i13);
            this.f36280c += i13;
        }
    }
}
