package p9;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import na.tf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class x extends q9.a {
    public static final Parcelable.Creator<x> CREATOR = new n9.r(9);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Account f34592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f34593d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final GoogleSignInAccount f34594e;

    public x(int i11, Account account, int i12, GoogleSignInAccount googleSignInAccount) {
        this.f34591b = i11;
        this.f34592c = account;
        this.f34593d = i12;
        this.f34594e = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.l(parcel, 1, 4);
        parcel.writeInt(this.f34591b);
        tf.g(parcel, 2, this.f34592c, i11);
        tf.l(parcel, 3, 4);
        parcel.writeInt(this.f34593d);
        tf.g(parcel, 4, this.f34594e, i11);
        tf.n(iM, parcel);
    }
}
