package pa;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class tg extends com.google.android.gms.internal.measurement.j6 implements vg {
    public final sg V(z9.b bVar) {
        sg sgVar;
        Parcel parcelM = M();
        int i11 = u.f35018a;
        parcelM.writeStrongBinder(bVar);
        Parcel parcelN = N(1, parcelM);
        IBinder strongBinder = parcelN.readStrongBinder();
        if (strongBinder == null) {
            sgVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.mlkit.vision.text.aidls.ITextRecognizer");
            sgVar = iInterfaceQueryLocalInterface instanceof sg ? (sg) iInterfaceQueryLocalInterface : new sg(strongBinder);
        }
        parcelN.recycle();
        return sgVar;
    }

    public final sg W(z9.b bVar, ah ahVar) {
        sg sgVar;
        Parcel parcelM = M();
        int i11 = u.f35018a;
        parcelM.writeStrongBinder(bVar);
        parcelM.writeInt(1);
        ahVar.writeToParcel(parcelM, 0);
        Parcel parcelN = N(2, parcelM);
        IBinder strongBinder = parcelN.readStrongBinder();
        if (strongBinder == null) {
            sgVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.mlkit.vision.text.aidls.ITextRecognizer");
            sgVar = iInterfaceQueryLocalInterface instanceof sg ? (sg) iInterfaceQueryLocalInterface : new sg(strongBinder);
        }
        parcelN.recycle();
        return sgVar;
    }
}
