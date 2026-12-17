package la;

import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends OutputStream {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f27273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f27274c;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.OutputStream
    public final void write(int i11) {
        switch (this.f27273b) {
            case 0:
                this.f27274c++;
                break;
            case 1:
                this.f27274c++;
                break;
            case 2:
                this.f27274c++;
                break;
            case 3:
                this.f27274c++;
                break;
            default:
                this.f27274c++;
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        switch (this.f27273b) {
            case 0:
                this.f27274c += (long) bArr.length;
                break;
            case 1:
                this.f27274c += (long) bArr.length;
                break;
            case 2:
                this.f27274c += (long) bArr.length;
                break;
            case 3:
                this.f27274c += (long) bArr.length;
                break;
            default:
                this.f27274c += (long) bArr.length;
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 5, instructions: 6 */
    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i11, int i12) {
        int length;
        int i13;
        int length2;
        int i14;
        int length3;
        int i15;
        int length4;
        int i16;
        int i17;
        switch (this.f27273b) {
            case 0:
                if (i11 >= 0 && i11 <= (length = bArr.length) && i12 >= 0 && (i13 = i11 + i12) <= length && i13 >= 0) {
                    this.f27274c += (long) i12;
                    return;
                }
                throw new IndexOutOfBoundsException();
            case 1:
                if (i11 >= 0 && i11 <= (length2 = bArr.length) && i12 >= 0 && (i14 = i11 + i12) <= length2 && i14 >= 0) {
                    this.f27274c += (long) i12;
                    return;
                }
                throw new IndexOutOfBoundsException();
            case 2:
                if (i11 >= 0 && i11 <= (length3 = bArr.length) && i12 >= 0 && (i15 = i11 + i12) <= length3 && i15 >= 0) {
                    this.f27274c += (long) i12;
                    return;
                }
                throw new IndexOutOfBoundsException();
            case 3:
                if (i11 >= 0 && i11 <= (length4 = bArr.length) && i12 >= 0 && (i16 = i11 + i12) <= length4 && i16 >= 0) {
                    this.f27274c += (long) i12;
                    return;
                }
                throw new IndexOutOfBoundsException();
            default:
                if (i11 < 0 || i11 > bArr.length || i12 < 0 || (i17 = i11 + i12) > bArr.length || i17 < 0) {
                    throw new IndexOutOfBoundsException();
                }
                this.f27274c += (long) i12;
                return;
        }
    }
}
