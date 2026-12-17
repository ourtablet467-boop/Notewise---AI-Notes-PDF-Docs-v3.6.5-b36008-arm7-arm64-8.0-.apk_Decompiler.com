package w60;

import java.io.IOException;
import java.util.Arrays;
import org.msgpack.core.MessagePacker;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class n extends a implements v60.e {
    @Override // v60.i
    public final void a(MessagePacker messagePacker) throws IOException {
        byte[] bArr = this.f44062b;
        messagePacker.packRawStringHeader(bArr.length);
        messagePacker.writePayload(bArr);
    }

    @Override // v60.i
    public final v60.j e() {
        return v60.j.STRING;
    }

    @Override // v60.i
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v60.i)) {
            return false;
        }
        v60.i iVar = (v60.i) obj;
        if (((b) iVar).e() != v60.j.STRING) {
            return false;
        }
        boolean z5 = iVar instanceof n;
        byte[] bArr = this.f44062b;
        if (z5) {
            return Arrays.equals(bArr, ((n) iVar).f44062b);
        }
        byte[] bArr2 = ((a) iVar.p()).f44062b;
        return Arrays.equals(bArr, Arrays.copyOf(bArr2, bArr2.length));
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f44062b);
    }

    @Override // w60.b
    /* JADX INFO: renamed from: E */
    public final v60.e p() {
        return this;
    }

    @Override // w60.b, v60.i
    public final v60.e p() {
        return this;
    }
}
