package va;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import na.tf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d4 extends q9.a {
    public static final Parcelable.Creator<d4> CREATOR = new s1.c1(19);
    public final int A;
    public final long B;
    public final String C;
    public final String D;
    public final long E;
    public final int F;
    public final long G;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f42495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f42496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f42497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f42498e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f42499f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f42500g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f42501h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f42502i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f42503j;
    public final long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f42504l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f42505m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f42506n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f42507o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f42508p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Boolean f42509q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final long f42510r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final List f42511s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final String f42512t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f42513u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final String f42514v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f42515w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final long f42516x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f42517y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final String f42518z;

    public d4(String str, String str2, String str3, long j11, String str4, long j12, long j13, String str5, boolean z5, boolean z11, String str6, long j14, int i11, boolean z12, boolean z13, Boolean bool, long j15, List list, String str7, String str8, String str9, boolean z14, long j16, int i12, String str10, int i13, long j17, String str11, String str12, long j18, int i14, long j19) {
        p9.e0.d(str);
        this.f42495b = str;
        this.f42496c = true == TextUtils.isEmpty(str2) ? null : str2;
        this.f42497d = str3;
        this.k = j11;
        this.f42498e = str4;
        this.f42499f = j12;
        this.f42500g = j13;
        this.f42501h = str5;
        this.f42502i = z5;
        this.f42503j = z11;
        this.f42504l = str6;
        this.f42505m = j14;
        this.f42506n = i11;
        this.f42507o = z12;
        this.f42508p = z13;
        this.f42509q = bool;
        this.f42510r = j15;
        this.f42511s = list;
        this.f42512t = str7;
        this.f42513u = str8;
        this.f42514v = str9;
        this.f42515w = z14;
        this.f42516x = j16;
        this.f42517y = i12;
        this.f42518z = str10;
        this.A = i13;
        this.B = j17;
        this.C = str11;
        this.D = str12;
        this.E = j18;
        this.F = i14;
        this.G = j19;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.h(parcel, 2, this.f42495b);
        tf.h(parcel, 3, this.f42496c);
        tf.h(parcel, 4, this.f42497d);
        tf.h(parcel, 5, this.f42498e);
        tf.l(parcel, 6, 8);
        parcel.writeLong(this.f42499f);
        tf.l(parcel, 7, 8);
        parcel.writeLong(this.f42500g);
        tf.h(parcel, 8, this.f42501h);
        tf.l(parcel, 9, 4);
        parcel.writeInt(this.f42502i ? 1 : 0);
        tf.l(parcel, 10, 4);
        parcel.writeInt(this.f42503j ? 1 : 0);
        tf.l(parcel, 11, 8);
        parcel.writeLong(this.k);
        tf.h(parcel, 12, this.f42504l);
        tf.l(parcel, 14, 8);
        parcel.writeLong(this.f42505m);
        tf.l(parcel, 15, 4);
        parcel.writeInt(this.f42506n);
        tf.l(parcel, 16, 4);
        parcel.writeInt(this.f42507o ? 1 : 0);
        tf.l(parcel, 18, 4);
        parcel.writeInt(this.f42508p ? 1 : 0);
        Boolean bool = this.f42509q;
        if (bool != null) {
            tf.l(parcel, 21, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        tf.l(parcel, 22, 8);
        parcel.writeLong(this.f42510r);
        tf.i(parcel, 23, this.f42511s);
        tf.h(parcel, 25, this.f42512t);
        tf.h(parcel, 26, this.f42513u);
        tf.h(parcel, 27, this.f42514v);
        tf.l(parcel, 28, 4);
        parcel.writeInt(this.f42515w ? 1 : 0);
        tf.l(parcel, 29, 8);
        parcel.writeLong(this.f42516x);
        tf.l(parcel, 30, 4);
        parcel.writeInt(this.f42517y);
        tf.h(parcel, 31, this.f42518z);
        tf.l(parcel, 32, 4);
        parcel.writeInt(this.A);
        tf.l(parcel, 34, 8);
        parcel.writeLong(this.B);
        tf.h(parcel, 35, this.C);
        tf.h(parcel, 36, this.D);
        tf.l(parcel, 37, 8);
        parcel.writeLong(this.E);
        tf.l(parcel, 38, 4);
        parcel.writeInt(this.F);
        tf.l(parcel, 39, 8);
        parcel.writeLong(this.G);
        tf.n(iM, parcel);
    }

    public d4(String str, String str2, String str3, String str4, long j11, long j12, String str5, boolean z5, boolean z11, long j13, String str6, long j14, int i11, boolean z12, boolean z13, Boolean bool, long j15, ArrayList arrayList, String str7, String str8, String str9, boolean z14, long j16, int i12, String str10, int i13, long j17, String str11, String str12, long j18, int i14, long j19) {
        this.f42495b = str;
        this.f42496c = str2;
        this.f42497d = str3;
        this.k = j13;
        this.f42498e = str4;
        this.f42499f = j11;
        this.f42500g = j12;
        this.f42501h = str5;
        this.f42502i = z5;
        this.f42503j = z11;
        this.f42504l = str6;
        this.f42505m = j14;
        this.f42506n = i11;
        this.f42507o = z12;
        this.f42508p = z13;
        this.f42509q = bool;
        this.f42510r = j15;
        this.f42511s = arrayList;
        this.f42512t = str7;
        this.f42513u = str8;
        this.f42514v = str9;
        this.f42515w = z14;
        this.f42516x = j16;
        this.f42517y = i12;
        this.f42518z = str10;
        this.A = i13;
        this.B = j17;
        this.C = str11;
        this.D = str12;
        this.E = j18;
        this.F = i14;
        this.G = j19;
    }
}
