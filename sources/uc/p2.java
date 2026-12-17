package uc;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p2 extends e5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f41284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f41285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Iterator f41286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f41287f;

    public p2() {
        this.f41283b = 2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        Object next;
        tc.b.q(this.f41283b != 4);
        int iE = z.d.e(this.f41283b);
        if (iE == 0) {
            return true;
        }
        if (iE != 2) {
            this.f41283b = 4;
            switch (this.f41285d) {
                case 0:
                    do {
                        Iterator it = this.f41286e;
                        if (!it.hasNext()) {
                            this.f41283b = 3;
                            next = null;
                        } else {
                            next = it.next();
                        }
                        break;
                    } while (!((tc.p) this.f41287f).apply(next));
                    break;
                default:
                    do {
                        Iterator it2 = this.f41286e;
                        if (!it2.hasNext()) {
                            this.f41283b = 3;
                            next = null;
                        } else {
                            next = it2.next();
                        }
                        break;
                    } while (!((Set) ((com.google.protobuf.c1) this.f41287f).f9813d).contains(next));
                    break;
            }
            this.f41284c = next;
            if (this.f41283b != 3) {
                this.f41283b = 1;
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f41283b = 2;
        Object obj = this.f41284c;
        this.f41284c = null;
        return obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public p2(Iterator it, tc.p pVar) {
        this();
        this.f41285d = 0;
        this.f41286e = it;
        this.f41287f = pVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public p2(com.google.protobuf.c1 c1Var) {
        this();
        this.f41285d = 1;
        this.f41287f = c1Var;
        this.f41286e = c1Var.f9812c.iterator();
    }
}
