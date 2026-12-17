package cf;

import java.util.Comparator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v implements Comparator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Comparator f4257c;

    public /* synthetic */ v(Comparator comparator, int i11) {
        this.f4256b = i11;
        this.f4257c = comparator;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f4256b) {
            case 0:
                return this.f4257c.compare(((Map.Entry) obj).getValue(), ((Map.Entry) obj2).getValue());
            case 1:
                te.f fVar = (te.f) obj;
                te.f fVar2 = (te.f) obj2;
                int iCompare = Integer.compare(b3.n.b(fVar), b3.n.b(fVar2));
                if (iCompare != 0) {
                    return iCompare;
                }
                return this.f4257c.compare(fVar.f40289b, fVar2.f40289b);
            default:
                we.k kVar = (we.k) obj;
                we.k kVar2 = (we.k) obj2;
                int iCompare2 = this.f4257c.compare(kVar, kVar2);
                if (iCompare2 == 0) {
                    iCompare2 = kVar.f44214a.compareTo(kVar2.f44214a);
                }
                return iCompare2;
        }
    }
}
