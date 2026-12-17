package s1;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b0 implements Parcelable {
    public static final Parcelable.Creator<b0> CREATOR = new bc.b(12);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f38579b;

    public b0(Bundle bundle) {
        this.f38579b = bundle;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeBundle(this.f38579b);
    }

    public b0(Parcel parcel, ClassLoader classLoader) {
        Bundle bundle = parcel.readBundle();
        this.f38579b = bundle;
        if (classLoader != null && bundle != null) {
            bundle.setClassLoader(classLoader);
        }
    }
}
