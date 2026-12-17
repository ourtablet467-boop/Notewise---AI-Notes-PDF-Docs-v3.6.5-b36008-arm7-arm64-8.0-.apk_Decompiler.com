package r60;

import io.realm.v1;
import lo.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class u extends v1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f37793g;

    public u(String str) {
        this.f37793g = str;
    }

    @Override // io.realm.v1
    public final void a(e0 e0Var) {
        e0Var.H(this);
    }

    @Override // io.realm.v1
    public final String s() {
        return "literal=" + this.f37793g;
    }
}
