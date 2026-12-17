package ma;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class y0 extends AbstractSet {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f29107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a1 f29108c;

    public /* synthetic */ y0(a1 a1Var, int i11) {
        this.f29107b = i11;
        this.f29108c = a1Var;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f29107b) {
            case 0:
                this.f29108c.clear();
                break;
            default:
                this.f29108c.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        z0 z0VarA;
        switch (this.f29107b) {
            case 0:
                boolean z5 = false;
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    a1 a1Var = this.f29108c;
                    a1Var.getClass();
                    Object key = entry.getKey();
                    z0 z0Var = null;
                    if (key != null) {
                        try {
                            z0VarA = a1Var.a(key, false);
                        } catch (ClassCastException unused) {
                            z0VarA = null;
                        }
                    } else {
                        z0VarA = null;
                    }
                    if (z0VarA != null && Objects.equals(z0VarA.f29127i, entry.getValue())) {
                        z0Var = z0VarA;
                    }
                    if (z0Var != null) {
                        z5 = true;
                    }
                    break;
                }
                return z5;
            default:
                return this.f29108c.containsKey(obj);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f29107b) {
            case 0:
                return new x0(this.f29108c, 0);
            default:
                return new x0(this.f29108c, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        z0 z0VarA;
        switch (this.f29107b) {
            case 0:
                boolean z5 = false;
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    a1 a1Var = this.f29108c;
                    a1Var.getClass();
                    Object key = entry.getKey();
                    z0 z0Var = null;
                    if (key != null) {
                        try {
                            z0VarA = a1Var.a(key, false);
                        } catch (ClassCastException unused) {
                            z0VarA = null;
                        }
                    } else {
                        z0VarA = null;
                    }
                    if (z0VarA != null && Objects.equals(z0VarA.f29127i, entry.getValue())) {
                        z0Var = z0VarA;
                    }
                    if (z0Var != null) {
                        z5 = true;
                        a1Var.b(z0Var, true);
                    }
                    break;
                }
                return z5;
            default:
                a1 a1Var2 = this.f29108c;
                a1Var2.getClass();
                z0 z0VarA2 = null;
                if (obj != null) {
                    try {
                        z0VarA2 = a1Var2.a(obj, false);
                        break;
                    } catch (ClassCastException unused2) {
                    }
                }
                if (z0VarA2 != null) {
                    a1Var2.b(z0VarA2, true);
                }
                return z0VarA2 != null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f29107b) {
            case 0:
                break;
        }
        return this.f29108c.f28678e;
    }
}
