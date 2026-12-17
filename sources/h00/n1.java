package h00;

import java.net.SocketAddress;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f21215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f21217c;

    public SocketAddress a() {
        if (c()) {
            return (SocketAddress) ((f00.t) this.f21215a.get(this.f21216b)).f18884a.get(this.f21217c);
        }
        throw new IllegalStateException("Index is past the end of the address group list");
    }

    public boolean b() {
        if (c()) {
            f00.t tVar = (f00.t) this.f21215a.get(this.f21216b);
            int i11 = this.f21217c + 1;
            this.f21217c = i11;
            if (i11 >= tVar.f18884a.size()) {
                int i12 = this.f21216b + 1;
                this.f21216b = i12;
                this.f21217c = 0;
                if (i12 < this.f21215a.size()) {
                }
            }
            return true;
        }
        return false;
    }

    public boolean c() {
        return this.f21216b < this.f21215a.size();
    }

    public void d() {
        this.f21216b = 0;
        this.f21217c = 0;
    }

    public boolean e(SocketAddress socketAddress) {
        for (int i11 = 0; i11 < this.f21215a.size(); i11++) {
            int iIndexOf = ((f00.t) this.f21215a.get(i11)).f18884a.indexOf(socketAddress);
            if (iIndexOf != -1) {
                this.f21216b = i11;
                this.f21217c = iIndexOf;
                return true;
            }
        }
        return false;
    }
}
