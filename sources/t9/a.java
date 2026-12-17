package t9;

import android.os.Parcel;
import android.os.Parcelable;
import na.tf;
import s1.c1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends q9.a {
    public static final Parcelable.Creator<a> CREATOR = new c1(3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f40179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f40180c;

    public a(int i11, boolean z5) {
        this.f40179b = z5;
        this.f40180c = i11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.l(parcel, 1, 4);
        parcel.writeInt(this.f40179b ? 1 : 0);
        tf.l(parcel, 2, 4);
        parcel.writeInt(this.f40180c);
        tf.n(iM, parcel);
    }
}
