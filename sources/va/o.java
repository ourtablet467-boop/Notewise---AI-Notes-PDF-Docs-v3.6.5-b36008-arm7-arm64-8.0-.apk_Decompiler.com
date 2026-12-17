package va;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final o f42749f = new o((Boolean) null, 100, (Boolean) null, (String) null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f42750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f42751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Boolean f42752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f42753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final EnumMap f42754e;

    public o(Boolean bool, int i11, Boolean bool2, String str) {
        EnumMap enumMap = new EnumMap(r1.class);
        this.f42754e = enumMap;
        enumMap.put(r1.AD_USER_DATA, bool == null ? p1.UNINITIALIZED : bool.booleanValue() ? p1.GRANTED : p1.DENIED);
        this.f42750a = i11;
        this.f42751b = d();
        this.f42752c = bool2;
        this.f42753d = str;
    }

    public static o b(String str) {
        if (str == null || str.length() <= 0) {
            return f42749f;
        }
        String[] strArrSplit = str.split(":");
        int i11 = Integer.parseInt(strArrSplit[0]);
        EnumMap enumMap = new EnumMap(r1.class);
        r1[] r1VarArr = q1.DMA.f42798b;
        int length = r1VarArr.length;
        int i12 = 1;
        int i13 = 0;
        while (i13 < length) {
            enumMap.put(r1VarArr[i13], s1.e(strArrSplit[i12].charAt(0)));
            i13++;
            i12++;
        }
        return new o(enumMap, i11, (Boolean) null, (String) null);
    }

    public static o c(int i11, Bundle bundle) {
        if (bundle == null) {
            return new o((Boolean) null, i11, (Boolean) null, (String) null);
        }
        EnumMap enumMap = new EnumMap(r1.class);
        for (r1 r1Var : q1.DMA.f42798b) {
            enumMap.put(r1Var, s1.d(bundle.getString(r1Var.f42831b)));
        }
        return new o(enumMap, i11, bundle.containsKey("is_dma_region") ? Boolean.valueOf(bundle.getString("is_dma_region")) : null, bundle.getString("cps_display_str"));
    }

    public final p1 a() {
        p1 p1Var = (p1) this.f42754e.get(r1.AD_USER_DATA);
        if (p1Var == null) {
            p1Var = p1.UNINITIALIZED;
        }
        return p1Var;
    }

    public final String d() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f42750a);
        for (r1 r1Var : q1.DMA.f42798b) {
            sb2.append(":");
            sb2.append(s1.h((p1) this.f42754e.get(r1Var)));
        }
        return sb2.toString();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (this.f42751b.equalsIgnoreCase(oVar.f42751b) && Objects.equals(this.f42752c, oVar.f42752c)) {
                return Objects.equals(this.f42753d, oVar.f42753d);
            }
        }
        return false;
    }

    public final int hashCode() {
        int i11;
        Boolean bool = this.f42752c;
        if (bool == null) {
            i11 = 3;
        } else {
            i11 = true != bool.booleanValue() ? 13 : 7;
        }
        String str = this.f42753d;
        return ((str == null ? 17 : str.hashCode()) * 137) + this.f42751b.hashCode() + (i11 * 29);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("source=");
        sb2.append(s1.a(this.f42750a));
        for (r1 r1Var : q1.DMA.f42798b) {
            sb2.append(",");
            sb2.append(r1Var.f42831b);
            sb2.append("=");
            p1 p1Var = (p1) this.f42754e.get(r1Var);
            if (p1Var == null) {
                sb2.append("uninitialized");
            } else {
                int iOrdinal = p1Var.ordinal();
                if (iOrdinal == 0) {
                    sb2.append("uninitialized");
                } else if (iOrdinal == 1) {
                    sb2.append("eu_consent_policy");
                } else if (iOrdinal == 2) {
                    sb2.append("denied");
                } else if (iOrdinal == 3) {
                    sb2.append("granted");
                }
            }
        }
        Boolean bool = this.f42752c;
        if (bool != null) {
            sb2.append(",isDmaRegion=");
            sb2.append(bool);
        }
        String str = this.f42753d;
        if (str != null) {
            sb2.append(",cpsDisplayStr=");
            sb2.append(str);
        }
        return sb2.toString();
    }

    public o(EnumMap enumMap, int i11, Boolean bool, String str) {
        EnumMap enumMap2 = new EnumMap(r1.class);
        this.f42754e = enumMap2;
        enumMap2.putAll(enumMap);
        this.f42750a = i11;
        this.f42751b = d();
        this.f42752c = bool;
        this.f42753d = str;
    }
}
