package qd;

import android.os.Parcel;
import android.os.Parcelable;
import na.tf;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l extends ba.f {
    public static final Parcelable.Creator<l> CREATOR = new n9.r(20);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36720b;

    public l(String str) {
        e0.d(str);
        this.f36720b = str;
    }

    @Override // ba.f
    public final String g() {
        return "playgames.google.com";
    }

    @Override // ba.f
    public final ba.f h() {
        return new l(this.f36720b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.h(parcel, 1, this.f36720b);
        tf.n(iM, parcel);
    }
}
