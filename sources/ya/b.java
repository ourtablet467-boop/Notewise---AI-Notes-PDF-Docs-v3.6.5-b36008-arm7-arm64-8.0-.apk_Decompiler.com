package ya;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.n;
import na.tf;
import s1.c1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends q9.a implements n {
    public static final Parcelable.Creator<b> CREATOR = new c1(25);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f46022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f46023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Intent f46024d;

    public b(int i11, int i12, Intent intent) {
        this.f46022b = i11;
        this.f46023c = i12;
        this.f46024d = intent;
    }

    @Override // com.google.android.gms.common.api.n
    public final Status f() {
        return this.f46023c == 0 ? Status.f4648f : Status.f4652j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.l(parcel, 1, 4);
        parcel.writeInt(this.f46022b);
        tf.l(parcel, 2, 4);
        parcel.writeInt(this.f46023c);
        tf.g(parcel, 3, this.f46024d, i11);
        tf.n(iM, parcel);
    }
}
