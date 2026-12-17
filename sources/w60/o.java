package w60;

import java.io.IOException;
import java.time.Instant;
import java.util.Arrays;
import org.msgpack.core.MessagePacker;
import org.msgpack.core.buffer.MessageBuffer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class o extends b implements v60.c, v60.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Instant f44086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f44087c;

    public o(Instant instant) {
        this.f44086b = instant;
    }

    @Override // v60.i
    public final void a(MessagePacker messagePacker) throws IOException {
        messagePacker.packTimestamp(this.f44086b);
    }

    @Override // v60.i
    public final String b() {
        return "\"" + this.f44086b.toString() + "\"";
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
                if (aVarN instanceof v60.f) {
                    return this.f44086b.equals(((o) ((v60.f) aVarN)).f44086b);
                }
                if (-1 == aVarN.getType() && Arrays.equals(getData(), aVarN.getData())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // v60.a
    public final byte[] getData() {
        byte[] bArr;
        if (this.f44087c == null) {
            Instant instant = this.f44086b;
            long epochSecond = instant.getEpochSecond();
            int nano = instant.getNano();
            if ((epochSecond >>> 34) == 0) {
                long j11 = (((long) nano) << 34) | epochSecond;
                if (((-4294967296L) & j11) == 0) {
                    bArr = new byte[4];
                    MessageBuffer.wrap(bArr).putInt(0, (int) epochSecond);
                } else {
                    bArr = new byte[8];
                    MessageBuffer.wrap(bArr).putLong(0, j11);
                }
            } else {
                byte[] bArr2 = new byte[12];
                MessageBuffer messageBufferWrap = MessageBuffer.wrap(bArr2);
                messageBufferWrap.putInt(0, nano);
                messageBufferWrap.putLong(4, epochSecond);
                bArr = bArr2;
            }
            this.f44087c = bArr;
        }
        return this.f44087c;
    }

    @Override // v60.a
    public final byte getType() {
        return (byte) -1;
    }

    public final int hashCode() {
        return this.f44086b.hashCode();
    }

    public final String toString() {
        return this.f44086b.toString();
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
