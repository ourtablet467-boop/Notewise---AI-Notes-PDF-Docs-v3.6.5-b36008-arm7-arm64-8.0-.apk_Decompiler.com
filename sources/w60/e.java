package w60;

import java.io.IOException;
import java.math.BigInteger;
import kotlin.jvm.internal.LongCompanionObject;
import org.msgpack.core.MessageIntegerOverflowException;
import org.msgpack.core.MessagePacker;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends b implements v60.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final BigInteger f44070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final BigInteger f44071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BigInteger f44072e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final BigInteger f44073f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BigInteger f44074b;

    static {
        BigInteger.valueOf(-128L);
        BigInteger.valueOf(127L);
        BigInteger.valueOf(-32768L);
        BigInteger.valueOf(32767L);
        f44070c = BigInteger.valueOf(-2147483648L);
        f44071d = BigInteger.valueOf(2147483647L);
        f44072e = BigInteger.valueOf(Long.MIN_VALUE);
        f44073f = BigInteger.valueOf(LongCompanionObject.MAX_VALUE);
    }

    public e(BigInteger bigInteger) {
        this.f44074b = bigInteger;
    }

    @Override // v60.i
    public final void a(MessagePacker messagePacker) throws IOException {
        messagePacker.packBigInteger(this.f44074b);
    }

    @Override // v60.i
    public final String b() {
        return this.f44074b.toString();
    }

    @Override // v60.h
    public final long c() {
        return this.f44074b.longValue();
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
        if (!(obj instanceof v60.i)) {
            return false;
        }
        v60.i iVar = (v60.i) obj;
        if (((b) iVar).e() != v60.j.INTEGER) {
            return false;
        }
        return this.f44074b.equals(iVar.l().g());
    }

    @Override // v60.h
    public final BigInteger g() {
        return this.f44074b;
    }

    @Override // v60.d
    public final long h() {
        boolean zK = k();
        BigInteger bigInteger = this.f44074b;
        if (zK) {
            return bigInteger.longValue();
        }
        throw new MessageIntegerOverflowException(bigInteger);
    }

    public final int hashCode() {
        long jLongValue;
        BigInteger bigInteger = f44070c;
        BigInteger bigInteger2 = this.f44074b;
        if (bigInteger.compareTo(bigInteger2) <= 0 && bigInteger2.compareTo(f44071d) <= 0) {
            jLongValue = bigInteger2.longValue();
        } else {
            if (f44072e.compareTo(bigInteger2) > 0 || bigInteger2.compareTo(f44073f) > 0) {
                return bigInteger2.hashCode();
            }
            long jLongValue2 = bigInteger2.longValue();
            jLongValue = jLongValue2 ^ (jLongValue2 >>> 32);
        }
        return (int) jLongValue;
    }

    @Override // v60.d
    public final boolean k() {
        BigInteger bigInteger = f44072e;
        BigInteger bigInteger2 = this.f44074b;
        return bigInteger2.compareTo(bigInteger) >= 0 && bigInteger2.compareTo(f44073f) <= 0;
    }

    public final String toString() {
        return this.f44074b.toString();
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
