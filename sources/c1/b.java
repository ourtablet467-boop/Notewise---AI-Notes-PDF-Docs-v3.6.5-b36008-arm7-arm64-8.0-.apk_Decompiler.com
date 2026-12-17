package c1;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements Parcelable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Parcelable f3882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f3881c = new a();
    public static final Parcelable.Creator<b> CREATOR = new bc.b(2);

    public b() {
        this.f3882b = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.f3882b, i11);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public b(Parcelable parcelable) {
        if (parcelable == null) {
            throw new IllegalArgumentException("superState must not be null");
        }
        if (parcelable == f3881c) {
            parcelable = null;
        }
        this.f3882b = parcelable;
    }

    public b(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        if (parcelable == null) {
            parcelable = f3881c;
        }
        this.f3882b = parcelable;
    }
}
