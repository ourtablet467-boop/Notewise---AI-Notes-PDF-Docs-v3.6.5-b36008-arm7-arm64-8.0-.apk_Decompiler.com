package k30;

import java.util.logging.Level;
import java.util.logging.Logger;
import w20.l;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements c30.b, e30.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f25771a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f25772b = new l(Logger.getLogger(c.class.getName()));

    @Override // e30.b
    public final boolean a(g30.b bVar) {
        e30.b bVar2;
        switch (bVar.f19866e.ordinal()) {
            case 0:
            case 1:
            case 3:
            case 4:
                bVar2 = h.f25778a;
                break;
            case 2:
                bVar2 = e.f25774b;
                break;
            case 5:
            case 6:
                bVar2 = f.f25776a;
                break;
            default:
                f25772b.a(Level.WARNING, "Unable to find default aggregation for instrument: " + bVar, null);
                bVar2 = d.f25773a;
                break;
        }
        return bVar2.a(bVar);
    }

    public final String toString() {
        return "DefaultAggregation";
    }
}
