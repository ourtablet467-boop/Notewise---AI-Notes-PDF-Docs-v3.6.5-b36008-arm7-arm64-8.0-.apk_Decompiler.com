package ya;

import android.os.Parcel;
import android.os.Parcelable;
import na.tf;
import p9.y;
import s1.c1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h extends q9.a {
    public static final Parcelable.Creator<h> CREATOR = new c1(28);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f46029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n9.b f46030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y f46031d;

    public h(int i11, n9.b bVar, y yVar) {
        this.f46029b = i11;
        this.f46030c = bVar;
        this.f46031d = yVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.l(parcel, 1, 4);
        parcel.writeInt(this.f46029b);
        tf.g(parcel, 2, this.f46030c, i11);
        tf.g(parcel, 3, this.f46031d, i11);
        tf.n(iM, parcel);
    }
}
