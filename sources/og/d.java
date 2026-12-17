package og;

import com.huawei.hms.network.embedded.l9;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Runtime f32561f = Runtime.getRuntime();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f32562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f32563b = new byte[l9.f12755p];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32564c = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32566e = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f32565d = false;

    public d(InputStream inputStream) {
        this.f32562a = inputStream;
    }

    public final int a(int i11) {
        int i12 = this.f32564c;
        int i13 = 0;
        if (i11 <= i12) {
            int i14 = i12 - i11;
            this.f32564c = i14;
            byte[] bArr = this.f32563b;
            System.arraycopy(bArr, i11, bArr, 0, i14);
            return i11;
        }
        this.f32564c = 0;
        loop0: while (true) {
            while (i13 < i11) {
                InputStream inputStream = this.f32562a;
                int iSkip = (int) inputStream.skip(i11 - i13);
                if (iSkip > 0) {
                    i13 += iSkip;
                } else if (iSkip == 0) {
                    if (inputStream.read() == -1) {
                        break loop0;
                    }
                    i13++;
                }
            }
            break loop0;
        }
        return i13;
    }

    public final void b(int i11) throws IOException {
        byte[] bArr = this.f32563b;
        if (i11 > bArr.length) {
            int iMax = Math.max(bArr.length * 2, i11);
            Runtime runtime = f32561f;
            long jMaxMemory = runtime.maxMemory() - (runtime.totalMemory() - runtime.freeMemory());
            if (this.f32566e && iMax < jMaxMemory) {
                try {
                    byte[] bArr2 = new byte[iMax];
                    System.arraycopy(this.f32563b, 0, bArr2, 0, this.f32564c);
                    this.f32563b = bArr2;
                } catch (OutOfMemoryError unused) {
                    this.f32566e = false;
                }
            }
            i11 = Math.min(i11, this.f32563b.length);
        }
        while (true) {
            int i12 = this.f32564c;
            if (i12 >= i11) {
                return;
            }
            int i13 = this.f32562a.read(this.f32563b, i12, i11 - i12);
            if (i13 == -1) {
                this.f32565d = true;
                return;
            }
            this.f32564c += i13;
        }
    }
}
