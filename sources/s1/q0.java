package s1;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class q0 implements Parcelable {
    public static final Parcelable.Creator<q0> CREATOR = new n9.r(28);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f38739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f38740c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f38739b);
        parcel.writeInt(this.f38740c);
    }
}
