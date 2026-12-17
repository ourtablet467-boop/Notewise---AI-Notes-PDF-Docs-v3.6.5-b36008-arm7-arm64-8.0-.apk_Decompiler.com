package w00;

import com.bumptech.glide.o;
import com.bumptech.glide.r;
import java.util.HashMap;
import s5.e;
import u00.f;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f43736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f43737e = new HashMap(2);

    public b(e eVar) {
        this.f43736d = eVar;
    }

    @Override // u00.f
    public final void a(u00.b bVar) {
        f8.f fVar = (f8.f) this.f43737e.remove(bVar);
        if (fVar != null) {
            ((r) this.f43736d.f38932c).l(fVar);
        }
    }

    @Override // u00.f
    public final void c(u00.b bVar) {
        a aVar = new a(this, bVar);
        this.f43737e.put(bVar, aVar);
        o oVarP = ((r) this.f43736d.f38932c).p(bVar.f40621a);
        oVarP.G(aVar, null, oVarP, i8.f.f23170a);
    }
}
