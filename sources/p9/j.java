package p9;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j extends q9.a {
    public static final Parcelable.Creator<j> CREATOR = new n9.r(14);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Scope[] f34503p = new Scope[0];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final n9.d[] f34504q = new n9.d[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f34507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f34508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public IBinder f34509f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Scope[] f34510g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Bundle f34511h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Account f34512i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public n9.d[] f34513j;
    public n9.d[] k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f34514l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f34515m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f34516n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f34517o;

    public j(int i11, int i12, int i13, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, n9.d[] dVarArr, n9.d[] dVarArr2, boolean z5, int i14, boolean z11, String str2) {
        Scope[] scopeArr2 = scopeArr == null ? f34503p : scopeArr;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        n9.d[] dVarArr3 = f34504q;
        n9.d[] dVarArr4 = dVarArr == null ? dVarArr3 : dVarArr;
        dVarArr3 = dVarArr2 != null ? dVarArr2 : dVarArr3;
        this.f34505b = i11;
        this.f34506c = i12;
        this.f34507d = i13;
        if ("com.google.android.gms".equals(str)) {
            this.f34508e = "com.google.android.gms";
        } else {
            this.f34508e = str;
        }
        if (i11 < 2) {
            Account account2 = null;
            if (iBinder != null) {
                int i15 = a.f34450b;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                l q0Var = iInterfaceQueryLocalInterface instanceof l ? (l) iInterfaceQueryLocalInterface : new q0(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 4);
                long jClearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    q0 q0Var2 = (q0) q0Var;
                    Parcel parcelK = q0Var2.K(2, q0Var2.M());
                    Account account3 = (Account) ha.h.a(parcelK, Account.CREATOR);
                    parcelK.recycle();
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                    account2 = account3;
                } catch (RemoteException unused) {
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                } catch (Throwable th2) {
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                    throw th2;
                }
            }
            this.f34512i = account2;
        } else {
            this.f34509f = iBinder;
            this.f34512i = account;
        }
        this.f34510g = scopeArr2;
        this.f34511h = bundle2;
        this.f34513j = dVarArr4;
        this.k = dVarArr3;
        this.f34514l = z5;
        this.f34515m = i14;
        this.f34516n = z11;
        this.f34517o = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        n9.r.a(this, parcel, i11);
    }
}
