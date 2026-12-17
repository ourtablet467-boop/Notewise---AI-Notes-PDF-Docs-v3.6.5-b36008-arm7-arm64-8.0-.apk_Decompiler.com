package bc;

import android.os.Parcel;
import android.os.Parcelable;
import g5.m1;
import jc.a0;
import p.w2;
import s1.b0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable.ClassLoaderCreator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2613a;

    public /* synthetic */ b(int i11) {
        this.f2613a = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f2613a) {
            case 0:
                return new c(parcel, classLoader);
            case 1:
                return new k(parcel, classLoader);
            case 2:
                if (parcel.readParcelable(classLoader) == null) {
                    return c1.b.f3881c;
                }
                throw new IllegalStateException("superState must be null");
            case 3:
                d6.n nVar = new d6.n(parcel, classLoader);
                nVar.f16588b = parcel.readInt();
                nVar.f16589c = parcel.readInt();
                nVar.f16590d = parcel.readParcelable(classLoader);
                return nVar;
            case 4:
                return new ec.e(parcel, classLoader);
            case 5:
                return new g0.f(parcel, classLoader);
            case 6:
                return new m1(parcel, classLoader);
            case 7:
                return new hb.c(parcel, classLoader);
            case 8:
                return new hc.a(parcel, classLoader);
            case 9:
                return new ib.c(parcel, classLoader);
            case 10:
                return new a0(parcel, classLoader);
            case 11:
                return new w2(parcel, classLoader);
            case 12:
                return new b0(parcel, classLoader);
            case 13:
                return new ub.a(parcel, classLoader);
            case 14:
                return new ub.k(parcel, classLoader);
            default:
                return new xb.o(parcel, classLoader);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i11) {
        switch (this.f2613a) {
            case 0:
                return new c[i11];
            case 1:
                return new k[i11];
            case 2:
                return new c1.b[i11];
            case 3:
                return new d6.n[i11];
            case 4:
                return new ec.e[i11];
            case 5:
                return new g0.f[i11];
            case 6:
                return new m1[i11];
            case 7:
                return new hb.c[i11];
            case 8:
                return new hc.a[i11];
            case 9:
                return new ib.c[i11];
            case 10:
                return new a0[i11];
            case 11:
                return new w2[i11];
            case 12:
                return new b0[i11];
            case 13:
                return new ub.a[i11];
            case 14:
                return new ub.k[i11];
            default:
                return new xb.o[i11];
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f2613a) {
            case 0:
                return new c(parcel, null);
            case 1:
                return new k(parcel, null);
            case 2:
                if (parcel.readParcelable(null) == null) {
                    return c1.b.f3881c;
                }
                throw new IllegalStateException("superState must be null");
            case 3:
                d6.n nVar = new d6.n(parcel, null);
                nVar.f16588b = parcel.readInt();
                nVar.f16589c = parcel.readInt();
                nVar.f16590d = parcel.readParcelable(null);
                return nVar;
            case 4:
                return new ec.e(parcel, null);
            case 5:
                return new g0.f(parcel, null);
            case 6:
                return new m1(parcel, null);
            case 7:
                return new hb.c(parcel, null);
            case 8:
                return new hc.a(parcel, null);
            case 9:
                return new ib.c(parcel, null);
            case 10:
                return new a0(parcel, null);
            case 11:
                return new w2(parcel, null);
            case 12:
                return new b0(parcel, null);
            case 13:
                return new ub.a(parcel, null);
            case 14:
                return new ub.k(parcel, null);
            default:
                return new xb.o(parcel, null);
        }
    }
}
