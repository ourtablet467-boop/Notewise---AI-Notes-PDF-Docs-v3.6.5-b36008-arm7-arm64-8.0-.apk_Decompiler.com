package p9;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h0 extends da.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f34493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34494c;

    public h0(f fVar, int i11) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", 3);
        this.f34493b = fVar;
        this.f34494c = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // da.f
    public final boolean L(int i11, Parcel parcel, Parcel parcel2) {
        if (i11 == 1) {
            int i12 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) ha.h.a(parcel, Bundle.CREATOR);
            ha.h.c(parcel);
            e0.h(this.f34493b, "onPostInitComplete can be called only once per call to getRemoteService");
            f fVar = this.f34493b;
            int i13 = this.f34494c;
            fVar.getClass();
            j0 j0Var = new j0(fVar, i12, strongBinder, bundle);
            g0 g0Var = fVar.k;
            g0Var.sendMessage(g0Var.obtainMessage(1, i13, -1, j0Var));
            this.f34493b = null;
        } else if (i11 == 2) {
            parcel.readInt();
            ha.h.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i11 != 3) {
                return false;
            }
            int i14 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            l0 l0Var = (l0) ha.h.a(parcel, l0.CREATOR);
            ha.h.c(parcel);
            f fVar2 = this.f34493b;
            e0.h(fVar2, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            e0.g(l0Var);
            fVar2.B = l0Var;
            if (fVar2.t()) {
                i iVar = l0Var.f34524e;
                o oVarA = o.a();
                p pVar = iVar == null ? null : iVar.f34495b;
                synchronized (oVarA) {
                    try {
                        if (pVar == null) {
                            pVar = o.f34548d;
                        } else {
                            p pVar2 = (p) oVarA.f34549b;
                            if (pVar2 == null || pVar2.f34551b < pVar.f34551b) {
                                oVarA.f34549b = pVar;
                            }
                        }
                        oVarA.f34549b = pVar;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            Bundle bundle2 = l0Var.f34521b;
            e0.h(this.f34493b, "onPostInitComplete can be called only once per call to getRemoteService");
            f fVar3 = this.f34493b;
            int i15 = this.f34494c;
            fVar3.getClass();
            j0 j0Var2 = new j0(fVar3, i14, strongBinder2, bundle2);
            g0 g0Var2 = fVar3.k;
            g0Var2.sendMessage(g0Var2.obtainMessage(1, i15, -1, j0Var2));
            this.f34493b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
