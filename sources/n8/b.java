package n8;

import com.huawei.hms.feature.dynamic.ModuleCopy;
import java.nio.ByteBuffer;
import java.util.zip.Adler32;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends Adler32 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile int f29930a;

    @Override // java.util.zip.Adler32, java.util.zip.Checksum
    public final long getValue() {
        int value = (int) super.getValue();
        int i11 = ((65535 & value) - 1) % 65521;
        int i12 = ((value >>> 16) - this.f29930a) % 65521;
        if (i12 < 0) {
            i12 += 65521;
        }
        if (i11 < 0) {
            i11 += 65521;
        }
        return ((long) ((i12 << 16) | i11)) & 4294967295L;
    }

    @Override // java.util.zip.Adler32, java.util.zip.Checksum
    public final void reset() {
        super.reset();
        this.f29930a = 0;
    }

    @Override // java.util.zip.Adler32, java.util.zip.Checksum
    public final void update(int i11) {
        super.update(i11);
        this.f29930a = (int) ((((long) this.f29930a) + ((long) 1)) % 65521);
    }

    @Override // java.util.zip.Adler32, java.util.zip.Checksum
    public final void update(byte[] bArr, int i11, int i12) {
        super.update(bArr, i11, i12);
        this.f29930a = (int) ((((long) this.f29930a) + ((long) i12)) % 65521);
    }

    @Override // java.util.zip.Adler32, java.util.zip.Checksum
    public final void update(byte[] bArr) {
        super.update(bArr);
        this.f29930a = (int) ((((long) this.f29930a) + ((long) bArr.length)) % 65521);
    }

    @Override // java.util.zip.Adler32, java.util.zip.Checksum
    public final void update(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[ModuleCopy.f10510b];
        while (true) {
            int iMin = Math.min(ModuleCopy.f10510b, byteBuffer.remaining());
            if (iMin <= 0) {
                return;
            }
            byteBuffer.get(bArr, 0, iMin);
            update(bArr, 0, iMin);
        }
    }
}
