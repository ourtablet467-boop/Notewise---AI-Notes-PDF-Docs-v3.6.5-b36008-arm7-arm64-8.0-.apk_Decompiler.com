package up;

import be.f0;
import be.p1;
import com.huawei.hms.network.embedded.t6;
import cy.f2;
import cy.u3;
import java.io.File;
import java.util.Comparator;
import java.util.Optional;
import org.tensorflow.lite.support.label.Category;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n implements Comparator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f41494b;

    public /* synthetic */ n(int i11) {
        this.f41494b = i11;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f41494b) {
            case 0:
                vp.d dVar = (vp.d) obj;
                vp.d dVar2 = (vp.d) obj2;
                Optional optional = dVar.f43532c;
                Optional optional2 = dVar.f43531b;
                if (optional.isPresent() && dVar2.f43532c.isPresent()) {
                    return Long.compare(((f2) dVar2.f43532c.get()).getLastUpdatedTimestamp(), ((f2) dVar.f43532c.get()).getLastUpdatedTimestamp());
                }
                if (optional2.isPresent() && dVar2.f43531b.isPresent()) {
                    return Long.compare(((u3) dVar2.f43531b.get()).getLastUpdatedTimestamp(), ((u3) optional2.get()).getLastUpdatedTimestamp());
                }
                if (optional2.isPresent()) {
                    return 1;
                }
                return dVar2.f43531b.isPresent() ? -1 : 0;
            case 1:
                ve.b bVar = (ve.b) obj;
                ve.b bVar2 = (ve.b) obj2;
                int iA = bVar.f43120a.compareTo(bVar2.f43120a);
                return iA != 0 ? iA : Integer.compare(bVar.f43121b, bVar2.f43121b);
            case 2:
                ve.b bVar3 = (ve.b) obj;
                ve.b bVar4 = (ve.b) obj2;
                int iCompare = Integer.compare(bVar3.f43121b, bVar4.f43121b);
                return iCompare != 0 ? iCompare : bVar3.f43120a.compareTo(bVar4.f43120a);
            case 3:
                return ((Long) obj2).compareTo((Long) obj);
            case 4:
                return ((Integer) obj).compareTo((Integer) obj2);
            case 5:
                we.a aVar = (we.a) obj;
                we.a aVar2 = (we.a) obj2;
                int iCompare2 = Long.compare(aVar.f44190d.f44196a, aVar2.f44190d.f44196a);
                if (iCompare2 == 0) {
                    iCompare2 = aVar.f44188b.compareTo(aVar2.f44188b);
                }
                return iCompare2;
            case 6:
                return Integer.compare(((xe.i) obj).f45229a, ((xe.i) obj2).f45229a);
            case 7:
                return Float.compare(((Category) obj).f33522d, ((Category) obj2).f33522d);
            case 8:
                return ((we.h) obj).compareTo((we.h) obj2);
            case 9:
                return we.b.b((we.k) obj).compareTo(we.b.b((we.k) obj2));
            case 10:
                return ((te.i) obj).f40305c.compareTo(((te.i) obj2).f40305c);
            case 11:
                return ((Integer) obj).compareTo((Integer) obj2);
            case 12:
                return ((String) obj).compareTo((String) obj2);
            case 13:
                return t6.a((String) obj, (String) obj2);
            case 14:
                return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
            default:
                return ((f0) ((p1) obj)).f2783a.compareTo(((f0) ((p1) obj2)).f2783a);
        }
    }
}
