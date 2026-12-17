package ie;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class i implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f23350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f23351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f23352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f23353d;

    public i(Object obj, Object obj2, g gVar, g gVar2) {
        this.f23350a = obj;
        this.f23351b = obj2;
        f fVar = f.f23349a;
        this.f23352c = gVar == null ? fVar : gVar;
        this.f23353d = gVar2 == null ? fVar : gVar2;
    }

    @Override // ie.g
    public final g a() {
        return this.f23352c;
    }

    @Override // ie.g
    public final g b(Object obj, Object obj2, Comparator comparator) {
        i iVarK;
        int iCompare = comparator.compare(obj, this.f23350a);
        if (iCompare < 0) {
            iVarK = k(null, null, this.f23352c.b(obj, obj2, comparator), null);
        } else {
            iVarK = iCompare == 0 ? k(obj, obj2, null, null) : k(null, null, null, this.f23353d.b(obj, obj2, comparator));
        }
        return iVarK.l();
    }

    @Override // ie.g
    public final g c(Object obj, Comparator comparator) {
        i iVarK;
        if (comparator.compare(obj, this.f23350a) < 0) {
            i iVarN = (this.f23352c.isEmpty() || this.f23352c.d() || ((i) this.f23352c).f23352c.d()) ? this : n();
            iVarK = iVarN.k(null, null, iVarN.f23352c.c(obj, comparator), null);
        } else {
            i iVarP = this.f23352c.d() ? p() : this;
            g gVar = iVarP.f23353d;
            if (!gVar.isEmpty() && !gVar.d() && !((i) gVar).f23352c.d()) {
                iVarP = iVarP.i();
                if (iVarP.f23352c.a().d()) {
                    iVarP = iVarP.p().i();
                }
            }
            g gVar2 = iVarP.f23353d;
            if (comparator.compare(obj, iVarP.f23350a) == 0) {
                if (gVar2.isEmpty()) {
                    return f.f23349a;
                }
                g gVarG = gVar2.g();
                iVarP = iVarP.k(gVarG.getKey(), gVarG.getValue(), null, ((i) gVar2).o());
            }
            iVarK = iVarP.k(null, null, null, iVarP.f23353d.c(obj, comparator));
        }
        return iVarK.l();
    }

    @Override // ie.g
    public final g f() {
        return this.f23353d;
    }

    @Override // ie.g
    public final g g() {
        return this.f23352c.isEmpty() ? this : this.f23352c.g();
    }

    @Override // ie.g
    public final Object getKey() {
        return this.f23350a;
    }

    @Override // ie.g
    public final Object getValue() {
        return this.f23351b;
    }

    @Override // ie.g
    public final g h() {
        g gVar = this.f23353d;
        return gVar.isEmpty() ? this : gVar.h();
    }

    public final i i() {
        g gVar = this.f23352c;
        int i11 = 1;
        g gVarE = gVar.e(gVar.d() ? 2 : 1, null, null);
        g gVar2 = this.f23353d;
        g gVarE2 = gVar2.e(gVar2.d() ? 2 : 1, null, null);
        if (d()) {
            i11 = 2;
        }
        return e(i11, gVarE, gVarE2);
    }

    @Override // ie.g
    public final boolean isEmpty() {
        return false;
    }

    @Override // ie.g
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final i e(int i11, g gVar, g gVar2) {
        if (gVar == null) {
            gVar = this.f23352c;
        }
        if (gVar2 == null) {
            gVar2 = this.f23353d;
        }
        Object obj = this.f23350a;
        Object obj2 = this.f23351b;
        return i11 == 1 ? new h(obj, obj2, gVar, gVar2) : new e(obj, obj2, gVar, gVar2);
    }

    public abstract i k(Object obj, Object obj2, g gVar, g gVar2);

    public final i l() {
        i iVarI;
        g gVar = this.f23353d;
        if (!gVar.d() || this.f23352c.d()) {
            iVarI = this;
        } else {
            iVarI = (i) gVar.e(m(), e(1, null, ((i) gVar).f23352c), null);
        }
        if (iVarI.f23352c.d() && ((i) iVarI.f23352c).f23352c.d()) {
            iVarI = iVarI.p();
        }
        if (iVarI.f23352c.d() && iVarI.f23353d.d()) {
            iVarI = iVarI.i();
        }
        return iVarI;
    }

    public abstract int m();

    public final i n() {
        i iVarI = i();
        g gVar = iVarI.f23353d;
        if (gVar.a().d()) {
            i iVarK = iVarI.k(null, null, null, ((i) gVar).p());
            g gVar2 = iVarK.f23353d;
            iVarI = ((i) gVar2.e(iVarK.m(), iVarK.e(1, null, ((i) gVar2).f23352c), null)).i();
        }
        return iVarI;
    }

    public final g o() {
        if (this.f23352c.isEmpty()) {
            return f.f23349a;
        }
        i iVarN = (this.f23352c.d() || this.f23352c.a().d()) ? this : n();
        return iVarN.k(null, null, ((i) iVarN.f23352c).o(), null).l();
    }

    public final i p() {
        return (i) this.f23352c.e(m(), null, e(1, ((i) this.f23352c).f23353d, null));
    }

    public void q(i iVar) {
        this.f23352c = iVar;
    }
}
