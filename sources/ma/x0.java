package ma;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class x0 implements Iterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public z0 f29094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z0 f29095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f29096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f29097e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f29098f;

    public x0(a1 a1Var, int i11) {
        this.f29098f = i11;
        Objects.requireNonNull(a1Var);
        this.f29097e = a1Var;
        this.f29094b = a1Var.f28680g.f29123e;
        this.f29095c = null;
        this.f29096d = a1Var.f28679f;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final z0 a() {
        z0 z0Var = this.f29094b;
        a1 a1Var = this.f29097e;
        if (z0Var == a1Var.f28680g) {
            throw new NoSuchElementException();
        }
        if (a1Var.f28679f != this.f29096d) {
            throw new ConcurrentModificationException();
        }
        this.f29094b = z0Var.f29123e;
        this.f29095c = z0Var;
        return z0Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f29094b != this.f29097e.f28680g;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Iterator
    public Object next() {
        switch (this.f29098f) {
            case 1:
                return a().f29125g;
            default:
                return a();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Iterator
    public final void remove() {
        z0 z0Var = this.f29095c;
        if (z0Var == null) {
            throw new IllegalStateException();
        }
        a1 a1Var = this.f29097e;
        a1Var.b(z0Var, true);
        this.f29095c = null;
        this.f29096d = a1Var.f28679f;
    }
}
