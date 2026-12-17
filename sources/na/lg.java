package na;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class lg {
    public static ArrayList a(List list) {
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            while (it.hasNext()) {
                com.google.android.gms.internal.p000firebaseauthapi.k0 k0Var = (com.google.android.gms.internal.p000firebaseauthapi.k0) it.next();
                Object mVar = null;
                if (k0Var != null) {
                    if (TextUtils.isEmpty(k0Var.f5324a)) {
                        com.google.android.gms.internal.p000firebaseauthapi.n0 n0Var = k0Var.f5328e;
                        if (n0Var != null) {
                            mVar = new qd.m(k0Var.f5325b, k0Var.f5326c, k0Var.f5327d, n0Var);
                        }
                    } else {
                        String str = k0Var.f5325b;
                        String str2 = k0Var.f5326c;
                        long j11 = k0Var.f5327d;
                        String str3 = k0Var.f5324a;
                        p9.e0.d(str3);
                        mVar = new qd.k(str, str2, str3, j11);
                    }
                }
                if (mVar != null) {
                    arrayList.add(mVar);
                }
            }
            return arrayList;
        }
    }
}
