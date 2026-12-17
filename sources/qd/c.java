package qd;

import android.os.Parcel;
import android.os.Parcelable;
import na.tf;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends ba.f {
    public static final Parcelable.Creator<c> CREATOR = new n9.r(25);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36702b;

    public c(String str) {
        e0.d(str);
        this.f36702b = str;
    }

    @Override // ba.f
    public final String g() {
        return "facebook.com";
    }

    @Override // ba.f
    public final ba.f h() {
        return new c(this.f36702b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.h(parcel, 1, this.f36702b);
        tf.n(iM, parcel);
    }
}
