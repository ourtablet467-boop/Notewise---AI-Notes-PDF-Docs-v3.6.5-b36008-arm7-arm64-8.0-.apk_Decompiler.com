package pa;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h8 extends q9.a {
    public static final Parcelable.Creator<h8> CREATOR = new c3(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final be[] f34739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b2 f34740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b2 f34741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b2 f34742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f34743f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f34744g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f34745h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f34746i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f34747j;
    public final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f34748l;

    public h8(be[] beVarArr, b2 b2Var, b2 b2Var2, b2 b2Var3, String str, float f10, String str2, int i11, boolean z5, int i12, int i13) {
        this.f34739b = beVarArr;
        this.f34740c = b2Var;
        this.f34741d = b2Var2;
        this.f34742e = b2Var3;
        this.f34743f = str;
        this.f34744g = f10;
        this.f34745h = str2;
        this.f34746i = i11;
        this.f34747j = z5;
        this.k = i12;
        this.f34748l = i13;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = na.tf.m(20293, parcel);
        na.tf.j(parcel, 2, this.f34739b, i11);
        na.tf.g(parcel, 3, this.f34740c, i11);
        na.tf.g(parcel, 4, this.f34741d, i11);
        na.tf.g(parcel, 5, this.f34742e, i11);
        na.tf.h(parcel, 6, this.f34743f);
        na.tf.l(parcel, 7, 4);
        parcel.writeFloat(this.f34744g);
        na.tf.h(parcel, 8, this.f34745h);
        na.tf.l(parcel, 9, 4);
        parcel.writeInt(this.f34746i);
        na.tf.l(parcel, 10, 4);
        parcel.writeInt(this.f34747j ? 1 : 0);
        na.tf.l(parcel, 11, 4);
        parcel.writeInt(this.k);
        na.tf.l(parcel, 12, 4);
        parcel.writeInt(this.f34748l);
        na.tf.n(iM, parcel);
    }
}
