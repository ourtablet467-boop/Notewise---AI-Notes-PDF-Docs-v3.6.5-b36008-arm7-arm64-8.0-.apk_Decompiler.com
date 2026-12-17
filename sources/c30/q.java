package c30;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class q extends a implements i10.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Logger f3993e = Logger.getLogger(q.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w20.l f3994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f3995d;

    public q(g30.b bVar, s sVar) {
        super(bVar);
        this.f3994c = new w20.l(f3993e);
        this.f3995d = sVar;
    }

    @Override // i10.l
    public final void a(long j11, b10.e eVar) {
        l10.a aVarA = l10.a.a();
        if (j11 >= 0) {
            this.f3995d.b(j11, eVar, aVarA);
            return;
        }
        this.f3994c.a(Level.WARNING, a2.b.k(new StringBuilder("Counters can only increase. Instrument "), this.f3970b.f19863b, " has recorded a negative value."), null);
    }
}
