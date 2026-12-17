package f3;

import android.net.Uri;
import b3.s;
import java.io.IOException;
import n2.d0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f18970b = s.f2285a.getAndIncrement();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p2.h f18971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p2.o f18973e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o f18974f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile Object f18975g;

    public p(p2.f fVar, p2.h hVar, int i11, o oVar) {
        this.f18973e = new p2.o(fVar);
        this.f18971c = hVar;
        this.f18972d = i11;
        this.f18974f = oVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // f3.k
    public final void n() {
        this.f18973e.f34157c = 0L;
        p2.g gVar = new p2.g(this.f18973e, this.f18971c);
        try {
            gVar.f34110b.m(gVar.f34111c);
            gVar.f34113e = true;
            Uri uri = this.f18973e.f34156b.getUri();
            uri.getClass();
            this.f18975g = this.f18974f.b(uri, gVar);
            String str = d0.f29648a;
            try {
            } catch (IOException unused) {
            }
        } finally {
            String str2 = d0.f29648a;
            try {
                gVar.close();
            } catch (IOException unused2) {
            }
        }
    }

    @Override // f3.k
    public final void u() {
    }
}
