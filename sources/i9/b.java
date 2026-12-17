package i9;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import na.tf;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends q9.a {
    public static final Parcelable.Creator<b> CREATOR = new g.i(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f23190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f23192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f23193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f23194f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f23195g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f23196h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f23197i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f23198j;

    public b(boolean z5, String str, String str2, boolean z11, String str3, ArrayList arrayList, boolean z12, ArrayList arrayList2, String str4) {
        boolean z13 = true;
        if (z11 && z12) {
            z13 = false;
        }
        e0.a("filterByAuthorizedAccounts and requestVerifiedPhoneNumber must not both be true; the Verified Phone Number feature only works in sign-ups.", z13);
        this.f23190b = z5;
        if (z5) {
            e0.h(str, "serverClientId must be provided if Google ID tokens are requested");
        }
        this.f23191c = str;
        this.f23192d = str2;
        this.f23193e = z11;
        ArrayList arrayList3 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            arrayList3 = new ArrayList(arrayList);
            Collections.sort(arrayList3);
        }
        this.f23195g = arrayList3;
        this.f23194f = str3;
        this.f23196h = z12;
        this.f23197i = arrayList2;
        this.f23198j = str4;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f23190b == bVar.f23190b && e0.k(this.f23191c, bVar.f23191c) && e0.k(this.f23192d, bVar.f23192d) && this.f23193e == bVar.f23193e && e0.k(this.f23194f, bVar.f23194f) && e0.k(this.f23195g, bVar.f23195g) && this.f23196h == bVar.f23196h && e0.k(this.f23197i, bVar.f23197i) && e0.k(this.f23198j, bVar.f23198j)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f23190b), this.f23191c, this.f23192d, Boolean.valueOf(this.f23193e), this.f23194f, this.f23195g, Boolean.valueOf(this.f23196h), this.f23197i, this.f23198j});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.l(parcel, 1, 4);
        parcel.writeInt(this.f23190b ? 1 : 0);
        tf.h(parcel, 2, this.f23191c);
        tf.h(parcel, 3, this.f23192d);
        tf.l(parcel, 4, 4);
        parcel.writeInt(this.f23193e ? 1 : 0);
        tf.h(parcel, 5, this.f23194f);
        tf.i(parcel, 6, this.f23195g);
        tf.l(parcel, 7, 4);
        parcel.writeInt(this.f23196h ? 1 : 0);
        tf.k(parcel, 8, this.f23197i);
        tf.h(parcel, 9, this.f23198j);
        tf.n(iM, parcel);
    }
}
