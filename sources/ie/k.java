package ie;

import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f23356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Comparator f23357c;

    public k(g gVar, Comparator comparator) {
        this.f23356b = gVar;
        this.f23357c = comparator;
    }

    @Override // ie.b
    public final boolean a(Object obj) {
        return l(obj) != null;
    }

    @Override // ie.b
    public final Object b(we.h hVar) {
        g gVarL = l(hVar);
        if (gVarL != null) {
            return gVarL.getValue();
        }
        return null;
    }

    @Override // ie.b
    public final Comparator c() {
        return this.f23357c;
    }

    @Override // ie.b
    public final Object d() {
        return this.f23356b.h().getKey();
    }

    @Override // ie.b
    public final Object e() {
        return this.f23356b.g().getKey();
    }

    @Override // ie.b
    public final int f(we.k kVar) {
        int i11 = 0;
        g gVarA = this.f23356b;
        while (!gVarA.isEmpty()) {
            int iCompare = this.f23357c.compare(kVar, gVarA.getKey());
            if (iCompare == 0) {
                return gVarA.a().size() + i11;
            }
            if (iCompare < 0) {
                gVarA = gVarA.a();
            } else {
                int size = gVarA.a().size() + 1 + i11;
                gVarA = gVarA.f();
                i11 = size;
            }
        }
        return -1;
    }

    @Override // ie.b
    public final b g(Object obj, Object obj2) {
        g gVar = this.f23356b;
        Comparator comparator = this.f23357c;
        return new k(((i) gVar.b(obj, obj2, comparator)).e(2, null, null), comparator);
    }

    @Override // ie.b
    public final Iterator h(Object obj) {
        return new c(this.f23356b, obj, this.f23357c);
    }

    @Override // ie.b
    public final boolean isEmpty() {
        return this.f23356b.isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new c(this.f23356b, null, this.f23357c);
    }

    @Override // ie.b
    public final b k(Object obj) {
        if (!a(obj)) {
            return this;
        }
        g gVar = this.f23356b;
        Comparator comparator = this.f23357c;
        return new k(gVar.c(obj, comparator).e(2, null, null), comparator);
    }

    public final g l(Object obj) {
        g gVarA = this.f23356b;
        while (!gVarA.isEmpty()) {
            int iCompare = this.f23357c.compare(obj, gVarA.getKey());
            if (iCompare < 0) {
                gVarA = gVarA.a();
            } else {
                if (iCompare == 0) {
                    return gVarA;
                }
                gVarA = gVarA.f();
            }
        }
        return null;
    }

    @Override // ie.b
    public final int size() {
        return this.f23356b.size();
    }
}
