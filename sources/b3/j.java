package b3;

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class j extends a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f2199h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Handler f2200i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p2.p f2201j;

    @Override // b3.a
    public final void c() {
        for (i iVar : this.f2199h.values()) {
            iVar.f2192a.b(iVar.f2193b);
        }
    }

    @Override // b3.a
    public final void e() {
        for (i iVar : this.f2199h.values()) {
            iVar.f2192a.d(iVar.f2193b);
        }
    }

    @Override // b3.a
    public void i() {
        Iterator it = this.f2199h.values().iterator();
        while (it.hasNext()) {
            ((i) it.next()).f2192a.i();
        }
    }

    @Override // b3.a
    public void o() {
        HashMap map = this.f2199h;
        for (i iVar : map.values()) {
            a aVar = iVar.f2192a;
            h hVar = iVar.f2194c;
            aVar.n(iVar.f2193b);
            aVar.q(hVar);
            aVar.p(hVar);
        }
        map.clear();
    }

    public abstract b0 s(Object obj, b0 b0Var);

    public long t(long j11, Object obj) {
        return j11;
    }

    public int u(int i11, Object obj) {
        return i11;
    }

    public abstract void v(Object obj, a aVar, k2.t0 t0Var);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [b3.c0, b3.g] */
    public final void w(final Object obj, a aVar) {
        HashMap map = this.f2199h;
        tc.b.e(!map.containsKey(obj));
        ?? r11 = new c0() { // from class: b3.g
            @Override // b3.c0
            public final void a(a aVar2, k2.t0 t0Var) {
                this.f2172a.v(obj, aVar2, t0Var);
            }
        };
        h hVar = new h(this, obj);
        map.put(obj, new i(aVar, r11, hVar));
        Handler handler = this.f2200i;
        handler.getClass();
        aVar.getClass();
        h0 h0Var = aVar.f2092c;
        h0Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = h0Var.f2185c;
        g0 g0Var = new g0();
        g0Var.f2174a = handler;
        g0Var.f2175b = hVar;
        copyOnWriteArrayList.add(g0Var);
        this.f2200i.getClass();
        h0 h0Var2 = aVar.f2093d;
        h0Var2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = h0Var2.f2185c;
        w2.b bVar = new w2.b();
        bVar.f43775a = hVar;
        copyOnWriteArrayList2.add(bVar);
        p2.p pVar = this.f2201j;
        s2.j jVar = this.f2096g;
        jVar.getClass();
        aVar.j(r11, pVar, jVar);
        if (this.f2091b.isEmpty()) {
            aVar.b(r11);
        }
    }
}
