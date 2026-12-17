package i9;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import na.tf;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h extends q9.a {
    public static final Parcelable.Creator<h> CREATOR = new g.i(14);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f23216d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f23217e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Uri f23218f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f23219g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f23220h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f23221i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ba.h f23222j;

    public h(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, ba.h hVar) {
        e0.g(str);
        this.f23214b = str;
        this.f23215c = str2;
        this.f23216d = str3;
        this.f23217e = str4;
        this.f23218f = uri;
        this.f23219g = str5;
        this.f23220h = str6;
        this.f23221i = str7;
        this.f23222j = hVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return e0.k(this.f23214b, hVar.f23214b) && e0.k(this.f23215c, hVar.f23215c) && e0.k(this.f23216d, hVar.f23216d) && e0.k(this.f23217e, hVar.f23217e) && e0.k(this.f23218f, hVar.f23218f) && e0.k(this.f23219g, hVar.f23219g) && e0.k(this.f23220h, hVar.f23220h) && e0.k(this.f23221i, hVar.f23221i) && e0.k(this.f23222j, hVar.f23222j);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f23214b, this.f23215c, this.f23216d, this.f23217e, this.f23218f, this.f23219g, this.f23220h, this.f23221i, this.f23222j});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.h(parcel, 1, this.f23214b);
        tf.h(parcel, 2, this.f23215c);
        tf.h(parcel, 3, this.f23216d);
        tf.h(parcel, 4, this.f23217e);
        tf.g(parcel, 5, this.f23218f, i11);
        tf.h(parcel, 6, this.f23219g);
        tf.h(parcel, 7, this.f23220h);
        tf.h(parcel, 8, this.f23221i);
        tf.g(parcel, 9, this.f23222j, i11);
        tf.n(iM, parcel);
    }
}
