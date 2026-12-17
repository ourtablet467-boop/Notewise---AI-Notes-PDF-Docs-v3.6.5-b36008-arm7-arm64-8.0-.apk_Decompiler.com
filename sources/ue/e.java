package ue;

import java.math.RoundingMode;
import java.util.Arrays;
import oa.y0;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[][] f41378c = {new byte[]{0, 0}, new byte[]{-128, 0}, new byte[]{MessagePack.Code.NIL, 0}, new byte[]{MessagePack.Code.NEGFIXINT_PREFIX, 0}, new byte[]{-16, 0}, new byte[]{-8, 0}, new byte[]{-4, 0}, new byte[]{-2, 0}, new byte[]{-1, 0}, new byte[]{-1, -128}, new byte[]{-1, MessagePack.Code.NIL}};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f41379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41380b;

    public final void a(int i11) {
        int i12 = i11 + this.f41380b;
        byte[] bArr = this.f41379a;
        if (i12 <= bArr.length) {
            return;
        }
        int length = bArr.length * 2;
        if (length >= i12) {
            i12 = length;
        }
        this.f41379a = Arrays.copyOf(bArr, i12);
    }

    public final void b(byte b11) {
        if (b11 == 0) {
            d((byte) 0);
            d((byte) -1);
        } else if (b11 != -1) {
            d(b11);
        } else {
            d((byte) -1);
            d((byte) 0);
        }
    }

    public final void c(byte b11) {
        if (b11 == 0) {
            e((byte) 0);
            e((byte) -1);
        } else if (b11 != -1) {
            e(b11);
        } else {
            e((byte) -1);
            e((byte) 0);
        }
    }

    public final void d(byte b11) {
        a(1);
        byte[] bArr = this.f41379a;
        int i11 = this.f41380b;
        this.f41380b = i11 + 1;
        bArr[i11] = b11;
    }

    public final void e(byte b11) {
        a(1);
        byte[] bArr = this.f41379a;
        int i11 = this.f41380b;
        this.f41380b = i11 + 1;
        bArr[i11] = (byte) (~b11);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void f(long j11) {
        int i11;
        long j12 = j11 < 0 ? ~j11 : j11;
        byte[][] bArr = f41378c;
        if (j12 < 64) {
            a(1);
            byte[] bArr2 = this.f41379a;
            int i12 = this.f41380b;
            this.f41380b = i12 + 1;
            bArr2[i12] = (byte) (j11 ^ ((long) bArr[1][0]));
            return;
        }
        if (j12 < 0) {
            j12 = ~j12;
        }
        int iNumberOfLeadingZeros = 65 - Long.numberOfLeadingZeros(j12);
        RoundingMode roundingMode = RoundingMode.UP;
        int iA = y0.a(iNumberOfLeadingZeros, 7);
        a(iA);
        if (iA < 2) {
            throw new AssertionError(String.format("Invalid length (%d) returned by signedNumLength", Integer.valueOf(iA)));
        }
        byte b11 = j11 < 0 ? (byte) -1 : (byte) 0;
        int i13 = this.f41380b;
        if (iA == 10) {
            i11 = i13 + 2;
            byte[] bArr3 = this.f41379a;
            bArr3[i13] = b11;
            bArr3[i13 + 1] = b11;
        } else if (iA == 9) {
            i11 = i13 + 1;
            this.f41379a[i13] = b11;
        } else {
            i11 = i13;
        }
        for (int i14 = (iA - 1) + i13; i14 >= i11; i14--) {
            this.f41379a[i14] = (byte) (255 & j11);
            j11 >>= 8;
        }
        byte[] bArr4 = this.f41379a;
        int i15 = this.f41380b;
        byte b12 = bArr4[i15];
        byte[] bArr5 = bArr[iA];
        bArr4[i15] = (byte) (b12 ^ bArr5[0]);
        int i16 = i15 + 1;
        bArr4[i16] = (byte) (bArr5[1] ^ bArr4[i16]);
        this.f41380b = i15 + iA;
    }
}
