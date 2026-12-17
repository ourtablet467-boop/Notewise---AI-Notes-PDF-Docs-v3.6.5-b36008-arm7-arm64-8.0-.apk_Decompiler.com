package t8;

import com.google.android.gms.internal.measurement.vf;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p implements q8.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f40165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f40166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q8.c f40167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q8.e f40168d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f40169e;

    public p(i iVar, String str, q8.c cVar, q8.e eVar, q qVar) {
        this.f40165a = iVar;
        this.f40166b = str;
        this.f40167c = cVar;
        this.f40168d = eVar;
        this.f40169e = qVar;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final void a(q8.a aVar, q8.h hVar) {
        String str = this.f40166b;
        if (str == null) {
            throw new NullPointerException("Null transportName");
        }
        q8.e eVar = this.f40168d;
        if (eVar == null) {
            throw new NullPointerException("Null transformer");
        }
        q qVar = this.f40169e;
        y8.c cVar = qVar.f40173c;
        i iVarB = this.f40165a.b(aVar.f36677b);
        vf vfVar = new vf();
        vfVar.f6721g = new HashMap();
        vfVar.f6719e = Long.valueOf(qVar.f40171a.getTime());
        vfVar.f6720f = Long.valueOf(qVar.f40172b.getTime());
        vfVar.f6716b = str;
        vfVar.f6718d = new k(this.f40167c, (byte[]) eVar.apply(aVar.f36676a));
        vfVar.f6717c = null;
        q8.b bVar = aVar.f36678c;
        if (bVar != null) {
            vfVar.f6722h = bVar.f36679a;
        }
        y8.a aVar2 = (y8.a) cVar;
        aVar2.f46009b.execute(new ae.p(14, aVar2, iVarB, hVar, vfVar.b()));
    }
}
