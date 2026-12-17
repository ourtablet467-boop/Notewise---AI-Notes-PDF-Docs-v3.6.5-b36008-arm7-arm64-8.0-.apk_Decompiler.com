package y30;

import java.util.concurrent.atomic.AtomicReference;
import q30.e;
import xt.c;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends AtomicReference implements r30.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f45931b;

    public a(e eVar) {
        this.f45931b = eVar;
    }

    public final boolean a(Throwable th2) {
        r30.b bVar;
        if (th2 == null) {
            th2 = b40.b.a("onError called with a null Throwable.");
        }
        Object obj = get();
        u30.b bVar2 = u30.b.f40820b;
        if (obj == bVar2 || (bVar = (r30.b) getAndSet(bVar2)) == bVar2) {
            return false;
        }
        try {
            this.f45931b.onError(th2);
        } finally {
            if (bVar != null) {
                bVar.dispose();
            }
        }
    }

    @Override // r30.b
    public final void dispose() {
        u30.b.a(this);
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        return c.e(a.class.getSimpleName(), "{", super.toString(), "}");
    }
}
