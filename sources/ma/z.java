package ma;

import com.google.android.gms.internal.mlkit_vision_digital_ink_common.zzcq;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f29113f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f29114g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadLocal f29115a = new ThreadLocal();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f29116b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m0 f29117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y1 f29118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f29119e;

    static {
        x xVar = x.f29090d;
        f29113f = 1;
        f29114g = 2;
    }

    public z(o0 o0Var, int i11, HashMap map, ArrayList arrayList, int i12, int i13, ArrayList arrayList2) {
        o1 o1Var;
        m0 m0Var = new m0(map, arrayList2);
        this.f29117c = m0Var;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(b2.A);
        arrayList3.add(i12 == 1 ? p1.f28868d : new q1(0));
        arrayList3.add(o0Var);
        arrayList3.addAll(arrayList);
        arrayList3.add(b2.f28702p);
        arrayList3.add(b2.f28694g);
        arrayList3.add(b2.f28691d);
        arrayList3.add(b2.f28692e);
        arrayList3.add(b2.f28693f);
        n1 n1Var = b2.k;
        arrayList3.add(new a2(Long.TYPE, Long.class, n1Var));
        arrayList3.add(new a2(Double.TYPE, Double.class, new n1(1)));
        arrayList3.add(new a2(Float.TYPE, Float.class, new n1(2)));
        if (i13 == 2) {
            o1Var = p1.f28867c;
        } else {
            int i14 = 0;
            o1Var = new o1(new p1(i13, i14), i14);
        }
        arrayList3.add(o1Var);
        arrayList3.add(b2.f28695h);
        arrayList3.add(b2.f28696i);
        arrayList3.add(new y1(AtomicLong.class, new h2(n1Var, 1).b(), 0));
        int i15 = 0;
        arrayList3.add(new y1(AtomicLongArray.class, new h2(n1Var, 2).b(), i15));
        arrayList3.add(b2.f28697j);
        arrayList3.add(b2.f28698l);
        arrayList3.add(b2.f28703q);
        arrayList3.add(b2.f28704r);
        arrayList3.add(new y1(BigDecimal.class, b2.f28699m, i15));
        arrayList3.add(new y1(BigInteger.class, b2.f28700n, i15));
        arrayList3.add(new y1(v0.class, b2.f28701o, i15));
        arrayList3.add(b2.f28705s);
        arrayList3.add(b2.f28706t);
        arrayList3.add(b2.f28708v);
        arrayList3.add(b2.f28709w);
        arrayList3.add(b2.f28711y);
        arrayList3.add(b2.f28707u);
        arrayList3.add(b2.f28689b);
        arrayList3.add(j1.f28765e);
        arrayList3.add(b2.f28710x);
        if (i2.f28757a) {
            arrayList3.add(i2.f28759c);
            arrayList3.add(i2.f28758b);
            arrayList3.add(i2.f28760d);
        }
        arrayList3.add(j1.f28764d);
        arrayList3.add(b2.f28688a);
        arrayList3.add(new k1(m0Var, 0));
        arrayList3.add(new k1(m0Var, 1));
        y1 y1Var = new y1(m0Var);
        this.f29118d = y1Var;
        arrayList3.add(y1Var);
        arrayList3.add(b2.B);
        arrayList3.add(new x1(m0Var, i11, o0Var, y1Var, arrayList2));
        this.f29119e = Collections.unmodifiableList(arrayList3);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final g0 a(j2 j2Var) {
        boolean z5;
        ConcurrentHashMap concurrentHashMap = this.f29116b;
        g0 g0Var = (g0) concurrentHashMap.get(j2Var);
        if (g0Var != null) {
            return g0Var;
        }
        ThreadLocal threadLocal = this.f29115a;
        Map map = (Map) threadLocal.get();
        boolean z11 = false;
        if (map == null) {
            map = new HashMap();
            threadLocal.set(map);
            z5 = true;
        } else {
            g0 g0Var2 = (g0) map.get(j2Var);
            if (g0Var2 != null) {
                return g0Var2;
            }
            z5 = false;
        }
        try {
            h2 h2Var = new h2();
            g0 g0VarA = null;
            h2Var.f28754b = null;
            map.put(j2Var, h2Var);
            Iterator it = this.f29119e.iterator();
            while (it.hasNext()) {
                g0VarA = ((h0) it.next()).a(this, j2Var);
                if (g0VarA != null) {
                    if (h2Var.f28754b != null) {
                        throw new AssertionError("Delegate is already set");
                    }
                    h2Var.f28754b = g0VarA;
                    map.put(j2Var, g0VarA);
                    break;
                }
            }
            if (z5) {
                threadLocal.remove();
                z11 = true;
            }
            if (g0VarA == null) {
                throw new IllegalArgumentException("GSON (2.12.1) cannot handle ".concat(String.valueOf(j2Var)));
            }
            if (z11) {
                concurrentHashMap.putAll(map);
            }
            return g0VarA;
        } catch (Throwable th2) {
            if (z5) {
                threadLocal.remove();
            }
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 6, instructions: 6 */
    public final Object b(k2 k2Var, j2 j2Var) {
        Class cls;
        int i11 = k2Var.f28781c;
        boolean z5 = true;
        if (i11 == 2) {
            k2Var.f28781c = 1;
        }
        try {
            try {
                try {
                    try {
                        k2Var.b1();
                        z5 = false;
                        g0 g0VarA = a(j2Var);
                        Class cls2 = j2Var.f28769a;
                        Object objA = g0VarA.a(k2Var);
                        if (cls2 == Integer.TYPE) {
                            cls = Integer.class;
                        } else if (cls2 == Float.TYPE) {
                            cls = Float.class;
                        } else if (cls2 == Byte.TYPE) {
                            cls = Byte.class;
                        } else if (cls2 == Double.TYPE) {
                            cls = Double.class;
                        } else if (cls2 == Long.TYPE) {
                            cls = Long.class;
                        } else if (cls2 == Character.TYPE) {
                            cls = Character.class;
                        } else if (cls2 == Boolean.TYPE) {
                            cls = Boolean.class;
                        } else if (cls2 == Short.TYPE) {
                            cls = Short.class;
                        } else {
                            cls = cls2 == Void.TYPE ? Void.class : cls2;
                        }
                        if (objA == null || cls.isInstance(objA)) {
                            if (i11 == 0) {
                                throw null;
                            }
                            k2Var.f28781c = i11;
                            return objA;
                        }
                        throw new ClassCastException("Type adapter '" + g0VarA.toString() + "' returned wrong type; requested " + String.valueOf(cls2) + " but got instance of " + String.valueOf(objA.getClass()) + "\nVerify that the adapter was registered for the correct type.");
                    } catch (AssertionError e10) {
                        throw new AssertionError("AssertionError (GSON 2.12.1): " + e10.getMessage(), e10);
                    }
                } catch (IllegalStateException e11) {
                    throw new zzcq(e11);
                }
            } catch (EOFException e12) {
                if (!z5) {
                    throw new zzcq(e12);
                }
                if (i11 == 0) {
                    throw null;
                }
                k2Var.f28781c = i11;
                return null;
            } catch (IOException e13) {
                throw new zzcq(e13);
            }
        } catch (Throwable th2) {
            if (i11 == 0) {
                throw null;
            }
            k2Var.f28781c = i11;
            throw th2;
        }
    }

    public final String toString() {
        return n2.q.j("{serializeNulls:false,factories:", String.valueOf(this.f29119e), ",instanceCreators:", this.f29117c.f28812a.toString(), "}");
    }
}
