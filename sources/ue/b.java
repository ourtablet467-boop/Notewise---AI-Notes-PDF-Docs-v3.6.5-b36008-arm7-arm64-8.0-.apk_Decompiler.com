package ue;

import java.math.RoundingMode;
import oa.y0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f41373b;

    public /* synthetic */ b(c cVar, int i11) {
        this.f41372a = i11;
        this.f41373b = cVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void a(double d11) {
        switch (this.f41372a) {
            case 0:
                e eVar = this.f41373b.f41374a;
                long jDoubleToLongBits = Double.doubleToLongBits(d11);
                long j11 = jDoubleToLongBits ^ (jDoubleToLongBits < 0 ? -1L : Long.MIN_VALUE);
                int iNumberOfLeadingZeros = 64 - Long.numberOfLeadingZeros(j11);
                RoundingMode roundingMode = RoundingMode.UP;
                int iA = y0.a(iNumberOfLeadingZeros, 8);
                eVar.a(iA + 1);
                byte[] bArr = eVar.f41379a;
                int i11 = eVar.f41380b;
                int i12 = i11 + 1;
                eVar.f41380b = i12;
                bArr[i11] = (byte) iA;
                int i13 = (i12 + iA) - 1;
                while (true) {
                    int i14 = eVar.f41380b;
                    if (i13 < i14) {
                        eVar.f41380b = i14 + iA;
                    } else {
                        eVar.f41379a[i13] = (byte) (255 & j11);
                        j11 >>>= 8;
                        i13--;
                    }
                    break;
                }
                break;
            default:
                e eVar2 = this.f41373b.f41374a;
                long jDoubleToLongBits2 = Double.doubleToLongBits(d11);
                long j12 = jDoubleToLongBits2 ^ (jDoubleToLongBits2 < 0 ? -1L : Long.MIN_VALUE);
                int iNumberOfLeadingZeros2 = 64 - Long.numberOfLeadingZeros(j12);
                RoundingMode roundingMode2 = RoundingMode.UP;
                int iA2 = y0.a(iNumberOfLeadingZeros2, 8);
                eVar2.a(iA2 + 1);
                byte[] bArr2 = eVar2.f41379a;
                int i15 = eVar2.f41380b;
                int i16 = i15 + 1;
                eVar2.f41380b = i16;
                bArr2[i15] = (byte) (~iA2);
                int i17 = (i16 + iA2) - 1;
                while (true) {
                    int i18 = eVar2.f41380b;
                    if (i17 < i18) {
                        eVar2.f41380b = i18 + iA2;
                    } else {
                        eVar2.f41379a[i17] = (byte) (~(255 & j12));
                        j12 >>>= 8;
                        i17--;
                    }
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void b() {
        switch (this.f41372a) {
            case 0:
                e eVar = this.f41373b.f41374a;
                eVar.d((byte) -1);
                eVar.d((byte) -1);
                break;
            default:
                e eVar2 = this.f41373b.f41374a;
                eVar2.e((byte) -1);
                eVar2.e((byte) -1);
                break;
        }
    }

    public final void c(long j11) {
        switch (this.f41372a) {
            case 0:
                this.f41373b.f41374a.f(j11);
                break;
            default:
                this.f41373b.f41374a.f(~j11);
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void d(String str) {
        switch (this.f41372a) {
            case 0:
                e eVar = this.f41373b.f41374a;
                int length = str.length();
                int i11 = 0;
                while (i11 < length) {
                    char cCharAt = str.charAt(i11);
                    if (cCharAt < 128) {
                        eVar.b((byte) cCharAt);
                    } else if (cCharAt < 2048) {
                        eVar.b((byte) ((cCharAt >>> 6) | 960));
                        eVar.b((byte) ((cCharAt & '?') | 128));
                    } else if (cCharAt < 55296 || 57343 < cCharAt) {
                        eVar.b((byte) ((cCharAt >>> '\f') | 480));
                        eVar.b((byte) (((cCharAt >>> 6) & 63) | 128));
                        eVar.b((byte) ((cCharAt & '?') | 128));
                    } else {
                        int iCodePointAt = Character.codePointAt(str, i11);
                        i11++;
                        eVar.b((byte) ((iCodePointAt >>> 18) | 240));
                        eVar.b((byte) (((iCodePointAt >>> 12) & 63) | 128));
                        eVar.b((byte) (((iCodePointAt >>> 6) & 63) | 128));
                        eVar.b((byte) ((iCodePointAt & 63) | 128));
                    }
                    i11++;
                }
                eVar.d((byte) 0);
                eVar.d((byte) 1);
                break;
            default:
                e eVar2 = this.f41373b.f41374a;
                int length2 = str.length();
                int i12 = 0;
                while (i12 < length2) {
                    char cCharAt2 = str.charAt(i12);
                    if (cCharAt2 < 128) {
                        eVar2.c((byte) cCharAt2);
                    } else if (cCharAt2 < 2048) {
                        eVar2.c((byte) ((cCharAt2 >>> 6) | 960));
                        eVar2.c((byte) ((cCharAt2 & '?') | 128));
                    } else if (cCharAt2 < 55296 || 57343 < cCharAt2) {
                        eVar2.c((byte) ((cCharAt2 >>> '\f') | 480));
                        eVar2.c((byte) (((cCharAt2 >>> 6) & 63) | 128));
                        eVar2.c((byte) ((cCharAt2 & '?') | 128));
                    } else {
                        int iCodePointAt2 = Character.codePointAt(str, i12);
                        i12++;
                        eVar2.c((byte) ((iCodePointAt2 >>> 18) | 240));
                        eVar2.c((byte) (((iCodePointAt2 >>> 12) & 63) | 128));
                        eVar2.c((byte) (((iCodePointAt2 >>> 6) & 63) | 128));
                        eVar2.c((byte) ((iCodePointAt2 & 63) | 128));
                    }
                    i12++;
                }
                eVar2.e((byte) 0);
                eVar2.e((byte) 1);
                break;
        }
    }
}
