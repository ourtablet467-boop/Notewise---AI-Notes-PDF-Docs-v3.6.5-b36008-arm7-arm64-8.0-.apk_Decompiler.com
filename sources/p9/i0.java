package p9;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i0 implements ServiceConnection {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f34502c;

    public i0(f fVar, int i11) {
        this.f34502c = fVar;
        this.f34501b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        int i11;
        int i12;
        f fVar = this.f34502c;
        if (iBinder == null) {
            synchronized (fVar.f34467l) {
                try {
                    i11 = fVar.f34474s;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (i11 == 3) {
                fVar.A = true;
                i12 = 5;
            } else {
                i12 = 4;
            }
            g0 g0Var = fVar.k;
            g0Var.sendMessage(g0Var.obtainMessage(i12, fVar.C.get(), 16));
            return;
        }
        synchronized (fVar.f34468m) {
            try {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                fVar.f34469n = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof a0)) ? new a0(iBinder) : (a0) iInterfaceQueryLocalInterface;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        f fVar2 = this.f34502c;
        int i13 = this.f34501b;
        fVar2.getClass();
        k0 k0Var = new k0(fVar2, 0, null);
        g0 g0Var2 = fVar2.k;
        g0Var2.sendMessage(g0Var2.obtainMessage(7, i13, -1, k0Var));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        f fVar = this.f34502c;
        synchronized (fVar.f34468m) {
            try {
                fVar.f34469n = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        f fVar2 = this.f34502c;
        int i11 = this.f34501b;
        g0 g0Var = fVar2.k;
        g0Var.sendMessage(g0Var.obtainMessage(6, i11, 1));
    }
}
