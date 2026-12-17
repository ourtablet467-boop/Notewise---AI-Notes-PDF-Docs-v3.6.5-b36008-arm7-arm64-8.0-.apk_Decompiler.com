package o1;

import android.os.Build;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;
import q40.f;
import v0.q0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f31335e;

    public c() {
        if (vf.b.f43261e == null) {
            vf.b.f43261e = new vf.b(24);
        }
    }

    public int a(int i11) {
        if (i11 < this.f31334d) {
            return ((ByteBuffer) this.f31335e).getShort(this.f31333c + i11);
        }
        return 0;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void b() {
        if (((f) this.f31335e).f36491i != this.f31334d) {
            throw new ConcurrentModificationException();
        }
    }

    public abstract Object d(View view);

    public abstract void e(View view, Object obj);

    public void f() {
        while (true) {
            int i11 = this.f31332b;
            f fVar = (f) this.f31335e;
            if (i11 >= fVar.f36489g || fVar.f36486d[i11] >= 0) {
                break;
            } else {
                this.f31332b = i11 + 1;
            }
        }
    }

    public void g(View view, Object obj) {
        Object tag;
        v0.b bVar;
        if (Build.VERSION.SDK_INT >= this.f31333c) {
            e(view, obj);
            return;
        }
        if (Build.VERSION.SDK_INT >= this.f31333c) {
            tag = d(view);
        } else {
            tag = view.getTag(this.f31332b);
            if (!((Class) this.f31335e).isInstance(tag)) {
                tag = null;
            }
        }
        if (h(tag, obj)) {
            View.AccessibilityDelegate accessibilityDelegateC = q0.c(view);
            if (accessibilityDelegateC == null) {
                bVar = null;
            } else {
                bVar = accessibilityDelegateC instanceof v0.a ? ((v0.a) accessibilityDelegateC).f41789a : new v0.b(accessibilityDelegateC);
            }
            if (bVar == null) {
                bVar = new v0.b();
            }
            q0.m(view, bVar);
            view.setTag(this.f31332b, obj);
            q0.h(view, this.f31334d);
        }
    }

    public abstract boolean h(Object obj, Object obj2);

    public boolean hasNext() {
        return this.f31332b < ((f) this.f31335e).f36489g;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void remove() {
        f fVar = (f) this.f31335e;
        b();
        if (this.f31333c == -1) {
            throw new IllegalStateException("Call next() before removing element from the iterator.");
        }
        fVar.d();
        fVar.m(this.f31333c);
        this.f31333c = -1;
        this.f31334d = fVar.f36491i;
    }
}
