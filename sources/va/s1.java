package va;

import android.os.Bundle;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.EnumMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class s1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s1 f42845c = new s1(100);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumMap f42846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f42847b;

    public s1(int i11) {
        EnumMap enumMap = new EnumMap(r1.class);
        this.f42846a = enumMap;
        r1 r1Var = r1.AD_STORAGE;
        p1 p1Var = p1.UNINITIALIZED;
        enumMap.put(r1Var, p1Var);
        enumMap.put(r1.ANALYTICS_STORAGE, p1Var);
        this.f42847b = i11;
    }

    public static String a(int i11) {
        if (i11 == -30) {
            return "TCF";
        }
        if (i11 == -20) {
            return "API";
        }
        if (i11 == -10) {
            return "MANIFEST";
        }
        if (i11 == 0) {
            return "1P_API";
        }
        if (i11 == 30) {
            return "1P_INIT";
        }
        if (i11 != 90) {
            return i11 != 100 ? "OTHER" : GrsBaseInfo.CountryCodeSource.UNKNOWN;
        }
        return "REMOTE_CONFIG";
    }

    public static s1 b(int i11, Bundle bundle) {
        if (bundle == null) {
            return new s1(i11);
        }
        EnumMap enumMap = new EnumMap(r1.class);
        for (r1 r1Var : q1.STORAGE.f42798b) {
            enumMap.put(r1Var, d(bundle.getString(r1Var.f42831b)));
        }
        return new s1(enumMap, i11);
    }

    public static s1 c(int i11, String str) {
        EnumMap enumMap = new EnumMap(r1.class);
        r1[] r1VarArr = q1.STORAGE.f42798b;
        for (int i12 = 0; i12 < r1VarArr.length; i12++) {
            String str2 = str == null ? "" : str;
            r1 r1Var = r1VarArr[i12];
            int i13 = i12 + 2;
            if (i13 < str2.length()) {
                enumMap.put(r1Var, e(str2.charAt(i13)));
            } else {
                enumMap.put(r1Var, p1.UNINITIALIZED);
            }
        }
        return new s1(enumMap, i11);
    }

    public static p1 d(String str) {
        p1 p1Var = p1.UNINITIALIZED;
        if (str == null) {
            return p1Var;
        }
        if (str.equals("granted")) {
            return p1.GRANTED;
        }
        return str.equals("denied") ? p1.DENIED : p1Var;
    }

    public static p1 e(char c8) {
        if (c8 == '+') {
            return p1.POLICY;
        }
        if (c8 != '0') {
            return c8 != '1' ? p1.UNINITIALIZED : p1.GRANTED;
        }
        return p1.DENIED;
    }

    public static char h(p1 p1Var) {
        if (p1Var != null) {
            int iOrdinal = p1Var.ordinal();
            if (iOrdinal == 1) {
                return '+';
            }
            if (iOrdinal == 2) {
                return '0';
            }
            if (iOrdinal == 3) {
                return '1';
            }
        }
        return '-';
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0013  */
    /* JADX WARN: Code duplicated, block: B:12:0x0015  */
    /* JADX WARN: Code duplicated, block: B:19:0x0022  */
    /* JADX WARN: Code duplicated, block: B:9:0x0010  */
    public static boolean l(int i11, int i12) {
        int i13 = -30;
        if (i11 != -20) {
            if (i11 == -30) {
                i13 = i11;
            } else if (i12 != -20) {
            }
            if (i13 != i12 && i11 >= i12) {
                return false;
            }
        } else if (i12 != -30) {
            i11 = -20;
            if (i11 == -30) {
                i13 = i11;
            } else if (i12 != -20) {
            }
            if (i13 != i12) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s1)) {
            return false;
        }
        s1 s1Var = (s1) obj;
        for (r1 r1Var : q1.STORAGE.f42798b) {
            if (this.f42846a.get(r1Var) != s1Var.f42846a.get(r1Var)) {
                return false;
            }
        }
        return this.f42847b == s1Var.f42847b;
    }

    public final String f() {
        int iOrdinal;
        StringBuilder sb2 = new StringBuilder("G1");
        for (r1 r1Var : q1.STORAGE.f42798b) {
            p1 p1Var = (p1) this.f42846a.get(r1Var);
            char c8 = '-';
            if (p1Var != null && (iOrdinal = p1Var.ordinal()) != 0) {
                if (iOrdinal != 1) {
                    if (iOrdinal == 2) {
                        c8 = '0';
                    } else if (iOrdinal != 3) {
                    }
                }
                c8 = '1';
            }
            sb2.append(c8);
        }
        return sb2.toString();
    }

    public final String g() {
        StringBuilder sb2 = new StringBuilder("G1");
        for (r1 r1Var : q1.STORAGE.f42798b) {
            sb2.append(h((p1) this.f42846a.get(r1Var)));
        }
        return sb2.toString();
    }

    public final int hashCode() {
        Iterator it = this.f42846a.values().iterator();
        int iHashCode = this.f42847b * 17;
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + ((p1) it.next()).hashCode();
        }
        return iHashCode;
    }

    public final boolean i(r1 r1Var) {
        return ((p1) this.f42846a.get(r1Var)) != p1.DENIED;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0061 A[PHI: r5
      0x0061: PHI (r5v3 va.p1) = (r5v2 va.p1), (r5v2 va.p1), (r5v2 va.p1), (r5v4 va.p1) binds: [B:8:0x0036, B:13:0x0041, B:19:0x004d, B:27:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x0064  */
    /* JADX WARN: Code duplicated, block: B:36:0x0068 A[SYNTHETIC] */
    public final s1 j(s1 s1Var) {
        EnumMap enumMap = new EnumMap(r1.class);
        for (r1 r1Var : q1.STORAGE.f42798b) {
            p1 p1Var = (p1) this.f42846a.get(r1Var);
            p1 p1Var2 = (p1) s1Var.f42846a.get(r1Var);
            if (p1Var != null) {
                if (p1Var2 != null) {
                    p1 p1Var3 = p1.UNINITIALIZED;
                    if (p1Var != p1Var3) {
                        if (p1Var2 != p1Var3) {
                            p1 p1Var4 = p1.POLICY;
                            if (p1Var != p1Var4) {
                                if (p1Var2 != p1Var4) {
                                    p1 p1Var5 = p1.DENIED;
                                    if (p1Var == p1Var5 || p1Var2 == p1Var5) {
                                        p1Var = p1Var5;
                                    } else {
                                        p1Var = p1.GRANTED;
                                    }
                                }
                            }
                        }
                    }
                }
                if (p1Var != null) {
                    enumMap.put(r1Var, p1Var);
                }
            }
            p1Var = p1Var2;
            if (p1Var != null) {
                enumMap.put(r1Var, p1Var);
            }
        }
        return new s1(enumMap, 100);
    }

    public final s1 k(s1 s1Var) {
        EnumMap enumMap = new EnumMap(r1.class);
        for (r1 r1Var : q1.STORAGE.f42798b) {
            p1 p1Var = (p1) this.f42846a.get(r1Var);
            if (p1Var == p1.UNINITIALIZED) {
                p1Var = (p1) s1Var.f42846a.get(r1Var);
            }
            if (p1Var != null) {
                enumMap.put(r1Var, p1Var);
            }
        }
        return new s1(enumMap, this.f42847b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("source=");
        sb2.append(a(this.f42847b));
        for (r1 r1Var : q1.STORAGE.f42798b) {
            sb2.append(",");
            sb2.append(r1Var.f42831b);
            sb2.append("=");
            p1 p1Var = (p1) this.f42846a.get(r1Var);
            if (p1Var == null) {
                p1Var = p1.UNINITIALIZED;
            }
            sb2.append(p1Var);
        }
        return sb2.toString();
    }

    public s1(EnumMap enumMap, int i11) {
        EnumMap enumMap2 = new EnumMap(r1.class);
        this.f42846a = enumMap2;
        enumMap2.putAll(enumMap);
        this.f42847b = i11;
    }
}
