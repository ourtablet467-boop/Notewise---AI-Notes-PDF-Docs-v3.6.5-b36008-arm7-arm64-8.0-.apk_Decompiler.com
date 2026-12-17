package aa;

import android.os.Parcel;
import com.google.android.gms.internal.measurement.j6;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l extends j6 {
    public final z9.a V(z9.b bVar, String str, int i11) {
        Parcel parcelM = M();
        ha.h.b(parcelM, bVar);
        parcelM.writeString(str);
        parcelM.writeInt(i11);
        Parcel parcelK = K(2, parcelM);
        z9.a aVarM = z9.b.M(parcelK.readStrongBinder());
        parcelK.recycle();
        return aVarM;
    }

    public final z9.a W(z9.b bVar, String str, int i11) {
        Parcel parcelM = M();
        ha.h.b(parcelM, bVar);
        parcelM.writeString(str);
        parcelM.writeInt(i11);
        Parcel parcelK = K(4, parcelM);
        z9.a aVarM = z9.b.M(parcelK.readStrongBinder());
        parcelK.recycle();
        return aVarM;
    }

    public final z9.a X(z9.b bVar, String str, boolean z5, long j11) {
        Parcel parcelM = M();
        ha.h.b(parcelM, bVar);
        parcelM.writeString(str);
        parcelM.writeInt(z5 ? 1 : 0);
        parcelM.writeLong(j11);
        Parcel parcelK = K(7, parcelM);
        z9.a aVarM = z9.b.M(parcelK.readStrongBinder());
        parcelK.recycle();
        return aVarM;
    }

    public final z9.a Y(z9.b bVar, String str, int i11, z9.b bVar2) {
        Parcel parcelM = M();
        ha.h.b(parcelM, bVar);
        parcelM.writeString(str);
        parcelM.writeInt(i11);
        ha.h.b(parcelM, bVar2);
        Parcel parcelK = K(8, parcelM);
        z9.a aVarM = z9.b.M(parcelK.readStrongBinder());
        parcelK.recycle();
        return aVarM;
    }
}
