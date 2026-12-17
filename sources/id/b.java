package id;

import android.os.Bundle;
import com.google.android.gms.internal.p000firebaseauthapi.e9;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import i0.j;
import java.util.HashSet;
import oa.pa;
import uc.h2;
import va.t1;
import va.u1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23341b;

    public /* synthetic */ b(Object obj, int i11) {
        this.f23340a = i11;
        this.f23341b = obj;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // va.u1
    public final void a(String str, String str2, Bundle bundle, long j11) {
        int i11 = this.f23340a;
        Object obj = this.f23341b;
        switch (i11) {
            case 0:
                e9 e9Var = (e9) obj;
                if (((HashSet) e9Var.f5127c).contains(str2)) {
                    Bundle bundle2 = new Bundle();
                    h2 h2Var = a.f23334a;
                    String strG = t1.g(str2, t1.f42884f, t1.f42879a);
                    if (strG != null) {
                        str2 = strG;
                    }
                    bundle2.putString("events", str2);
                    ((pa) e9Var.f5128d).E(bundle2);
                }
                break;
            default:
                if (str != null && !a.f23334a.contains(str2)) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putString(DiagnosticsEntry.NAME_KEY, str2);
                    bundle3.putLong("timestampInMillis", j11);
                    bundle3.putBundle("params", bundle);
                    ((pa) ((j) obj).f22690c).E(bundle3);
                }
                break;
        }
    }
}
