package g4;

import dw.r2;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends q2.e implements d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f19882f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f19883g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f19884h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f19885i;

    public /* synthetic */ c() {
    }

    @Override // g4.d
    public final int a(long j11) {
        d dVar = this.f19882f;
        dVar.getClass();
        return dVar.a(j11 - this.f19883g);
    }

    @Override // g4.d
    public final long c(int i11) {
        d dVar = this.f19882f;
        dVar.getClass();
        return dVar.c(i11) + this.f19883g;
    }

    @Override // g4.d
    public final List h(long j11) {
        d dVar = this.f19882f;
        dVar.getClass();
        return dVar.h(j11 - this.f19883g);
    }

    @Override // g4.d
    public final int i() {
        d dVar = this.f19882f;
        dVar.getClass();
        return dVar.i();
    }

    @Override // q2.e
    public final void s() {
        this.f26237c = 0;
        this.f36112d = 0L;
        this.f36113e = false;
        this.f19882f = null;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // q2.e
    public final void t() {
        switch (this.f19884h) {
            case 0:
                ((d3.b) this.f19885i).m(this);
                break;
            default:
                h4.i iVar = (h4.i) ((r2) this.f19885i).f17219c;
                iVar.getClass();
                s();
                iVar.f21795b.add(this);
                break;
        }
    }

    public c(d3.b bVar) {
        this.f19885i = bVar;
    }
}
