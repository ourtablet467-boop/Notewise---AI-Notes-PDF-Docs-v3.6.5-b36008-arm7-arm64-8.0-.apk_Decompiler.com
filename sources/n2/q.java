package n2;

import androidx.lifecycle.i1;
import androidx.lifecycle.l1;
import c3.lLkm.QMGcFKCmWznq;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f29705a = 1;

    public static final int a(int i11) {
        switch (z.d.e(i11)) {
            case 0:
            case 1:
                return 4;
            case 2:
            case 7:
                return 1;
            case 3:
                return 8;
            case 4:
            case 5:
                return -1;
            case 6:
                return 2;
            default:
                throw new IllegalArgumentException("DataType error: DataType " + y(i11) + " is not supported yet");
        }
    }

    public static int b(int i11, int i12, int i13) {
        return (Integer.hashCode(i11) + i12) * i13;
    }

    public static int c(int i11, int i12, int i13, int i14) {
        return ((i11 - i12) / i13) + i14;
    }

    public static l1 d(s1.f0 f0Var, String str, s1.f0 f0Var2, String str2) {
        Intrinsics.checkNotNullParameter(f0Var, str);
        l1 viewModelStore = f0Var.getViewModelStore();
        Intrinsics.checkNotNullParameter(f0Var2, str2);
        return viewModelStore;
    }

    public static f2.c e(s1.f0 f0Var, String str, l1 l1Var, String str2) {
        Intrinsics.checkNotNullParameter(f0Var, str);
        f2.c defaultViewModelCreationExtras = f0Var.getDefaultViewModelCreationExtras();
        Intrinsics.checkNotNullParameter(l1Var, str2);
        return defaultViewModelCreationExtras;
    }

    public static Object f(int i11, ArrayList arrayList) {
        return arrayList.get(arrayList.size() - i11);
    }

    public static String g(int i11, String str) {
        return str + i11;
    }

    public static String h(int i11, String str, StringBuilder sb2) {
        sb2.append(str);
        sb2.append(i11);
        return sb2.toString();
    }

    public static String i(long j11, String str) {
        return str + j11;
    }

    public static String j(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    public static String k(StringBuilder sb2, String str, char c8) {
        sb2.append(str);
        sb2.append(c8);
        return sb2.toString();
    }

    public static String l(StringBuilder sb2, List list, char c8) {
        sb2.append(list);
        sb2.append(c8);
        return sb2.toString();
    }

    public static String m(Object[] objArr, int i11, String str, String str2, StringBuilder sb2) {
        String str3 = String.format(str, Arrays.copyOf(objArr, i11));
        Intrinsics.checkNotNullExpressionValue(str3, str2);
        sb2.append(str3);
        return sb2.toString();
    }

    public static StringBuilder n(int i11, int i12, String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(i11);
        sb2.append(str2);
        sb2.append(i12);
        sb2.append(str3);
        return sb2;
    }

    public static HashMap o(Class cls, na.g gVar) {
        HashMap map = new HashMap();
        map.put(cls, gVar);
        return map;
    }

    public static HashMap p(Class cls, oa.r rVar) {
        HashMap map = new HashMap();
        map.put(cls, rVar);
        return map;
    }

    public static HashMap q(Class cls, pa.c0 c0Var) {
        HashMap map = new HashMap();
        map.put(cls, c0Var);
        return map;
    }

    public static ko.b0 r(l1 l1Var, i1 i1Var, f2.c cVar, Class cls, String str) {
        ko.b0 b0Var = new ko.b0(l1Var, i1Var, cVar);
        Intrinsics.checkNotNullParameter(cls, str);
        return b0Var;
    }

    public static na.g s(int i11, HashMap map) {
        Collections.unmodifiableMap(new HashMap(map));
        return new na.g(i11);
    }

    public static oa.r t(int i11, HashMap map) {
        Collections.unmodifiableMap(new HashMap(map));
        return new oa.r(i11);
    }

    public static pa.c0 u(int i11, HashMap map) {
        Collections.unmodifiableMap(new HashMap(map));
        return new pa.c0(i11);
    }

    public static /* synthetic */ void v(int i11) {
        if (i11 == 0) {
            throw new NullPointerException("null reference");
        }
    }

    public static /* synthetic */ String w(int i11) {
        if (i11 == 1) {
            return "FROM_APPLICATION_ONLY";
        }
        if (i11 == 2) {
            return "FROM_SYSTEM_ONLY";
        }
        if (i11 == 3) {
            return "PREFER_SYSTEM_OVER_APPLICATION";
        }
        throw null;
    }

    public static /* synthetic */ String x(int i11) {
        switch (i11) {
            case 1:
                return "INITIALIZE";
            case 2:
                return "RESOURCE_CACHE";
            case 3:
                return "DATA_CACHE";
            case 4:
                return "SOURCE";
            case 5:
                return "ENCODE";
            case 6:
                return "FINISHED";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String y(int i11) {
        switch (i11) {
            case 1:
                return "FLOAT32";
            case 2:
                return "INT32";
            case 3:
                return "UINT8";
            case 4:
                return "INT64";
            case 5:
                return QMGcFKCmWznq.zcWetPxPdiqqah;
            case 6:
                return "BOOL";
            case 7:
                return "INT16";
            case 8:
                return "INT8";
            default:
                return "null";
        }
    }
}
