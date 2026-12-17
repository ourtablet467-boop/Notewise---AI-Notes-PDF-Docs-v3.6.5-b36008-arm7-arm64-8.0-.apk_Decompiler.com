package pa;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class ah extends q9.a {
    public static final Parcelable.Creator<ah> CREATOR = new c3(9);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f34620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f34622d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f34623e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f34624f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f34625g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f34626h;

    public ah(String str, String str2, String str3, boolean z5, int i11, String str4, boolean z11) {
        this.f34620b = str;
        this.f34621c = str2;
        this.f34622d = str3;
        this.f34625g = str4;
        this.f34624f = i11;
        this.f34623e = z5;
        this.f34626h = z11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = na.tf.m(20293, parcel);
        na.tf.h(parcel, 1, this.f34620b);
        na.tf.h(parcel, 2, this.f34621c);
        na.tf.h(parcel, 3, this.f34622d);
        na.tf.l(parcel, 4, 4);
        parcel.writeInt(this.f34623e ? 1 : 0);
        na.tf.l(parcel, 5, 4);
        parcel.writeInt(this.f34624f);
        na.tf.h(parcel, 6, this.f34625g);
        na.tf.l(parcel, 7, 4);
        parcel.writeInt(this.f34626h ? 1 : 0);
        na.tf.n(iM, parcel);
    }
}
