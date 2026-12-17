package xt;

import com.google.firebase.firestore.FirebaseFirestore;
import io.realm.RealmQuery;
import io.realm.i1;
import io.realm.n0;
import re.l;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class c {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static /* synthetic */ int a(int i11) {
        int i12 = 1;
        if (i11 != 1) {
            i12 = 2;
            if (i11 != 2) {
                i12 = 3;
                if (i11 != 3) {
                    if (i11 == 4) {
                        return 4;
                    }
                    throw null;
                }
            }
        }
        return i12;
    }

    public static i1 b(n0 n0Var, Class cls, String str, String str2) {
        RealmQuery realmQueryD1 = n0Var.d1(cls);
        realmQueryD1.h(str, str2);
        return realmQueryD1.k();
    }

    public static String c(String str, String str2) {
        return str + str2;
    }

    public static String d(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String e(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String f(StringBuilder sb2, String str) {
        return str + ((Object) sb2);
    }

    public static StringBuilder g(long j11, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(j11);
        sb2.append(str2);
        return sb2;
    }

    public static l h(String str, String str2) {
        return FirebaseFirestore.c().a(str).l(str2);
    }

    public static void i(cg.j jVar, wf.e eVar, wf.e eVar2) {
        eVar.i(jVar.b());
        yf.g.c(eVar2);
    }

    public static void j(StringBuilder sb2, String str, String str2, String str3) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
    }
}
