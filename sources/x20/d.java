package x20;

import java.time.Clock;
import java.time.Instant;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends k implements h10.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public w20.f f44874h;

    @Override // x20.k, h10.e
    public final h10.e a(String str) {
        super.a(str);
        return this;
    }

    @Override // x20.k, h10.e
    public final void b() {
        h hVar = this.f44884a;
        if (hVar.f44880e != null) {
            return;
        }
        l10.a aVarA = l10.a.a();
        Instant instant = Clock.systemUTC().instant();
        long nanos = TimeUnit.SECONDS.toNanos(instant.getEpochSecond()) + ((long) instant.getNano());
        g gVar = hVar.f44879d;
        gVar.C(aVarA, new f(hVar.f44877b, this.f44886c, this.f44887d, nanos, ((j10.f) j10.g.a(aVarA)).f24459a, this.f44888e, this.f44889f, this.f44874h));
    }

    @Override // x20.k, h10.e
    public final /* bridge */ /* synthetic */ h10.e c(g10.d dVar, Object obj) {
        l(dVar, obj);
        return this;
    }

    @Override // x20.k, h10.e
    public final h10.e d(h10.i iVar) {
        this.f44888e = iVar;
        return this;
    }

    @Override // x20.k, h10.e
    public final h10.e e(Instant instant) {
        super.e(instant);
        return this;
    }

    @Override // h10.e
    public h10.e f(b10.e eVar) {
        if (eVar != null && !eVar.isEmpty()) {
            eVar.forEach(new b10.b(this, 9));
        }
        return this;
    }

    @Override // x20.k
    /* JADX INFO: renamed from: g */
    public final /* bridge */ /* synthetic */ k c(g10.d dVar, Object obj) {
        l(dVar, obj);
        return this;
    }

    @Override // x20.k
    public final k h(b10.h hVar) {
        this.f44889f = hVar;
        return this;
    }

    @Override // x20.k
    /* JADX INFO: renamed from: i */
    public final k a(String str) {
        super.a(str);
        return this;
    }

    @Override // x20.k
    /* JADX INFO: renamed from: j */
    public final k d(h10.i iVar) {
        this.f44888e = iVar;
        return this;
    }

    @Override // x20.k
    /* JADX INFO: renamed from: k */
    public final k e(Instant instant) {
        super.e(instant);
        return this;
    }

    public final void l(g10.d dVar, Object obj) {
        if (dVar == null || dVar.f19838b.isEmpty() || obj == null) {
            return;
        }
        d10.a aVarC = d10.a.c(dVar);
        if (aVarC.f16357b.isEmpty()) {
            return;
        }
        if (this.f44874h == null) {
            b bVar = this.f44885b;
            bVar.getClass();
            this.f44874h = new w20.f(128, bVar.f44864a);
        }
        this.f44874h.put(aVarC, obj);
    }
}
