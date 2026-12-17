package pc;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import rc.e0;
import rc.f0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements IBinder.DeathRecipient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f35294b;

    public /* synthetic */ f(Object obj, int i11) {
        this.f35293a = i11;
        this.f35294b = obj;
    }

    /* JADX WARN: Unreachable blocks removed: 4, instructions: 4 */
    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        switch (this.f35293a) {
            case 0:
                j jVar = (j) this.f35294b;
                int i11 = 0;
                jVar.f35305b.b("reportBinderDeath", new Object[0]);
                if (jVar.f35312i.get() != null) {
                    throw new ClassCastException();
                }
                jVar.f35305b.b("%s : Binder has died.", jVar.f35306c);
                ArrayList arrayList = jVar.f35307d;
                int size = arrayList.size();
                while (true) {
                    while (true) {
                        if (i11 >= size) {
                            jVar.f35307d.clear();
                            synchronized (jVar.f35309f) {
                                jVar.c();
                                break;
                            }
                            return;
                        }
                        Object obj = arrayList.get(i11);
                        i11++;
                        RemoteException remoteException = new RemoteException(String.valueOf(jVar.f35306c).concat(" : Binder has died."));
                        TaskCompletionSource taskCompletionSource = ((e) obj).f35292b;
                        if (taskCompletionSource != null) {
                            taskCompletionSource.trySetException(remoteException);
                        }
                    }
                }
                break;
            default:
                rc.c cVar = (rc.c) this.f35294b;
                e0 e0Var = cVar.f37985b;
                int i12 = 0;
                e0Var.c("reportBinderDeath", new Object[0]);
                if (cVar.f37993j.get() != null) {
                    throw new ClassCastException();
                }
                e0Var.c("%s : Binder has died.", cVar.f37986c);
                ArrayList arrayList2 = cVar.f37987d;
                int size2 = arrayList2.size();
                while (i12 < size2) {
                    Object obj2 = arrayList2.get(i12);
                    i12++;
                    ((f0) obj2).a(new RemoteException(String.valueOf(cVar.f37986c).concat(" : Binder has died.")));
                }
                arrayList2.clear();
                synchronized (cVar.f37989f) {
                    HashSet hashSet = cVar.f37988e;
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        ((TaskCompletionSource) it.next()).trySetException(new RemoteException(String.valueOf(cVar.f37986c).concat(" : Binder has died.")));
                    }
                    hashSet.clear();
                    break;
                }
                return;
        }
    }
}
