package f00;

import io.ably.lib.util.AgentHeaderCreator;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f18883d = new a("io.grpc.EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f18884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f18885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18886c;

    public t(SocketAddress socketAddress) {
        b bVar = b.f18735b;
        List listSingletonList = Collections.singletonList(socketAddress);
        tc.b.f(!listSingletonList.isEmpty(), "addrs is empty");
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(listSingletonList));
        this.f18884a = listUnmodifiableList;
        tc.b.k(bVar, "attrs");
        this.f18885b = bVar;
        this.f18886c = listUnmodifiableList.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        List list = tVar.f18884a;
        List list2 = this.f18884a;
        if (list2.size() != list.size()) {
            return false;
        }
        for (int i11 = 0; i11 < list2.size(); i11++) {
            if (!((SocketAddress) list2.get(i11)).equals(list.get(i11))) {
                return false;
            }
        }
        return this.f18885b.equals(tVar.f18885b);
    }

    public final int hashCode() {
        return this.f18886c;
    }

    public final String toString() {
        return "[" + this.f18884a + AgentHeaderCreator.AGENT_DIVIDER + this.f18885b + "]";
    }
}
