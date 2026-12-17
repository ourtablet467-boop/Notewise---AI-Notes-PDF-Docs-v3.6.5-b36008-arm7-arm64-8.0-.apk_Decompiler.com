package oa;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class eg extends com.google.android.gms.internal.measurement.j6 {
    public final jg V(z9.b bVar, bg bgVar) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f6268c);
        int i11 = s.f32341a;
        parcelObtain.writeStrongBinder(bVar);
        parcelObtain.writeInt(1);
        bgVar.writeToParcel(parcelObtain, 0);
        Parcel parcelN = N(3, parcelObtain);
        jg jgVarCreateFromParcel = parcelN.readInt() == 0 ? null : jg.CREATOR.createFromParcel(parcelN);
        parcelN.recycle();
        return jgVarCreateFromParcel;
    }
}
