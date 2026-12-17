package m9;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import na.sf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28639a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f28639a) {
            case 0:
                int iS = sf.s(parcel);
                Intent intent = null;
                while (parcel.dataPosition() < iS) {
                    int i11 = parcel.readInt();
                    if (((char) i11) != 1) {
                        sf.r(parcel, i11);
                    } else {
                        intent = (Intent) sf.e(parcel, i11, Intent.CREATOR);
                    }
                }
                sf.j(parcel, iS);
                return new a(intent);
            default:
                return new h(parcel.readStrongBinder());
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        switch (this.f28639a) {
            case 0:
                return new a[i11];
            default:
                return new h[i11];
        }
    }
}
