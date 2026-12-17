package rc;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class v extends o implements w {
    @Override // rc.o
    public final boolean a(int i11, Parcel parcel, Parcel parcel2, int i12) throws RemoteException {
        if (i11 == 2) {
            Parcelable.Creator creator = Bundle.CREATOR;
            Bundle bundle = (Bundle) q.a(parcel);
            q.b(parcel);
            e(bundle);
        } else if (i11 == 3) {
            Parcelable.Creator creator2 = Bundle.CREATOR;
            Bundle bundle2 = (Bundle) q.a(parcel);
            q.b(parcel);
            c(bundle2);
        } else if (i11 == 4) {
            Parcelable.Creator creator3 = Bundle.CREATOR;
            Bundle bundle3 = (Bundle) q.a(parcel);
            q.b(parcel);
            d(bundle3);
        } else {
            if (i11 != 5) {
                return false;
            }
            Parcelable.Creator creator4 = Bundle.CREATOR;
            Bundle bundle4 = (Bundle) q.a(parcel);
            q.b(parcel);
            b(bundle4);
        }
        return true;
    }
}
