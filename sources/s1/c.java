package s1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new n9.r(27);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f38580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f38581c;

    public c(ArrayList arrayList, ArrayList arrayList2) {
        this.f38580b = arrayList;
        this.f38581c = arrayList2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeStringList(this.f38580b);
        parcel.writeTypedList(this.f38581c);
    }

    public c(Parcel parcel) {
        this.f38580b = parcel.createStringArrayList();
        this.f38581c = parcel.createTypedArrayList(b.CREATOR);
    }
}
