package z60;

import java.util.LinkedList;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class n2 extends h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f47623j;
    public float k;

    public n2(h hVar, float f10, int i11) {
        this();
        b(hVar);
        if (i11 == 2) {
            float f11 = f10 / 2.0f;
            g0 g0Var = new g0(0.0f, f11, 0.0f, 0.0f);
            super.a(0, g0Var);
            this.f47547e += f11;
            this.f47548f += f11;
            super.b(g0Var);
            return;
        }
        if (i11 == 3) {
            this.f47548f += f10;
            super.b(new g0(0.0f, f10, 0.0f, 0.0f));
        } else if (i11 == 4) {
            this.f47547e += f10;
            super.a(0, new g0(0.0f, f10, 0.0f, 0.0f));
        }
    }

    @Override // z60.h
    public final void a(int i11, h hVar) {
        super.a(i11, hVar);
        if (i11 == 0) {
            this.f47548f = hVar.f47548f + this.f47547e + this.f47548f;
            this.f47547e = hVar.f47547e;
        } else {
            this.f47548f = hVar.f47547e + hVar.f47548f + this.f47548f;
        }
        e(hVar);
    }

    @Override // z60.h
    public final void b(h hVar) {
        super.b(hVar);
        if (this.f47551i.size() == 1) {
            this.f47547e = hVar.f47547e;
            this.f47548f = hVar.f47548f;
        } else {
            this.f47548f = hVar.f47547e + hVar.f47548f + this.f47548f;
        }
        e(hVar);
    }

    @Override // z60.h
    public final void c(w70.a aVar, float f10, float f11) {
        float f12 = f11 - this.f47547e;
        for (h hVar : this.f47551i) {
            float f13 = f12 + hVar.f47547e;
            hVar.c(aVar, (hVar.f47549g + f10) - this.f47623j, f13);
            f12 = f13 + hVar.f47548f;
        }
    }

    @Override // z60.h
    public final int d() {
        LinkedList linkedList = this.f47551i;
        ListIterator listIterator = linkedList.listIterator(linkedList.size());
        int iD = -1;
        while (iD == -1 && listIterator.hasPrevious()) {
            iD = ((h) listIterator.previous()).d();
        }
        return iD;
    }

    public final void e(h hVar) {
        this.f47623j = Math.min(this.f47623j, hVar.f47549g);
        float f10 = this.k;
        float f11 = hVar.f47549g;
        float f12 = hVar.f47546d;
        if (f12 <= 0.0f) {
            f12 = 0.0f;
        }
        float fMax = Math.max(f10, f11 + f12);
        this.k = fMax;
        this.f47546d = fMax - this.f47623j;
    }

    public n2() {
        super(null, null);
        this.f47623j = Float.MAX_VALUE;
        this.k = -3.4028235E38f;
    }
}
