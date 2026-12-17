package xb;

import android.os.Parcel;
import android.os.Parcelable;
import s1.c1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j implements Parcelable {
    public static final Parcelable.Creator<j> CREATOR = new c1(22);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f45197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ub.k f45198c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f45197b);
        parcel.writeParcelable(this.f45198c, 0);
    }
}
