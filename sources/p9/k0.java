package p9;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k0 extends z {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f f34520g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(f fVar, int i11, Bundle bundle) {
        super(fVar, i11, bundle);
        this.f34520g = fVar;
    }

    @Override // p9.z
    public final boolean a() {
        this.f34520g.f34470o.a(n9.b.f29933g);
        return true;
    }

    @Override // p9.z
    public final void b(n9.b bVar) {
        f fVar = this.f34520g;
        fVar.getClass();
        fVar.f34470o.a(bVar);
        fVar.f34460d = bVar.f29935c;
        fVar.f34461e = System.currentTimeMillis();
    }
}
