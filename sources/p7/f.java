package p7;

import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.NavigableMap;
import java.util.Objects;
import java.util.TreeMap;
import k2.t;
import oa.ce;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f34425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f34426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f34427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f34428f;

    public f(int i11) {
        this.f34425c = new ce(2);
        this.f34426d = new e(0);
        this.f34427e = new HashMap();
        this.f34428f = new HashMap();
        this.f34423a = i11;
    }

    public static boolean a(f fVar) {
        return Objects.equals(((t) fVar.f34425c).f25634o, "audio/raw");
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void b(int i11, Class cls) {
        NavigableMap navigableMapG = g(cls);
        Integer num = (Integer) navigableMapG.get(Integer.valueOf(i11));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapG.remove(Integer.valueOf(i11));
                return;
            } else {
                navigableMapG.put(Integer.valueOf(i11), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i11 + ", this: " + this);
    }

    public void c(int i11) {
        while (true) {
            while (this.f34424b > i11) {
                Object objA = ((ce) this.f34425c).A();
                i8.f.b(objA);
                b bVarE = e(objA.getClass());
                this.f34424b -= bVarE.b() * bVarE.a(objA);
                b(bVarE.a(objA), objA.getClass());
                if (Log.isLoggable(bVarE.c(), 2)) {
                    bVarE.a(objA);
                }
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0064 A[Catch: all -> 0x0062, TryCatch #0 {all -> 0x0062, blocks: (B:4:0x0002, B:6:0x0017, B:8:0x001d, B:15:0x0036, B:17:0x0051, B:18:0x0057, B:25:0x008b, B:11:0x0029, B:21:0x0064, B:23:0x007b, B:24:0x0081), top: B:33:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x007b A[Catch: all -> 0x0062, TryCatch #0 {all -> 0x0062, blocks: (B:4:0x0002, B:6:0x0017, B:8:0x001d, B:15:0x0036, B:17:0x0051, B:18:0x0057, B:25:0x008b, B:11:0x0029, B:21:0x0064, B:23:0x007b, B:24:0x0081), top: B:33:0x0002 }] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized Object d(int i11, Class cls) {
        e eVar;
        h hVarG;
        d dVar;
        try {
            Integer num = (Integer) g(cls).ceilingKey(Integer.valueOf(i11));
            if (num == null) {
                eVar = (e) this.f34426d;
                hVarG = (h) ((ArrayDeque) eVar.f21090c).poll();
                if (hVarG == null) {
                    hVarG = eVar.G();
                }
                dVar = (d) hVarG;
                dVar.f34420b = i11;
                dVar.f34421c = cls;
            } else {
                int i12 = this.f34424b;
                if (i12 != 0 && this.f34423a / i12 < 2) {
                    if (num.intValue() > i11 * 8) {
                        eVar = (e) this.f34426d;
                        hVarG = (h) ((ArrayDeque) eVar.f21090c).poll();
                        if (hVarG == null) {
                            hVarG = eVar.G();
                        }
                        dVar = (d) hVarG;
                        dVar.f34420b = i11;
                        dVar.f34421c = cls;
                    }
                }
                e eVar2 = (e) this.f34426d;
                int iIntValue = num.intValue();
                h hVarG2 = (h) ((ArrayDeque) eVar2.f21090c).poll();
                if (hVarG2 == null) {
                    hVarG2 = eVar2.G();
                }
                dVar = (d) hVarG2;
                dVar.f34420b = iIntValue;
                dVar.f34421c = cls;
            }
        } finally {
        }
        return f(dVar, cls);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public b e(Class cls) {
        b bVar;
        HashMap map = (HashMap) this.f34428f;
        b bVar2 = (b) map.get(cls);
        if (bVar2 != null) {
            return bVar2;
        }
        if (cls.equals(int[].class)) {
            bVar = new b(1);
        } else {
            if (!cls.equals(byte[].class)) {
                throw new IllegalArgumentException("No array pool found for: ".concat(cls.getSimpleName()));
            }
            bVar = new b(0);
        }
        map.put(cls, bVar);
        return bVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public Object f(d dVar, Class cls) {
        b bVarE = e(cls);
        Object objN = ((ce) this.f34425c).n(dVar);
        if (objN != null) {
            this.f34424b -= bVarE.b() * bVarE.a(objN);
            b(bVarE.a(objN), cls);
        }
        if (objN != null) {
            return objN;
        }
        Log.isLoggable(bVarE.c(), 2);
        int i11 = dVar.f34420b;
        switch (bVarE.f34414a) {
            case 0:
                return new byte[i11];
            default:
                return new int[i11];
        }
    }

    public NavigableMap g(Class cls) {
        HashMap map = (HashMap) this.f34427e;
        NavigableMap treeMap = (NavigableMap) map.get(cls);
        if (treeMap == null) {
            treeMap = new TreeMap();
            map.put(cls, treeMap);
        }
        return treeMap;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void h(Object obj) {
        try {
            Class<?> cls = obj.getClass();
            b bVarE = e(cls);
            int iA = bVarE.a(obj);
            int iB = bVarE.b() * iA;
            if (iB <= this.f34423a / 2) {
                e eVar = (e) this.f34426d;
                h hVarG = (h) ((ArrayDeque) eVar.f21090c).poll();
                if (hVarG == null) {
                    hVarG = eVar.G();
                }
                d dVar = (d) hVarG;
                dVar.f34420b = iA;
                dVar.f34421c = cls;
                ((ce) this.f34425c).w(dVar, obj);
                NavigableMap navigableMapG = g(cls);
                Integer num = (Integer) navigableMapG.get(Integer.valueOf(dVar.f34420b));
                Integer numValueOf = Integer.valueOf(dVar.f34420b);
                int iIntValue = 1;
                if (num != null) {
                    iIntValue = 1 + num.intValue();
                }
                navigableMapG.put(numValueOf, Integer.valueOf(iIntValue));
                this.f34424b += iB;
                c(this.f34423a);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public f(t tVar, t tVar2, int i11, int i12, t2.k kVar, l2.g gVar) {
        this.f34425c = tVar;
        this.f34426d = tVar2;
        this.f34423a = i11;
        this.f34424b = i12;
        this.f34427e = kVar;
        this.f34428f = gVar;
    }
}
