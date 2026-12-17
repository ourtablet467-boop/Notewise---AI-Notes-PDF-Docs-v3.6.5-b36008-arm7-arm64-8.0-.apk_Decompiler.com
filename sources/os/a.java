package os;

import java.util.HashMap;
import uc.f1;
import uc.w3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f33523d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f1 f33524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f1 f33525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f33526c = new HashMap();

    static {
        int i11 = f1.f41183c;
        w3 w3Var = w3.f41348e;
        f33523d = new a(w3Var, w3Var);
    }

    public a(f1 f1Var, f1 f1Var2) {
        this.f33524a = f1Var2;
        this.f33525b = f1Var;
        for (int i11 = 0; i11 < f1Var.size(); i11++) {
            this.f33526c.put(((b) f1Var.get(i11)).m0().f47187c.f47180b, Integer.valueOf(i11));
        }
    }

    public final int a(String str) {
        if (this.f33525b.isEmpty() || str == null) {
            return -1;
        }
        HashMap map = this.f33526c;
        if (!map.containsKey(str)) {
            return -1;
        }
        Integer num = (Integer) map.get(str);
        num.getClass();
        return num.intValue();
    }

    public final int b(String str, String str2) {
        f1 f1Var = this.f33525b;
        if (f1Var.isEmpty()) {
            return -1;
        }
        Integer num = (Integer) this.f33526c.get(str);
        if (num != null && num.intValue() < f1Var.size()) {
            return Math.max(num.intValue() - 1, 0);
        }
        if (str2 != null) {
            int i11 = 0;
            while (true) {
                f1 f1Var2 = this.f33524a;
                if (i11 >= f1Var2.size()) {
                    break;
                }
                if (((cy.w3) f1Var2.get(i11)).getPageId().equals(str2)) {
                    while (i11 >= 0) {
                        int iA = a(((cy.w3) f1Var2.get(i11)).getPageId());
                        if (iA != -1) {
                            return iA;
                        }
                        i11--;
                    }
                    return 0;
                }
                i11++;
            }
        }
        return 0;
    }
}
