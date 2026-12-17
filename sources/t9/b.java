package t9;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import na.tf;
import s1.c1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends q9.a {
    public static final Parcelable.Creator<b> CREATOR = new c1(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PendingIntent f40181b;

    public b(PendingIntent pendingIntent) {
        this.f40181b = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.g(parcel, 1, this.f40181b, i11);
        tf.n(iM, parcel);
    }
}
