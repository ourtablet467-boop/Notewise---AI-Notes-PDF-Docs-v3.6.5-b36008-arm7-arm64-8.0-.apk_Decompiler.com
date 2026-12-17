package p9;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f34453a;

    public e(f fVar) {
        Objects.requireNonNull(fVar);
        this.f34453a = fVar;
    }

    @Override // p9.d
    public final void a(n9.b bVar) {
        boolean zH = bVar.h();
        f fVar = this.f34453a;
        if (zH) {
            fVar.l(null, fVar.m());
            return;
        }
        c cVar = fVar.f34476u;
        if (cVar != null) {
            cVar.onConnectionFailed(bVar);
        }
    }
}
