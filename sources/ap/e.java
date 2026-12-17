package ap;

import android.graphics.RectF;
import android.net.Uri;
import ao.p;
import ar.l;
import ay.d0;
import com.yygg.note.app.api.dto.proto.b0;
import com.yygg.note.app.api.dto.proto.n;
import eo.i;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Stream;
import jz.j;
import on.k;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Function {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1370b;

    public /* synthetic */ e(int i11) {
        this.f1370b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f1370b) {
            case 0:
                return Long.valueOf(((i) obj).f18186c);
            case 1:
                n.b bVar = (n.b) obj;
                return new l(bVar.getPageNumber(), bVar.getNarration(), bVar.getStartAtMs());
            case 2:
                return ((es.c) obj).a();
            case 3:
                return ((du.a) obj).f17055e;
            case 4:
                return ((du.a) obj).f17053c;
            case 5:
                du.a aVar = (du.a) obj;
                aVar.getClass();
                return aVar.a(new HashSet());
            case 6:
                du.a aVar2 = (du.a) obj;
                return aVar2.f17055e == null ? Stream.of((Object[]) new RectF[0]) : aVar2.f17054d.stream().map(new e(5));
            case 7:
                wt.b bVar2 = (wt.b) obj;
                if (bVar2 instanceof wt.a) {
                    return (wt.a) bVar2;
                }
                return null;
            case 8:
                return new au.b(1, (es.c) obj, null, null);
            case 9:
                return String.format(Locale.getDefault(), "%d%%", (Integer) obj);
            case 10:
                return Uri.parse(((j) obj).o());
            case 11:
                b0 b0Var = (b0) obj;
                k kVarS = on.l.s();
                kVarS.j(b0Var.getDeviceInfo().s());
                kVarS.l(b0Var.getDeviceInfo().t());
                kVarS.n(b0Var.getLicenseKey());
                kVarS.m(false);
                return (on.l) kVarS.m19build();
            case 12:
                return ((d0) obj).f1824c;
            case 13:
                return d0.m0((String) obj);
            case 14:
                return new d0((String) obj, null);
            case 15:
                return ((d0) obj).f1823b;
            case 16:
                return ((wt.b) obj).f44537e;
            case 17:
                return ((co.k) obj).j();
            case 18:
                return ((co.k) obj).s();
            case 19:
                return Integer.valueOf(((ay.e) obj).f1831g.hashCode());
            case 20:
                return new ay.e((p) obj);
            case 21:
                return ((ay.e) obj).a().stream();
            case 22:
                return new ArrayList();
            case 23:
                return new ArrayList();
            case 24:
                return ((ay.i) obj).f1850i;
            case 25:
                return ((g10.d) obj).f19838b;
            case 26:
                Map.Entry entry = (Map.Entry) obj;
                return new b10.f((String) entry.getKey(), (b10.i) entry.getValue());
            case 27:
                b10.f fVar = (b10.f) obj;
                return fVar.f2078a + "=" + fVar.f2079b.a();
            case 28:
                return ((b10.i) obj).a();
            default:
                return new ArrayList();
        }
    }
}
