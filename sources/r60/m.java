package r60;

import io.realm.v1;
import lo.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class m extends v1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f37785g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f37786h;

    public m(String str, String str2) {
        this.f37785g = str;
        this.f37786h = str2;
    }

    @Override // io.realm.v1
    public final void a(e0 e0Var) {
        e0Var.H(this);
    }

    @Override // io.realm.v1
    public final String s() {
        return "destination=" + this.f37785g + ", title=" + this.f37786h;
    }
}
