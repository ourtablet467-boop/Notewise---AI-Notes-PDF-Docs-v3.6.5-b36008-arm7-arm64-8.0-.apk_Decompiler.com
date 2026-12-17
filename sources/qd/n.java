package qd;

import android.os.Parcel;
import android.os.Parcelable;
import na.tf;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class n extends ba.f {
    public static final Parcelable.Creator<n> CREATOR = new n9.r(22);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f36726c;

    public n(String str, String str2) {
        e0.d(str);
        this.f36725b = str;
        e0.d(str2);
        this.f36726c = str2;
    }

    @Override // ba.f
    public final String g() {
        return "twitter.com";
    }

    @Override // ba.f
    public final ba.f h() {
        return new n(this.f36725b, this.f36726c);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.h(parcel, 1, this.f36725b);
        tf.h(parcel, 2, this.f36726c);
        tf.n(iM, parcel);
    }
}
