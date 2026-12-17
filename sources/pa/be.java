package pa;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class be extends q9.a {
    public static final Parcelable.Creator<be> CREATOR = new c3(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ha[] f34645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b2 f34646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b2 f34647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f34648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f34649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f34650g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f34651h;

    public be(ha[] haVarArr, b2 b2Var, b2 b2Var2, String str, float f10, String str2, boolean z5) {
        this.f34645b = haVarArr;
        this.f34646c = b2Var;
        this.f34647d = b2Var2;
        this.f34648e = str;
        this.f34649f = f10;
        this.f34650g = str2;
        this.f34651h = z5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = na.tf.m(20293, parcel);
        na.tf.j(parcel, 2, this.f34645b, i11);
        na.tf.g(parcel, 3, this.f34646c, i11);
        na.tf.g(parcel, 4, this.f34647d, i11);
        na.tf.h(parcel, 5, this.f34648e);
        na.tf.l(parcel, 6, 4);
        parcel.writeFloat(this.f34649f);
        na.tf.h(parcel, 7, this.f34650g);
        na.tf.l(parcel, 8, 4);
        parcel.writeInt(this.f34651h ? 1 : 0);
        na.tf.n(iM, parcel);
    }
}
