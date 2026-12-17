package h5;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g0 implements q5.e, q5.d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final TreeMap f21883j = new TreeMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile String f21885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f21886d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double[] f21887e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String[] f21888f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[][] f21889g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f21890h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f21891i;

    public g0(int i11) {
        this.f21884b = i11;
        int i12 = i11 + 1;
        this.f21890h = new int[i12];
        this.f21886d = new long[i12];
        this.f21887e = new double[i12];
        this.f21888f = new String[i12];
        this.f21889g = new byte[i12][];
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static final g0 b(int i11, String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        TreeMap treeMap = f21883j;
        synchronized (treeMap) {
            try {
                Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i11));
                if (entryCeilingEntry == null) {
                    g0 g0Var = new g0(i11);
                    Intrinsics.checkNotNullParameter(query, "query");
                    g0Var.f21885c = query;
                    g0Var.f21891i = i11;
                    return g0Var;
                }
                treeMap.remove(entryCeilingEntry.getKey());
                g0 g0Var2 = (g0) entryCeilingEntry.getValue();
                g0Var2.getClass();
                Intrinsics.checkNotNullParameter(query, "query");
                g0Var2.f21885c = query;
                g0Var2.f21891i = i11;
                Intrinsics.checkNotNull(g0Var2);
                return g0Var2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // q5.d
    public final void H(double d11, int i11) {
        this.f21890h[i11] = 3;
        this.f21887e[i11] = d11;
    }

    @Override // q5.d
    public final void c(int i11, long j11) {
        this.f21890h[i11] = 2;
        this.f21886d[i11] = j11;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // q5.d
    public final void d(int i11, byte[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f21890h[i11] = 5;
        this.f21889g[i11] = value;
    }

    @Override // q5.d
    public final void f(int i11, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f21890h[i11] = 4;
        this.f21888f[i11] = value;
    }

    @Override // q5.d
    public final void g(int i11) {
        this.f21890h[i11] = 1;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // q5.e
    public final void i(q5.d statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        int i11 = this.f21891i;
        if (1 <= i11) {
            int i12 = 1;
            while (true) {
                int i13 = this.f21890h[i12];
                if (i13 == 1) {
                    statement.g(i12);
                } else if (i13 == 2) {
                    statement.c(i12, this.f21886d[i12]);
                } else if (i13 == 3) {
                    statement.H(this.f21887e[i12], i12);
                } else if (i13 == 4) {
                    String str = this.f21888f[i12];
                    if (str == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    statement.f(i12, str);
                } else if (i13 == 5) {
                    byte[] bArr = this.f21889g[i12];
                    if (bArr == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    statement.d(i12, bArr);
                }
                if (i12 != i11) {
                    i12++;
                }
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // q5.e
    public final String s() {
        String str = this.f21885c;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.");
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void t() {
        TreeMap treeMap = f21883j;
        synchronized (treeMap) {
            try {
                treeMap.put(Integer.valueOf(this.f21884b), this);
                if (treeMap.size() > 15) {
                    int size = treeMap.size() - 10;
                    Iterator it = treeMap.descendingKeySet().iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (true) {
                        int i11 = size - 1;
                        if (size <= 0) {
                            break;
                        }
                        it.next();
                        it.remove();
                        size = i11;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
