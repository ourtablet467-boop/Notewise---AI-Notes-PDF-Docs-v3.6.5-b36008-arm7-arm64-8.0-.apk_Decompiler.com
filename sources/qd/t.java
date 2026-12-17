package qd;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.p000firebaseauthapi.o0;
import na.tf;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class t extends ba.f {
    public static final Parcelable.Creator<t> CREATOR = new n9.r(23);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f36750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f36751d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o0 f36752e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f36753f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f36754g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f36755h;

    public t(String str, String str2, String str3, o0 o0Var, String str4, String str5, String str6) {
        this.f36749b = str == null ? "" : str;
        this.f36750c = str2;
        this.f36751d = str3;
        this.f36752e = o0Var;
        this.f36753f = str4;
        this.f36754g = str5;
        this.f36755h = str6;
    }

    public static t l(o0 o0Var) {
        e0.h(o0Var, "Must specify a non-null webSignInCredential");
        return new t(null, null, null, o0Var, null, null, null);
    }

    @Override // ba.f
    public final String g() {
        return this.f36749b;
    }

    @Override // ba.f
    public final ba.f h() {
        return new t(this.f36749b, this.f36750c, this.f36751d, this.f36752e, this.f36753f, this.f36754g, this.f36755h);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.h(parcel, 1, this.f36749b);
        tf.h(parcel, 2, this.f36750c);
        tf.h(parcel, 3, this.f36751d);
        tf.g(parcel, 4, this.f36752e, i11);
        tf.h(parcel, 5, this.f36753f);
        tf.h(parcel, 6, this.f36754g);
        tf.h(parcel, 7, this.f36755h);
        tf.n(iM, parcel);
    }
}
