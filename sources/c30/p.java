package c30;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class p extends a implements i10.j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Logger f3990e = Logger.getLogger(p.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w20.l f3991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f3992d;

    public p(g30.b bVar, s sVar) {
        super(bVar);
        this.f3991c = new w20.l(f3990e);
        this.f3992d = sVar;
    }

    @Override // i10.j
    public final void g(double d11, b10.e eVar) {
        l10.a aVarA = l10.a.a();
        if (d11 >= 0.0d) {
            this.f3992d.a(d11, eVar, aVarA);
            return;
        }
        this.f3991c.a(Level.WARNING, a2.b.k(new StringBuilder("Histograms can only record non-negative values. Instrument "), this.f3970b.f19863b, " has recorded a negative value."), null);
    }
}
