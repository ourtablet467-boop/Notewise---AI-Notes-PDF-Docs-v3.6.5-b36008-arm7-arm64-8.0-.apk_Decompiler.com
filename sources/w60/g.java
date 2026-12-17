package w60;

import java.io.IOException;
import org.msgpack.core.MessagePacker;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends b implements v60.g, v60.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f44075c = new g(true);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g f44076d = new g(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f44077b;

    public g(boolean z5) {
        this.f44077b = z5;
    }

    @Override // v60.i
    public final void a(MessagePacker messagePacker) throws IOException {
        messagePacker.packBoolean(this.f44077b);
    }

    @Override // v60.i
    public final String b() {
        return Boolean.toString(this.f44077b);
    }

    @Override // v60.i
    public final v60.j e() {
        return v60.j.BOOLEAN;
    }

    @Override // v60.i
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v60.i)) {
            return false;
        }
        v60.i iVar = (v60.i) obj;
        if (((b) iVar).e() == v60.j.BOOLEAN) {
            return this.f44077b == iVar.q().f44077b;
        }
        return false;
    }

    public final int hashCode() {
        return this.f44077b ? 1231 : 1237;
    }

    public final String toString() {
        return Boolean.toString(this.f44077b);
    }

    @Override // w60.b, v60.i
    public final g q() {
        return this;
    }

    @Override // w60.b
    /* JADX INFO: renamed from: v */
    public final g q() {
        return this;
    }
}
