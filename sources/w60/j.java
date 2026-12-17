package w60;

import java.io.IOException;
import java.math.BigInteger;
import org.msgpack.core.MessagePacker;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class j extends b implements v60.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f44081b;

    public j(long j11) {
        this.f44081b = j11;
    }

    @Override // v60.i
    public final void a(MessagePacker messagePacker) throws IOException {
        messagePacker.packLong(this.f44081b);
    }

    @Override // v60.i
    public final String b() {
        return Long.toString(this.f44081b);
    }

    @Override // v60.h
    public final long c() {
        return this.f44081b;
    }

    @Override // v60.i
    public final v60.j e() {
        return v60.j.INTEGER;
    }

    @Override // v60.i
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v60.i) {
            v60.i iVar = (v60.i) obj;
            if (((b) iVar).e() == v60.j.INTEGER) {
                v60.d dVarL = iVar.l();
                if (dVarL.k() && this.f44081b == dVarL.c()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // v60.h
    public final BigInteger g() {
        return BigInteger.valueOf(this.f44081b);
    }

    @Override // v60.d
    public final long h() {
        return this.f44081b;
    }

    public final int hashCode() {
        long j11 = this.f44081b;
        return (-2147483648L > j11 || j11 > 2147483647L) ? (int) ((j11 >>> 32) ^ j11) : (int) j11;
    }

    @Override // v60.d
    public final boolean k() {
        return true;
    }

    public final String toString() {
        return Long.toString(this.f44081b);
    }

    @Override // w60.b
    /* JADX INFO: renamed from: A */
    public final v60.d l() {
        return this;
    }

    @Override // w60.b, v60.i
    public final v60.d l() {
        return this;
    }
}
