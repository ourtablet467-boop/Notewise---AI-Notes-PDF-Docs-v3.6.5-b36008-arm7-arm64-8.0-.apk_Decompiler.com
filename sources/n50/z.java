package n50;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class z extends t40.a implements t40.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y f29898c = new y(t40.d.f39951b, new ko.a0(28));

    public z() {
        super(t40.d.f39951b);
    }

    @Override // t40.a, t40.i
    public final t40.g get(t40.h key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (key instanceof y) {
            y yVar = (y) key;
            t40.h key2 = this.f39948b;
            Intrinsics.checkNotNullParameter(key2, "key");
            if (key2 != yVar && yVar.f29897c != key2) {
                return null;
            }
            Intrinsics.checkNotNullParameter(this, "element");
            t40.g gVar = (t40.g) yVar.f29896b.invoke(this);
            if (gVar != null) {
                return gVar;
            }
        } else if (t40.d.f39951b == key) {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
            return this;
        }
        return null;
    }

    public abstract void j(t40.i iVar, Runnable runnable);

    public void k(t40.i iVar, Runnable runnable) {
        j(iVar, runnable);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        if (((t40.g) r3.f29896b.invoke(r2)) != null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        if (t40.d.f39951b == r3) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
    
        return t40.j.f39952b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002f, code lost:
    
        return r2;
     */
    @Override // t40.a, t40.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final t40.i minusKey(t40.h r3) {
        /*
            r2 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            boolean r1 = r3 instanceof n50.y
            if (r1 == 0) goto L28
            n50.y r3 = (n50.y) r3
            t40.h r1 = r2.f39948b
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            if (r1 == r3) goto L18
            t40.h r0 = r3.f29897c
            if (r0 != r1) goto L17
            goto L18
        L17:
            return r2
        L18:
            java.lang.String r0 = "element"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            d50.a r3 = r3.f29896b
            java.lang.Object r3 = r3.invoke(r2)
            t40.g r3 = (t40.g) r3
            if (r3 == 0) goto L2f
            goto L2c
        L28:
            t40.d r0 = t40.d.f39951b
            if (r0 != r3) goto L2f
        L2c:
            t40.j r3 = t40.j.f39952b
            return r3
        L2f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: n50.z.minusKey(t40.h):t40.i");
    }

    public boolean s(t40.i iVar) {
        return !(this instanceof e2);
    }

    public z t(int i11, String str) {
        s50.f.a(i11);
        return new s50.g(this, i11, str);
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + e0.m(this);
    }
}
