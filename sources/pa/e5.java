package pa;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e5 extends com.google.android.gms.internal.measurement.j6 implements g7 {
    public final d4 V(z9.b bVar, ac acVar) {
        d4 d4Var;
        Parcel parcelM = M();
        int i11 = u.f35018a;
        parcelM.writeStrongBinder(bVar);
        parcelM.writeInt(1);
        acVar.writeToParcel(parcelM, 0);
        Parcel parcelN = N(1, parcelM);
        IBinder strongBinder = parcelN.readStrongBinder();
        if (strongBinder == null) {
            d4Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.vision.text.internal.client.INativeTextRecognizer");
            d4Var = iInterfaceQueryLocalInterface instanceof d4 ? (d4) iInterfaceQueryLocalInterface : new d4(strongBinder, "com.google.android.gms.vision.text.internal.client.INativeTextRecognizer", 7);
        }
        parcelN.recycle();
        return d4Var;
    }
}
