package w60;

import java.io.IOException;
import org.msgpack.core.MessagePacker;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class m extends b implements v60.i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f44085b = new m();

    @Override // v60.i
    public final void a(MessagePacker messagePacker) throws IOException {
        messagePacker.packNil();
    }

    @Override // v60.i
    public final String b() {
        return "null";
    }

    @Override // v60.i
    public final v60.j e() {
        return v60.j.NIL;
    }

    @Override // v60.i
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof v60.i) && ((b) ((v60.i) obj)).e() == v60.j.NIL;
    }

    public final int hashCode() {
        return 0;
    }

    public final String toString() {
        return "null";
    }
}
