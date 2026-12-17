package m8;

import java.nio.ByteBuffer;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f28581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteBuffer f28582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public short f28584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public short f28585e;

    public b() {
        this.f28583c = -1;
        this.f28581a = a.f28573j;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final void a() {
        int i11 = this.f28583c;
        if (i11 >= 0) {
            if (i11 > this.f28582b.position()) {
                throw new IllegalStateException("Internal error: last_instruction_start past end of instructions_and_sizes in unGetInstruction");
            }
            this.f28582b.position(this.f28583c);
            if (this.f28584d != 256 && this.f28585e != 256) {
                throw new IllegalStateException("Internal error: two pending instructions in a row in unGetInstruction");
            }
            this.f28584d = this.f28585e;
        }
    }

    public b(a aVar, short s4) {
        String str;
        int i11;
        this.f28583c = -1;
        c70.a aVar2 = a.f28572i;
        byte[] bArr = aVar.f28575c;
        byte[] bArr2 = aVar.f28578f;
        byte[] bArr3 = aVar.f28576d;
        byte[] bArr4 = aVar.f28574b;
        int i12 = s4 + 4;
        boolean[] zArr = new boolean[259];
        for (int i13 = 0; i13 < i12; i13++) {
            zArr[i13] = false;
        }
        boolean z5 = true;
        for (int i14 = 0; i14 < 256; i14++) {
            z5 = a.a(i14, (short) (bArr[i14] & MessagePack.Code.EXT_TIMESTAMP), (short) (aVar.f28577e[i14] & MessagePack.Code.EXT_TIMESTAMP), (short) (aVar.f28579g[i14] & MessagePack.Code.EXT_TIMESTAMP), s4, "second") && (a.a(i14, (short) (bArr4[i14] & MessagePack.Code.EXT_TIMESTAMP), (short) (bArr3[i14] & MessagePack.Code.EXT_TIMESTAMP), (short) (bArr2[i14] & MessagePack.Code.EXT_TIMESTAMP), s4, "first") && z5);
            if (bArr3[i14] == 0 && bArr[i14] == 0 && (i11 = (bArr4[i14] & MessagePack.Code.EXT_TIMESTAMP) + (bArr2[i14] & MessagePack.Code.EXT_TIMESTAMP)) < i12) {
                zArr[i11] = true;
            }
        }
        for (int i15 = 0; i15 < i12; i15++) {
            if (i15 != 0 && !zArr[i15]) {
                if (i15 >= 3) {
                    aVar2.f(Integer.valueOf(i15 - 3), "VCDiff: Bad code table; there is no opcode for inst COPY, size 0, mode {}");
                } else {
                    if (i15 == 0) {
                        str = "NOOP";
                    } else if (i15 == 1) {
                        str = "ADD";
                    } else if (i15 == 2) {
                        str = "RUN";
                    } else if (i15 != 3) {
                        str = "";
                    } else {
                        str = "COPY";
                    }
                    aVar2.f(str, "VCDiff: Bad code table; there is no opcode for inst {}, size -,  mode 0");
                }
                z5 = false;
            }
        }
        if (z5) {
            this.f28581a = aVar;
            return;
        }
        throw new IllegalArgumentException("Invalid code table data.");
    }
}
