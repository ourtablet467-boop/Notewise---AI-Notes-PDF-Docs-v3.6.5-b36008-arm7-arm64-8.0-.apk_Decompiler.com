package w60;

import java.io.IOException;
import org.msgpack.core.MessagePacker;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends b implements v60.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f44078b;

    public h(double d11) {
        this.f44078b = d11;
    }

    @Override // v60.i
    public final void a(MessagePacker messagePacker) throws IOException {
        messagePacker.packDouble(this.f44078b);
    }

    @Override // v60.i
    public final String b() {
        double d11 = this.f44078b;
        return (Double.isNaN(d11) || Double.isInfinite(d11)) ? "null" : Double.toString(d11);
    }

    @Override // v60.i
    public final v60.j e() {
        return v60.j.FLOAT;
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
        if (((b) iVar).e() == v60.j.FLOAT) {
            return this.f44078b == iVar.m().f44078b;
        }
        return false;
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f44078b);
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }

    public final String toString() {
        return Double.toString(this.f44078b);
    }

    @Override // w60.b, v60.i
    public final h m() {
        return this;
    }

    @Override // w60.b
    /* JADX INFO: renamed from: y */
    public final h m() {
        return this;
    }
}
