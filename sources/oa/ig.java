package oa;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class ig extends q9.a {
    public static final Parcelable.Creator<ig> CREATOR = new dg(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f32186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bitmap f32187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f32189e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f32190f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f32191g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f32192h;

    public ig(float[] fArr, Bitmap bitmap, int i11, int i12, int i13, int i14, int i15) {
        this.f32186b = fArr;
        this.f32187c = bitmap;
        this.f32188d = i11;
        this.f32189e = i12;
        this.f32190f = i13;
        this.f32191g = i14;
        this.f32192h = i15;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = na.tf.m(20293, parcel);
        float[] fArr = this.f32186b;
        if (fArr != null) {
            int iM2 = na.tf.m(1, parcel);
            parcel.writeFloatArray(fArr);
            na.tf.n(iM2, parcel);
        }
        na.tf.g(parcel, 2, this.f32187c, i11);
        na.tf.l(parcel, 3, 4);
        parcel.writeInt(this.f32188d);
        na.tf.l(parcel, 4, 4);
        parcel.writeInt(this.f32189e);
        na.tf.l(parcel, 5, 4);
        parcel.writeInt(this.f32190f);
        na.tf.l(parcel, 6, 4);
        parcel.writeInt(this.f32191g);
        na.tf.l(parcel, 7, 4);
        parcel.writeInt(this.f32192h);
        na.tf.n(iM, parcel);
    }
}
