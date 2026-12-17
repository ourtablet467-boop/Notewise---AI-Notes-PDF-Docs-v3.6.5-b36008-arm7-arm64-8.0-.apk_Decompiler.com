package p9;

import android.os.Parcel;
import android.os.Parcelable;
import na.tf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i extends q9.a {
    public static final Parcelable.Creator<i> CREATOR = new n9.r(13);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f34495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f34496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f34497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f34498e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f34499f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f34500g;

    public i(p pVar, boolean z5, boolean z11, int[] iArr, int i11, int[] iArr2) {
        this.f34495b = pVar;
        this.f34496c = z5;
        this.f34497d = z11;
        this.f34498e = iArr;
        this.f34499f = i11;
        this.f34500g = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.g(parcel, 1, this.f34495b, i11);
        tf.l(parcel, 2, 4);
        parcel.writeInt(this.f34496c ? 1 : 0);
        tf.l(parcel, 3, 4);
        parcel.writeInt(this.f34497d ? 1 : 0);
        tf.e(parcel, 4, this.f34498e);
        tf.l(parcel, 5, 4);
        parcel.writeInt(this.f34499f);
        tf.e(parcel, 6, this.f34500g);
        tf.n(iM, parcel);
    }
}
