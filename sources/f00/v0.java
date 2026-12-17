package f00;

import com.huawei.hms.network.embedded.s9;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import java.util.BitSet;
import java.util.Locale;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class v0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final BitSet f18888d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f18890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f18891c;

    static {
        BitSet bitSet = new BitSet(127);
        bitSet.set(45);
        bitSet.set(95);
        bitSet.set(46);
        for (char c8 = '0'; c8 <= '9'; c8 = (char) (c8 + 1)) {
            bitSet.set(c8);
        }
        for (char c11 = 'a'; c11 <= 'z'; c11 = (char) (c11 + 1)) {
            bitSet.set(c11);
        }
        f18888d = bitSet;
    }

    public v0(Object obj, String str, boolean z5) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        tc.b.k(lowerCase, DiagnosticsEntry.NAME_KEY);
        tc.b.f(!lowerCase.isEmpty(), "token must have at least 1 tchar");
        if (lowerCase.equals(s9.f13693h)) {
            y0.f18898c.log(Level.WARNING, "Metadata key is 'Connection', which should not be used. That is used by HTTP/1 for connection-specific headers which are not to be forwarded. There is probably an HTTP/1 conversion bug. Simply removing the Connection header is not enough; you should remove all headers it references as well. See RFC 7230 section 6.1", (Throwable) new RuntimeException("exception to show backtrace"));
        }
        for (int i11 = 0; i11 < lowerCase.length(); i11++) {
            char cCharAt = lowerCase.charAt(i11);
            if ((!z5 || cCharAt != ':' || i11 != 0) && !f18888d.get(cCharAt)) {
                throw new IllegalArgumentException(tc.b.u("Invalid character '%s' in key name '%s'", Character.valueOf(cCharAt), lowerCase));
            }
        }
        this.f18889a = lowerCase;
        this.f18890b = lowerCase.getBytes(tc.j.f40214a);
        this.f18891c = obj;
    }

    public abstract Object a(byte[] bArr);

    public abstract byte[] b(Object obj);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f18889a.equals(((v0) obj).f18889a);
    }

    public final int hashCode() {
        return this.f18889a.hashCode();
    }

    public final String toString() {
        return a2.b.k(new StringBuilder("Key{name='"), this.f18889a, "'}");
    }
}
