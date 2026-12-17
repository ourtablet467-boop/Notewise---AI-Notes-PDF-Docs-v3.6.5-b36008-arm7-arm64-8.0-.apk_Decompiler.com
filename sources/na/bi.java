package na;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.BitmapTeleporter;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class bi implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30084a;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f30084a) {
            case 0:
                int iS = sf.s(parcel);
                BitmapTeleporter bitmapTeleporter = null;
                while (parcel.dataPosition() < iS) {
                    int i11 = parcel.readInt();
                    if (((char) i11) != 1) {
                        sf.r(parcel, i11);
                    } else {
                        bitmapTeleporter = (BitmapTeleporter) sf.e(parcel, i11, BitmapTeleporter.CREATOR);
                    }
                }
                sf.j(parcel, iS);
                return new ai(bitmapTeleporter);
            default:
                int iS2 = sf.s(parcel);
                ArrayList arrayListI = null;
                while (parcel.dataPosition() < iS2) {
                    int i12 = parcel.readInt();
                    if (((char) i12) != 1) {
                        sf.r(parcel, i12);
                    } else {
                        arrayListI = sf.i(parcel, i12, ai.CREATOR);
                    }
                }
                sf.j(parcel, iS2);
                return new ci(arrayListI);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        switch (this.f30084a) {
            case 0:
                return new ai[i11];
            default:
                return new ci[i11];
        }
    }
}
