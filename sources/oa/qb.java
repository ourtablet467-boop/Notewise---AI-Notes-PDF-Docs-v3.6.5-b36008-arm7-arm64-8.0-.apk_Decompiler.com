package oa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class qb {
    public static void a(r60.u uVar, r60.u uVar2, int i11) {
        if (uVar != null && uVar2 != null && uVar != uVar2) {
            StringBuilder sb2 = new StringBuilder(i11);
            sb2.append(uVar.f37793g);
            io.realm.v1 v1Var = (io.realm.v1) uVar.f23944f;
            io.realm.v1 v1Var2 = (io.realm.v1) uVar2.f23944f;
            while (v1Var != v1Var2) {
                sb2.append(((r60.u) v1Var).f37793g);
                io.realm.v1 v1Var3 = (io.realm.v1) v1Var.f23944f;
                v1Var.t();
                v1Var = v1Var3;
            }
            uVar.f37793g = sb2.toString();
        }
    }

    public static void b(io.realm.v1 v1Var, io.realm.v1 v1Var2) {
        r60.u uVar = null;
        r60.u uVar2 = null;
        int length = 0;
        for (io.realm.v1 v1Var3 = v1Var; v1Var3 != null; v1Var3 = (io.realm.v1) v1Var3.f23944f) {
            if (v1Var3 instanceof r60.u) {
                uVar2 = (r60.u) v1Var3;
                if (uVar == null) {
                    uVar = uVar2;
                }
                length = uVar2.f37793g.length() + length;
            } else {
                a(uVar, uVar2, length);
                uVar = null;
                uVar2 = null;
                length = 0;
            }
            if (v1Var3 == v1Var2) {
                break;
            }
        }
        a(uVar, uVar2, length);
    }
}
