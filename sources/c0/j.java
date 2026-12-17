package c0;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j extends o {
    @Override // c0.d
    public final void a(d dVar) {
        b0.a aVar = (b0.a) this.f3872b;
        int i11 = aVar.f1937s0;
        f fVar = this.f3878h;
        ArrayList arrayList = fVar.f3859l;
        int size = arrayList.size();
        int i12 = 0;
        int i13 = -1;
        int i14 = 0;
        loop0: while (true) {
            while (true) {
                if (i14 >= size) {
                    break loop0;
                }
                Object obj = arrayList.get(i14);
                i14++;
                int i15 = ((f) obj).f3855g;
                if (i13 == -1 || i15 < i13) {
                    i13 = i15;
                }
                if (i12 < i15) {
                    i12 = i15;
                }
            }
        }
        if (i11 == 0 || i11 == 2) {
            fVar.d(i13 + aVar.f1939u0);
        } else {
            fVar.d(i12 + aVar.f1939u0);
        }
    }

    @Override // c0.o
    public final void d() {
        b0.d dVar = this.f3872b;
        if (dVar instanceof b0.a) {
            f fVar = this.f3878h;
            fVar.f3850b = true;
            ArrayList arrayList = fVar.f3859l;
            b0.a aVar = (b0.a) dVar;
            int i11 = aVar.f1937s0;
            boolean z5 = aVar.f1938t0;
            int i12 = 0;
            if (i11 != 0) {
                if (i11 == 1) {
                    fVar.f3853e = 5;
                    while (i12 < aVar.f2047r0) {
                        b0.d dVar2 = aVar.q0[i12];
                        if (z5 || dVar2.f1979g0 != 8) {
                            f fVar2 = dVar2.f1972d.f3879i;
                            fVar2.k.add(fVar);
                            arrayList.add(fVar2);
                        }
                        i12++;
                    }
                    m(this.f3872b.f1972d.f3878h);
                    m(this.f3872b.f1972d.f3879i);
                    return;
                }
                if (i11 == 2) {
                    fVar.f3853e = 6;
                    while (i12 < aVar.f2047r0) {
                        b0.d dVar3 = aVar.q0[i12];
                        if (z5 || dVar3.f1979g0 != 8) {
                            f fVar3 = dVar3.f1974e.f3878h;
                            fVar3.k.add(fVar);
                            arrayList.add(fVar3);
                        }
                        i12++;
                    }
                    m(this.f3872b.f1974e.f3878h);
                    m(this.f3872b.f1974e.f3879i);
                    return;
                }
                if (i11 != 3) {
                    return;
                }
                fVar.f3853e = 7;
                while (i12 < aVar.f2047r0) {
                    b0.d dVar4 = aVar.q0[i12];
                    if (z5 || dVar4.f1979g0 != 8) {
                        f fVar4 = dVar4.f1974e.f3879i;
                        fVar4.k.add(fVar);
                        arrayList.add(fVar4);
                    }
                    i12++;
                }
                m(this.f3872b.f1974e.f3878h);
                m(this.f3872b.f1974e.f3879i);
                return;
            }
            fVar.f3853e = 4;
            while (i12 < aVar.f2047r0) {
                b0.d dVar5 = aVar.q0[i12];
                if (z5 || dVar5.f1979g0 != 8) {
                    f fVar5 = dVar5.f1972d.f3878h;
                    fVar5.k.add(fVar);
                    arrayList.add(fVar5);
                }
                i12++;
            }
            m(this.f3872b.f1972d.f3878h);
            m(this.f3872b.f1972d.f3879i);
        }
    }

    @Override // c0.o
    public final void e() {
        b0.d dVar = this.f3872b;
        if (dVar instanceof b0.a) {
            int i11 = ((b0.a) dVar).f1937s0;
            f fVar = this.f3878h;
            if (i11 != 0 && i11 != 1) {
                dVar.Z = fVar.f3855g;
                return;
            }
            dVar.Y = fVar.f3855g;
        }
    }

    @Override // c0.o
    public final void f() {
        this.f3873c = null;
        this.f3878h.c();
    }

    @Override // c0.o
    public final boolean k() {
        return false;
    }

    public final void m(f fVar) {
        f fVar2 = this.f3878h;
        fVar2.k.add(fVar);
        fVar.f3859l.add(fVar2);
    }
}
