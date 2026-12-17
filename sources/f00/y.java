package f00;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class y extends SocketAddress {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f18893f = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SocketAddress f18894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InetSocketAddress f18895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f18896d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f18897e;

    public y(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, String str, String str2) {
        tc.b.k(inetSocketAddress, "proxyAddress");
        tc.b.k(inetSocketAddress2, "targetAddress");
        tc.b.o(inetSocketAddress, "The proxy address %s is not resolved", !inetSocketAddress.isUnresolved());
        this.f18894b = inetSocketAddress;
        this.f18895c = inetSocketAddress2;
        this.f18896d = str;
        this.f18897e = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return tc.b.r(this.f18894b, yVar.f18894b) && tc.b.r(this.f18895c, yVar.f18895c) && tc.b.r(this.f18896d, yVar.f18896d) && tc.b.r(this.f18897e, yVar.f18897e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18894b, this.f18895c, this.f18896d, this.f18897e});
    }

    public final String toString() {
        ae.s sVarX = tc.b.x(this);
        sVarX.d(this.f18894b, "proxyAddr");
        sVarX.d(this.f18895c, "targetAddr");
        sVarX.d(this.f18896d, "username");
        sVarX.e("hasPassword", this.f18897e != null);
        return sVarX.toString();
    }
}
