package k70;

import n2.q;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements i70.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25903a;

    public a() {
        StringBuilder sb2 = new StringBuilder("Destination type ");
        sb2.append(q.y(3));
        sb2.append(" is not supported.");
        this.f25903a = 3;
    }

    @Override // i70.a
    /* JADX INFO: renamed from: a */
    public final q70.a apply(q70.a aVar) {
        int iH = aVar.h();
        int i11 = this.f25903a;
        return iH == i11 ? aVar : q70.a.g(aVar, i11);
    }
}
