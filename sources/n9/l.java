package n9;

import android.os.Parcel;
import android.os.RemoteException;
import java.util.Arrays;
import p9.e0;
import p9.r0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class l extends da.f implements r0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29964b;

    public l(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", 3);
        e0.b(bArr.length == 25);
        this.f29964b = Arrays.hashCode(bArr);
    }

    @Override // da.f
    public final boolean L(int i11, Parcel parcel, Parcel parcel2) {
        if (i11 == 1) {
            z9.a aVarZzd = zzd();
            parcel2.writeNoException();
            ha.h.b(parcel2, aVarZzd);
            return true;
        }
        if (i11 != 2) {
            return false;
        }
        parcel2.writeNoException();
        parcel2.writeInt(this.f29964b);
        return true;
    }

    public abstract byte[] M();

    public final boolean equals(Object obj) {
        z9.a aVarZzd;
        if (obj instanceof r0) {
            try {
                r0 r0Var = (r0) obj;
                if (r0Var.zze() == this.f29964b && (aVarZzd = r0Var.zzd()) != null) {
                    return Arrays.equals(M(), (byte[]) z9.b.N(aVarZzd));
                }
            } catch (RemoteException unused) {
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f29964b;
    }

    @Override // p9.r0
    public final z9.a zzd() {
        return new z9.b(M());
    }

    @Override // p9.r0
    public final int zze() {
        return this.f29964b;
    }
}
