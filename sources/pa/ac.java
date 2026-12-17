package pa;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class ac extends q9.a {
    public static final Parcelable.Creator<ac> CREATOR = new c3(3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f34619b;

    public ac(String str) {
        this.f34619b = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = na.tf.m(20293, parcel);
        na.tf.h(parcel, 2, this.f34619b);
        na.tf.n(iM, parcel);
    }
}
