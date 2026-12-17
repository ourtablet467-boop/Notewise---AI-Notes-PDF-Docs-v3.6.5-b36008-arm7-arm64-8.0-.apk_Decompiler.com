package a4;

import k2.e0;
import k2.g0;
import oa.uc;
import tc.b;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f90a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f91b;

    public a(String str, String str2) {
        this.f90a = b.y(str);
        this.f91b = str2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // k2.g0
    public final void b(e0 e0Var) {
        String str = this.f90a;
        str.getClass();
        byte b11 = -1;
        switch (str.hashCode()) {
            case -1935137620:
                if (str.equals("TOTALTRACKS")) {
                    b11 = 0;
                }
                break;
            case -215998278:
                if (str.equals("TOTALDISCS")) {
                    b11 = 1;
                }
                break;
            case -113312716:
                if (str.equals("TRACKNUMBER")) {
                    b11 = 2;
                }
                break;
            case 62359119:
                if (str.equals("ALBUM")) {
                    b11 = 3;
                }
                break;
            case 67703139:
                if (str.equals("GENRE")) {
                    b11 = 4;
                }
                break;
            case 79833656:
                if (str.equals("TITLE")) {
                    b11 = 5;
                }
                break;
            case 428414940:
                if (str.equals("DESCRIPTION")) {
                    b11 = 6;
                }
                break;
            case 993300766:
                if (str.equals("DISCNUMBER")) {
                    b11 = 7;
                }
                break;
            case 1746739798:
                if (str.equals("ALBUMARTIST")) {
                    b11 = 8;
                }
                break;
            case 1939198791:
                if (str.equals("ARTIST")) {
                    b11 = 9;
                }
                break;
        }
        String str2 = this.f91b;
        switch (b11) {
            case 0:
                Integer numF = uc.f(str2);
                if (numF != null) {
                    e0Var.f25474i = numF;
                }
                break;
            case 1:
                Integer numF2 = uc.f(str2);
                if (numF2 != null) {
                    e0Var.f25486v = numF2;
                    return;
                }
                break;
            case 2:
                Integer numF3 = uc.f(str2);
                if (numF3 != null) {
                    e0Var.f25473h = numF3;
                    return;
                }
                break;
            case 3:
                e0Var.f25468c = str2;
                return;
            case 4:
                e0Var.f25487w = str2;
                return;
            case 5:
                e0Var.f25466a = str2;
                return;
            case 6:
                e0Var.f25470e = str2;
                return;
            case 7:
                Integer numF4 = uc.f(str2);
                if (numF4 != null) {
                    e0Var.f25485u = numF4;
                    return;
                }
                break;
            case 8:
                e0Var.f25469d = str2;
                return;
            case 9:
                e0Var.f25467b = str2;
                return;
            default:
                return;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f90a.equals(aVar.f90a) && this.f91b.equals(aVar.f91b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f91b.hashCode() + k2.a.T(527, 31, this.f90a);
    }

    public final String toString() {
        return "VC: " + this.f90a + "=" + this.f91b;
    }
}
