package um;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import s1.c1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new c1(7);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f41386c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "ShapeData{type=" + this.f41385b + ", touchPoints=" + this.f41386c + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f41385b);
        parcel.writeTypedList(this.f41386c);
    }
}
