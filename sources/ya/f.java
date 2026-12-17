package ya;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.n;
import java.util.ArrayList;
import java.util.List;
import na.tf;
import s1.c1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f extends q9.a implements n {
    public static final Parcelable.Creator<f> CREATOR = new c1(26);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f46025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f46026c;

    public f(String str, ArrayList arrayList) {
        this.f46025b = arrayList;
        this.f46026c = str;
    }

    @Override // com.google.android.gms.common.api.n
    public final Status f() {
        return this.f46026c != null ? Status.f4648f : Status.f4652j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.i(parcel, 1, this.f46025b);
        tf.h(parcel, 2, this.f46026c);
        tf.n(iM, parcel);
    }
}
