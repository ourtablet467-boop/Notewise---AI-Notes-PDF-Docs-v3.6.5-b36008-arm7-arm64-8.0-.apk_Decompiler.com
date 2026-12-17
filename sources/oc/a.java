package oc;

import android.os.Parcel;
import android.os.Parcelable;
import n9.r;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new r(2);

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        b bVar = (b) this;
        parcel.writeParcelable(bVar.f32519b, 0);
        parcel.writeInt(bVar.f32520c ? 1 : 0);
    }
}
