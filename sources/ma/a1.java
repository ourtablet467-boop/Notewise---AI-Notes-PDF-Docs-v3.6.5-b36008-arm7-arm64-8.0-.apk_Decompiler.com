package ma;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a1 extends AbstractMap implements Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final w0 f28674j = new w0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f28676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public z0 f28677d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z0 f28680g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public y0 f28681h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public y0 f28682i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f28678e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28679f = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w0 f28675b = f28674j;

    public a1(boolean z5) {
        this.f28676c = z5;
        this.f28680g = new z0(z5);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final z0 a(Object obj, boolean z5) {
        int iCompareTo;
        z0 z0Var;
        z0 z0Var2 = this.f28677d;
        w0 w0Var = f28674j;
        w0 w0Var2 = this.f28675b;
        if (z0Var2 != null) {
            Comparable comparable = w0Var2 == w0Var ? (Comparable) obj : null;
            while (true) {
                Object obj2 = z0Var2.f29125g;
                iCompareTo = comparable != null ? comparable.compareTo(obj2) : w0Var2.compare(obj, obj2);
                if (iCompareTo == 0) {
                    return z0Var2;
                }
                z0 z0Var3 = iCompareTo < 0 ? z0Var2.f29121c : z0Var2.f29122d;
                if (z0Var3 == null) {
                    break;
                }
                z0Var2 = z0Var3;
            }
        } else {
            iCompareTo = 0;
        }
        if (!z5) {
            return null;
        }
        z0 z0Var4 = this.f28680g;
        if (z0Var2 != null) {
            z0 z0Var5 = z0Var2;
            z0Var = new z0(this.f28676c, z0Var5, obj, z0Var4, z0Var4.f29124f);
            if (iCompareTo < 0) {
                z0Var5.f29121c = z0Var;
            } else {
                z0Var5.f29122d = z0Var;
            }
            d(z0Var5, true);
        } else {
            if (w0Var2 == w0Var && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            z0Var = new z0(this.f28676c, null, obj, z0Var4, z0Var4.f29124f);
            this.f28677d = z0Var;
        }
        this.f28678e++;
        this.f28679f++;
        return z0Var;
    }

    public final void b(z0 z0Var, boolean z5) {
        z0 z0Var2;
        z0 z0Var3;
        int i11;
        if (z5) {
            z0 z0Var4 = z0Var.f29124f;
            z0Var4.f29123e = z0Var.f29123e;
            z0Var.f29123e.f29124f = z0Var4;
        }
        z0 z0Var5 = z0Var.f29121c;
        z0 z0Var6 = z0Var.f29122d;
        z0 z0Var7 = z0Var.f29120b;
        int i12 = 0;
        if (z0Var5 == null || z0Var6 == null) {
            if (z0Var5 != null) {
                e(z0Var, z0Var5);
                z0Var.f29121c = null;
            } else if (z0Var6 != null) {
                e(z0Var, z0Var6);
                z0Var.f29122d = null;
            } else {
                e(z0Var, null);
            }
            d(z0Var7, false);
            this.f28678e--;
            this.f28679f++;
            return;
        }
        if (z0Var5.f29128j > z0Var6.f29128j) {
            do {
                z0Var3 = z0Var5;
                z0Var5 = z0Var5.f29122d;
            } while (z0Var5 != null);
        } else {
            do {
                z0Var2 = z0Var6;
                z0Var6 = z0Var6.f29121c;
            } while (z0Var6 != null);
            z0Var3 = z0Var2;
        }
        b(z0Var3, false);
        z0 z0Var8 = z0Var.f29121c;
        if (z0Var8 != null) {
            i11 = z0Var8.f29128j;
            z0Var3.f29121c = z0Var8;
            z0Var8.f29120b = z0Var3;
            z0Var.f29121c = null;
        } else {
            i11 = 0;
        }
        z0 z0Var9 = z0Var.f29122d;
        if (z0Var9 != null) {
            i12 = z0Var9.f29128j;
            z0Var3.f29122d = z0Var9;
            z0Var9.f29120b = z0Var3;
            z0Var.f29122d = null;
        }
        z0Var3.f29128j = Math.max(i11, i12) + 1;
        e(z0Var, z0Var3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f28677d = null;
        this.f28678e = 0;
        this.f28679f++;
        z0 z0Var = this.f28680g;
        z0Var.f29124f = z0Var;
        z0Var.f29123e = z0Var;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        z0 z0VarA = null;
        if (obj != null) {
            try {
                z0VarA = a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return z0VarA != null;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0063  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c9 A[EDGE_INSN: B:68:0x00c9->B:65:0x00c9 BREAK  A[LOOP:0: B:3:0x0001->B:64:0x00c4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00a4 A[SYNTHETIC] */
    public final void d(z0 z0Var, boolean z5) {
        while (z0Var != null) {
            z0 z0Var2 = z0Var.f29121c;
            z0 z0Var3 = z0Var.f29122d;
            boolean z11 = false;
            int i11 = z0Var2 != null ? z0Var2.f29128j : 0;
            int i12 = z0Var3 != null ? z0Var3.f29128j : 0;
            int i13 = i11 - i12;
            boolean z12 = true;
            if (i13 == -2) {
                z0 z0Var4 = z0Var3.f29121c;
                z0 z0Var5 = z0Var3.f29122d;
                int i14 = (z0Var4 != null ? z0Var4.f29128j : 0) - (z0Var5 != null ? z0Var5.f29128j : 0);
                if (i14 != -1) {
                    if (i14 == 0) {
                        if (!z5) {
                        }
                        if (z12) {
                            break;
                        }
                    } else {
                        z12 = z5;
                    }
                    g(z0Var3);
                    f(z0Var);
                    if (z12) {
                        break;
                        break;
                    }
                } else {
                    z11 = z5;
                }
                f(z0Var);
                z12 = z11;
                if (z12) {
                    break;
                    break;
                }
            } else if (i13 == 2) {
                z0 z0Var6 = z0Var2.f29121c;
                z0 z0Var7 = z0Var2.f29122d;
                int i15 = (z0Var6 != null ? z0Var6.f29128j : 0) - (z0Var7 != null ? z0Var7.f29128j : 0);
                if (i15 != 1) {
                    if (i15 == 0) {
                        if (!z5) {
                        }
                        if (z12) {
                            return;
                        }
                    } else {
                        z12 = z5;
                    }
                    f(z0Var2);
                    g(z0Var);
                    if (z12) {
                        return;
                    }
                } else {
                    z11 = z5;
                }
                g(z0Var);
                z12 = z11;
                if (z12) {
                    return;
                }
            } else if (i13 == 0) {
                z0Var.f29128j = i11 + 1;
                if (z5) {
                    return;
                }
            } else {
                z0Var.f29128j = Math.max(i11, i12) + 1;
                if (!z5) {
                    return;
                }
            }
            z0Var = z0Var.f29120b;
        }
    }

    public final void e(z0 z0Var, z0 z0Var2) {
        z0 z0Var3 = z0Var.f29120b;
        z0Var.f29120b = null;
        if (z0Var2 != null) {
            z0Var2.f29120b = z0Var3;
        }
        if (z0Var3 == null) {
            this.f28677d = z0Var2;
        } else if (z0Var3.f29121c == z0Var) {
            z0Var3.f29121c = z0Var2;
        } else {
            z0Var3.f29122d = z0Var2;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        y0 y0Var = this.f28681h;
        if (y0Var == null) {
            y0Var = new y0(this, 0);
            this.f28681h = y0Var;
        }
        return y0Var;
    }

    public final void f(z0 z0Var) {
        z0 z0Var2 = z0Var.f29121c;
        z0 z0Var3 = z0Var.f29122d;
        z0 z0Var4 = z0Var3.f29121c;
        z0 z0Var5 = z0Var3.f29122d;
        z0Var.f29122d = z0Var4;
        if (z0Var4 != null) {
            z0Var4.f29120b = z0Var;
        }
        e(z0Var, z0Var3);
        z0Var3.f29121c = z0Var;
        z0Var.f29120b = z0Var3;
        int i11 = 0;
        int iMax = Math.max(z0Var2 != null ? z0Var2.f29128j : 0, z0Var4 != null ? z0Var4.f29128j : 0) + 1;
        z0Var.f29128j = iMax;
        if (z0Var5 != null) {
            i11 = z0Var5.f29128j;
        }
        z0Var3.f29128j = Math.max(iMax, i11) + 1;
    }

    public final void g(z0 z0Var) {
        z0 z0Var2 = z0Var.f29121c;
        z0 z0Var3 = z0Var.f29122d;
        z0 z0Var4 = z0Var2.f29121c;
        z0 z0Var5 = z0Var2.f29122d;
        z0Var.f29121c = z0Var5;
        if (z0Var5 != null) {
            z0Var5.f29120b = z0Var;
        }
        e(z0Var, z0Var2);
        z0Var2.f29122d = z0Var;
        z0Var.f29120b = z0Var2;
        int i11 = 0;
        int iMax = Math.max(z0Var3 != null ? z0Var3.f29128j : 0, z0Var5 != null ? z0Var5.f29128j : 0) + 1;
        z0Var.f29128j = iMax;
        if (z0Var4 != null) {
            i11 = z0Var4.f29128j;
        }
        z0Var2.f29128j = Math.max(iMax, i11) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        z0 z0VarA;
        if (obj != null) {
            try {
                z0VarA = a(obj, false);
            } catch (ClassCastException unused) {
                z0VarA = null;
            }
        } else {
            z0VarA = null;
        }
        if (z0VarA != null) {
            return z0VarA.f29127i;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        y0 y0Var = this.f28682i;
        if (y0Var == null) {
            y0Var = new y0(this, 1);
            this.f28682i = y0Var;
        }
        return y0Var;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        if (obj2 == null && !this.f28676c) {
            throw new NullPointerException("value == null");
        }
        z0 z0VarA = a(obj, true);
        Object obj3 = z0VarA.f29127i;
        z0VarA.f29127i = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        z0 z0VarA;
        if (obj != null) {
            try {
                z0VarA = a(obj, false);
            } catch (ClassCastException unused) {
                z0VarA = null;
            }
        } else {
            z0VarA = null;
        }
        if (z0VarA != null) {
            b(z0VarA, true);
        }
        if (z0VarA != null) {
            return z0VarA.f29127i;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f28678e;
    }
}
