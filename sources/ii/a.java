package ii;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.Objects;
import oc.e;
import pc.i;
import pc.j;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements ServiceConnection {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f23368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f23369c;

    public /* synthetic */ a(Object obj, int i11) {
        this.f23368b = i11;
        this.f23369c = obj;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ni.c cVar;
        int i11 = this.f23368b;
        Object obj = this.f23369c;
        switch (i11) {
            case 0:
                d dVar = (d) obj;
                int i12 = ni.b.f30783a;
                if (iBinder == null) {
                    cVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.xiaomi.touchservice.pencilengine.IPencilEngine");
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ni.c)) {
                        ni.a aVar = new ni.a();
                        aVar.f30782a = iBinder;
                        cVar = aVar;
                    } else {
                        cVar = (ni.c) iInterfaceQueryLocalInterface;
                    }
                }
                dVar.f23389h = cVar;
                try {
                    iBinder.linkToDeath(dVar, 0);
                    dVar.f23383b.sendEmptyMessage(0);
                    Objects.toString(dVar.f23389h);
                    return;
                } catch (RemoteException e10) {
                    throw new IllegalStateException(e10);
                }
            case 1:
                j jVar = (j) obj;
                jVar.f35305b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                jVar.a().post(new e(this, iBinder));
                return;
            default:
                rc.c cVar2 = (rc.c) obj;
                cVar2.f37985b.c("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                cVar2.a().post(new rc.a(this, iBinder));
                return;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.f23368b) {
            case 0:
                d dVar = (d) this.f23369c;
                ((ni.a) dVar.f23389h).f30782a.unlinkToDeath(dVar, 0);
                dVar.f23389h = null;
                break;
            case 1:
                j jVar = (j) this.f23369c;
                jVar.f35305b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                jVar.a().post(new i(this, 1));
                break;
            default:
                rc.c cVar = (rc.c) this.f23369c;
                cVar.f37985b.c("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                cVar.a().post(new rc.b(this));
                break;
        }
    }

    public /* synthetic */ a(rc.c cVar) {
        this.f23368b = 2;
        Objects.requireNonNull(cVar);
        this.f23369c = cVar;
    }
}
