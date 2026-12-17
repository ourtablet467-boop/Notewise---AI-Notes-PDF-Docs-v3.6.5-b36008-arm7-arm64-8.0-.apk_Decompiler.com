package r70;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class y extends l60.p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z f37958c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z zVar, l60.j jVar) {
        super(jVar);
        this.f37958c = zVar;
    }

    @Override // l60.p, l60.k0
    public final long J(l60.h hVar, long j11) throws IOException {
        try {
            return super.J(hVar, j11);
        } catch (IOException e10) {
            this.f37958c.f37962g = e10;
            throw e10;
        }
    }
}
