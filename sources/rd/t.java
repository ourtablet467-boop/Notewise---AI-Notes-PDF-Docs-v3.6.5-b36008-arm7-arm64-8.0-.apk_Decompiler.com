package rd;

import android.os.Parcel;
import android.os.Parcelable;
import na.tf;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class t implements q9.b {
    public static final Parcelable.Creator<t> CREATOR = new b(5);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f38068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f38069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f38070d;

    public t(boolean z5) {
        this.f38070d = z5;
        this.f38069c = null;
        this.f38068b = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.h(parcel, 1, this.f38068b);
        tf.h(parcel, 2, this.f38069c);
        tf.l(parcel, 3, 4);
        parcel.writeInt(this.f38070d ? 1 : 0);
        tf.n(iM, parcel);
    }

    public t(String str, String str2, boolean z5) {
        e0.d(str);
        e0.d(str2);
        this.f38068b = str;
        this.f38069c = str2;
        k.d(str2);
        this.f38070d = z5;
    }
}
