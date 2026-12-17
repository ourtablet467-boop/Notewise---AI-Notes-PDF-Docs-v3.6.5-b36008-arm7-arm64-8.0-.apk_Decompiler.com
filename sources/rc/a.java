package rc;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends f0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ IBinder f37979h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ii.a f37980i;

    public a(ii.a aVar, IBinder iBinder) {
        this.f37979h = iBinder;
        this.f37980i = aVar;
    }

    @Override // rc.f0
    public final void b() {
        c cVar = (c) this.f37980i.f23369c;
        h0 h0Var = cVar.f37992i;
        ArrayList arrayList = cVar.f37987d;
        cVar.f37996n = (IInterface) h0Var.a(this.f37979h);
        e0 e0Var = cVar.f37985b;
        int i11 = 0;
        e0Var.c("linkToDeath", new Object[0]);
        try {
            cVar.f37996n.asBinder().linkToDeath(cVar.k, 0);
        } catch (RemoteException e10) {
            e0Var.b(e10, "linkToDeath failed", new Object[0]);
        }
        cVar.f37990g = false;
        int size = arrayList.size();
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            ((Runnable) obj).run();
        }
        arrayList.clear();
    }
}
