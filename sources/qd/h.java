package qd;

import android.os.Parcel;
import android.os.Parcelable;
import na.tf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h extends ba.f {
    public static final Parcelable.Creator<h> CREATOR = new n9.r(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f36710c;

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public h(String str, String str2) {
        if (str == null && str2 == null) {
            throw new IllegalArgumentException("Must specify an idToken or an accessToken.");
        }
        if (str != null && str.length() == 0) {
            throw new IllegalArgumentException("idToken cannot be empty");
        }
        if (str2 != null && str2.length() == 0) {
            throw new IllegalArgumentException("accessToken cannot be empty");
        }
        this.f36709b = str;
        this.f36710c = str2;
    }

    @Override // ba.f
    public final String g() {
        return "google.com";
    }

    @Override // ba.f
    public final ba.f h() {
        return new h(this.f36709b, this.f36710c);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.h(parcel, 1, this.f36709b);
        tf.h(parcel, 2, this.f36710c);
        tf.n(iM, parcel);
    }
}
