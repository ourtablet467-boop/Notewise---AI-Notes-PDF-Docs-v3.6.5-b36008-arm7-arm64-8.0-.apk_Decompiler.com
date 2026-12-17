package qd;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import na.tf;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j extends ba.f implements Cloneable {
    public static final Parcelable.Creator<j> CREATOR = new n9.r(18);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f36712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f36713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f36714e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f36715f;

    public j(String str, String str2, String str3, String str4, boolean z5) {
        boolean z11;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            z11 = (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) ? false : true;
        }
        e0.a("Cannot create PhoneAuthCredential without either sessionInfo + smsCode or temporary proof + phoneNumber.", z11);
        this.f36711b = str;
        this.f36712c = str2;
        this.f36713d = str3;
        this.f36714e = z5;
        this.f36715f = str4;
    }

    public final Object clone() {
        boolean z5 = this.f36714e;
        return new j(this.f36711b, this.f36712c, this.f36713d, this.f36715f, z5);
    }

    @Override // ba.f
    public final String g() {
        return "phone";
    }

    @Override // ba.f
    public final ba.f h() {
        return (j) clone();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.h(parcel, 1, this.f36711b);
        tf.h(parcel, 2, this.f36712c);
        tf.h(parcel, 4, this.f36713d);
        boolean z5 = this.f36714e;
        tf.l(parcel, 5, 4);
        parcel.writeInt(z5 ? 1 : 0);
        tf.h(parcel, 6, this.f36715f);
        tf.n(iM, parcel);
    }
}
