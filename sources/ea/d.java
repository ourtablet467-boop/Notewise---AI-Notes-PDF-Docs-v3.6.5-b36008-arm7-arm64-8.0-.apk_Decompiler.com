package ea;

import android.os.IBinder;
import android.os.IInterface;
import p9.k;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d extends k {
    @Override // p9.f, com.google.android.gms.common.api.c
    public final int a() {
        return 17895000;
    }

    @Override // p9.f
    public final /* synthetic */ IInterface f(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.blockstore.internal.IBlockstoreService");
        return iInterfaceQueryLocalInterface instanceof e ? (e) iInterfaceQueryLocalInterface : new e(iBinder);
    }

    @Override // p9.f
    public final n9.d[] i() {
        return b.f18016e;
    }

    @Override // p9.f
    public final String o() {
        return "com.google.android.gms.auth.blockstore.internal.IBlockstoreService";
    }

    @Override // p9.f
    public final String p() {
        return "com.google.android.gms.auth.blockstore.service.START";
    }

    @Override // p9.f
    public final boolean q() {
        return true;
    }

    @Override // p9.f
    public final boolean t() {
        return true;
    }
}
