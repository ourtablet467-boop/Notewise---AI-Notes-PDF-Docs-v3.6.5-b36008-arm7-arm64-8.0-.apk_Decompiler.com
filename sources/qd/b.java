package qd;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import na.tf;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends ba.f {
    public static final Parcelable.Creator<b> CREATOR = new n9.r(24);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f36698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f36699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f36700e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f36701f;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public b(String str, String str2, String str3, String str4, boolean z5) {
        e0.d(str);
        this.f36697b = str;
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            throw new IllegalArgumentException("Cannot create an EmailAuthCredential without a password or emailLink.");
        }
        this.f36698c = str2;
        this.f36699d = str3;
        this.f36700e = str4;
        this.f36701f = z5;
    }

    @Override // ba.f
    public final String g() {
        return "password";
    }

    @Override // ba.f
    public final ba.f h() {
        return new b(this.f36697b, this.f36698c, this.f36699d, this.f36700e, this.f36701f);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.h(parcel, 1, this.f36697b);
        tf.h(parcel, 2, this.f36698c);
        tf.h(parcel, 3, this.f36699d);
        tf.h(parcel, 4, this.f36700e);
        boolean z5 = this.f36701f;
        tf.l(parcel, 5, 4);
        parcel.writeInt(z5 ? 1 : 0);
        tf.n(iM, parcel);
    }
}
