package db;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new android.support.v4.media.a(25);
    public Integer A;
    public Integer B;
    public Integer C;
    public Integer D;
    public Boolean E;
    public Integer F;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Integer f16686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Integer f16687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Integer f16688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Integer f16689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Integer f16690g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Integer f16691h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Integer f16692i;
    public String k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Locale f16697o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f16698p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f16699q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f16700r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f16701s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Integer f16702t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Integer f16704v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Integer f16705w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Integer f16706x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Integer f16707y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Integer f16708z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f16693j = 255;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f16694l = -2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f16695m = -2;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f16696n = -2;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Boolean f16703u = Boolean.TRUE;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f16685b);
        parcel.writeSerializable(this.f16686c);
        parcel.writeSerializable(this.f16687d);
        parcel.writeSerializable(this.f16688e);
        parcel.writeSerializable(this.f16689f);
        parcel.writeSerializable(this.f16690g);
        parcel.writeSerializable(this.f16691h);
        parcel.writeSerializable(this.f16692i);
        parcel.writeInt(this.f16693j);
        parcel.writeString(this.k);
        parcel.writeInt(this.f16694l);
        parcel.writeInt(this.f16695m);
        parcel.writeInt(this.f16696n);
        CharSequence charSequence = this.f16698p;
        String string = null;
        parcel.writeString(charSequence != null ? charSequence.toString() : null);
        CharSequence charSequence2 = this.f16699q;
        if (charSequence2 != null) {
            string = charSequence2.toString();
        }
        parcel.writeString(string);
        parcel.writeInt(this.f16700r);
        parcel.writeSerializable(this.f16702t);
        parcel.writeSerializable(this.f16704v);
        parcel.writeSerializable(this.f16705w);
        parcel.writeSerializable(this.f16706x);
        parcel.writeSerializable(this.f16707y);
        parcel.writeSerializable(this.f16708z);
        parcel.writeSerializable(this.A);
        parcel.writeSerializable(this.D);
        parcel.writeSerializable(this.B);
        parcel.writeSerializable(this.C);
        parcel.writeSerializable(this.f16703u);
        parcel.writeSerializable(this.f16697o);
        parcel.writeSerializable(this.E);
        parcel.writeSerializable(this.F);
    }
}
