package rc;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends f0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f37981h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f37982i;

    public b(ii.a aVar) {
        this.f37982i = aVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // rc.f0
    public final void b() {
        switch (this.f37981h) {
            case 0:
                c cVar = (c) ((ii.a) this.f37982i).f23369c;
                cVar.f37985b.c("unlinkToDeath", new Object[0]);
                cVar.f37996n.asBinder().unlinkToDeath(cVar.k, 0);
                cVar.f37996n = null;
                cVar.f37990g = false;
                return;
            default:
                c cVar2 = (c) this.f37982i;
                synchronized (cVar2.f37989f) {
                    try {
                        if (cVar2.f37994l.get() > 0 && cVar2.f37994l.decrementAndGet() > 0) {
                            cVar2.f37985b.c("Leaving the connection open for other ongoing calls.", new Object[0]);
                            return;
                        }
                        if (cVar2.f37996n != null) {
                            cVar2.f37985b.c("Unbind from service.", new Object[0]);
                            cVar2.f37984a.unbindService(cVar2.f37995m);
                            cVar2.f37990g = false;
                            cVar2.f37996n = null;
                            cVar2.f37995m = null;
                        }
                        HashSet hashSet = cVar2.f37988e;
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            ((TaskCompletionSource) it.next()).trySetException(new RemoteException(String.valueOf(cVar2.f37986c).concat(" : Binder has died.")));
                        }
                        hashSet.clear();
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
        }
    }

    public b(c cVar) {
        Objects.requireNonNull(cVar);
        this.f37982i = cVar;
    }
}
