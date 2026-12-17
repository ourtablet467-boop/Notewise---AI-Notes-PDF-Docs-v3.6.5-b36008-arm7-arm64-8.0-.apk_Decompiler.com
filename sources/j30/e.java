package j30;

import i10.u;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import w20.l;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements u {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Logger f24690d = Logger.getLogger(e.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f24691a = new l(f24690d);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g30.b f24692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f24693c;

    public e(g30.b bVar, ArrayList arrayList) {
        this.f24692b = bVar;
        this.f24693c = arrayList;
    }

    @Override // i10.u
    public final void a() {
        this.f24691a.a(Level.FINE, a2.b.k(new StringBuilder("Measurement recorded for instrument "), this.f24692b.f19863b, " outside callback registered to instrument. Dropping measurement."), null);
    }
}
