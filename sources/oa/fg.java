package oa;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class fg extends com.google.android.gms.internal.measurement.j6 implements hg {
    public final eg V(z9.b bVar, kg kgVar) {
        eg egVar;
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f6268c);
        int i11 = s.f32341a;
        parcelObtain.writeStrongBinder(bVar);
        parcelObtain.writeInt(1);
        kgVar.writeToParcel(parcelObtain, 0);
        Parcel parcelN = N(1, parcelObtain);
        IBinder strongBinder = parcelN.readStrongBinder();
        if (strongBinder == null) {
            egVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter");
            egVar = iInterfaceQueryLocalInterface instanceof eg ? (eg) iInterfaceQueryLocalInterface : new eg(strongBinder, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenter", 6);
        }
        parcelN.recycle();
        return egVar;
    }
}
