package p9;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import na.tf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class y extends q9.a {
    public static final Parcelable.Creator<y> CREATOR = new n9.r(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IBinder f34596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n9.b f34597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f34598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f34599f;

    public y(int i11, IBinder iBinder, n9.b bVar, boolean z5, boolean z11) {
        this.f34595b = i11;
        this.f34596c = iBinder;
        this.f34597d = bVar;
        this.f34598e = z5;
        this.f34599f = z11;
    }

    public final boolean equals(Object obj) {
        Object q0Var;
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof y) {
                    y yVar = (y) obj;
                    if (this.f34597d.equals(yVar.f34597d)) {
                        Object q0Var2 = null;
                        IBinder iBinder = this.f34596c;
                        if (iBinder == null) {
                            q0Var = null;
                        } else {
                            int i11 = a.f34450b;
                            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            q0Var = iInterfaceQueryLocalInterface instanceof l ? (l) iInterfaceQueryLocalInterface : new q0(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 4);
                        }
                        IBinder iBinder2 = yVar.f34596c;
                        if (iBinder2 != null) {
                            int i12 = a.f34450b;
                            IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            q0Var2 = iInterfaceQueryLocalInterface2 instanceof l ? (l) iInterfaceQueryLocalInterface2 : new q0(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", 4);
                        }
                        if (e0.k(q0Var, q0Var2)) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM = tf.m(20293, parcel);
        tf.l(parcel, 1, 4);
        parcel.writeInt(this.f34595b);
        tf.d(parcel, 2, this.f34596c);
        tf.g(parcel, 3, this.f34597d, i11);
        tf.l(parcel, 4, 4);
        parcel.writeInt(this.f34598e ? 1 : 0);
        tf.l(parcel, 5, 4);
        parcel.writeInt(this.f34599f ? 1 : 0);
        tf.n(iM, parcel);
    }
}
