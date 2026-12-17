package w60;

import java.io.IOException;
import java.util.Arrays;
import org.msgpack.core.MessagePacker;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends b implements v60.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f44079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f44080c;

    public i(byte b11, byte[] bArr) {
        this.f44079b = b11;
        this.f44080c = bArr;
    }

    @Override // v60.i
    public final void a(MessagePacker messagePacker) throws IOException {
        byte[] bArr = this.f44080c;
        messagePacker.packExtensionTypeHeader(this.f44079b, bArr.length);
        messagePacker.writePayload(bArr);
    }

    @Override // v60.i
    public final String b() {
        StringBuilder sb2 = new StringBuilder("[");
        sb2.append(Byte.toString(this.f44079b));
        sb2.append(",\"");
        for (byte b11 : this.f44080c) {
            sb2.append(Integer.toString(b11, 16));
        }
        sb2.append("\"]");
        return sb2.toString();
    }

    @Override // v60.i
    public final v60.j e() {
        return v60.j.EXTENSION;
    }

    @Override // v60.i
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v60.i) {
            v60.i iVar = (v60.i) obj;
            if (((b) iVar).e() == v60.j.EXTENSION) {
                v60.a aVarN = iVar.n();
                if (this.f44079b == aVarN.getType() && Arrays.equals(this.f44080c, aVarN.getData())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // v60.a
    public final byte[] getData() {
        return this.f44080c;
    }

    @Override // v60.a
    public final byte getType() {
        return this.f44079b;
    }

    public final int hashCode() {
        int i11 = this.f44079b + 31;
        for (byte b11 : this.f44080c) {
            i11 = (i11 * 31) + b11;
        }
        return i11;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append(Byte.toString(this.f44079b));
        sb2.append(",0x");
        for (byte b11 : this.f44080c) {
            sb2.append(Integer.toString(b11, 16));
        }
        sb2.append(")");
        return sb2.toString();
    }

    @Override // w60.b, v60.i
    public final v60.a n() {
        return this;
    }

    @Override // w60.b
    /* JADX INFO: renamed from: x */
    public final v60.c n() {
        return this;
    }
}
