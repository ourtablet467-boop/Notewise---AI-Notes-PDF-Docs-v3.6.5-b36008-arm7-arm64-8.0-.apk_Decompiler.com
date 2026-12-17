package v50;

import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;
import la.q;
import n50.e0;
import na.qc;
import q30.e;
import t40.i;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends n50.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y30.a f42152e;

    public b(i iVar, y30.a aVar) {
        super(iVar, false, true);
        this.f42152e = aVar;
    }

    @Override // n50.a
    public final void W(Throwable th2, boolean z5) throws IllegalAccessException, InvocationTargetException {
        try {
            if (this.f42152e.a(th2)) {
                return;
            }
        } catch (Throwable th3) {
            qc.a(th2, th3);
        }
        if (th2 instanceof CancellationException) {
            return;
        }
        try {
            q.a(th2);
        } catch (Throwable th4) {
            qc.a(th2, th4);
            e0.p(th2, this.f29772d);
        }
    }

    @Override // n50.a
    public final void X(Object obj) throws IllegalAccessException, InvocationTargetException {
        r30.b bVar;
        try {
            y30.a aVar = this.f42152e;
            e eVar = aVar.f45931b;
            Object obj2 = aVar.get();
            u30.b bVar2 = u30.b.f40820b;
            if (obj2 == bVar2 || (bVar = (r30.b) aVar.getAndSet(bVar2)) == bVar2) {
                return;
            }
            try {
                if (obj == null) {
                    eVar.onError(b40.b.a("onSuccess called with a null value."));
                } else {
                    eVar.onSuccess(obj);
                }
                if (bVar != null) {
                    bVar.dispose();
                }
            } catch (Throwable th2) {
                if (bVar != null) {
                    bVar.dispose();
                }
                throw th2;
            }
        } catch (Throwable th3) {
            if (th3 instanceof CancellationException) {
                return;
            }
            try {
                q.a(th3);
            } catch (Throwable th4) {
                qc.a(th3, th4);
                e0.p(th3, this.f29772d);
            }
        }
    }
}
