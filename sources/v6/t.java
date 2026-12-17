package v6;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class t implements c, w6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f42288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f42289b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f42290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w6.h f42291d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w6.h f42292e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w6.h f42293f;

    public t(b7.a aVar, a7.p pVar) {
        this.f42288a = pVar.f192e;
        this.f42290c = pVar.f188a;
        w6.h hVarG = pVar.f189b.g();
        this.f42291d = hVarG;
        w6.h hVarG2 = pVar.f190c.g();
        this.f42292e = hVarG2;
        w6.h hVarG3 = pVar.f191d.g();
        this.f42293f = hVarG3;
        aVar.g(hVarG);
        aVar.g(hVarG2);
        aVar.g(hVarG3);
        hVarG.a(this);
        hVarG2.a(this);
        hVarG3.a(this);
    }

    @Override // w6.a
    public final void b() {
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f42289b;
            if (i11 >= arrayList.size()) {
                return;
            }
            ((w6.a) arrayList.get(i11)).b();
            i11++;
        }
    }

    @Override // v6.c
    public final void c(List list, List list2) {
    }

    public final void d(w6.a aVar) {
        this.f42289b.add(aVar);
    }
}
