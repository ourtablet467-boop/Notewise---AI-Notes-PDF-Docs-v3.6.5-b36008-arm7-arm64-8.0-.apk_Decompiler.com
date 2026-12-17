package p3;

import h00.h1;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import n2.r;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends h1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f34188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long[] f34189e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long[] f34190f;

    /* JADX WARN: Multi-variable type inference failed */
    public static Serializable G(int i11, r rVar) {
        boolean z5;
        int i12;
        if (i11 == 0) {
            return Double.valueOf(Double.longBitsToDouble(rVar.t()));
        }
        int i13 = 0;
        if (i11 == 1) {
            if (rVar.z() == 1) {
                z5 = i13;
                z5 = 1;
            }
            z5 = i13;
            return Boolean.valueOf(z5);
        }
        if (i11 == 2) {
            return I(rVar);
        }
        if (i11 != 3) {
            if (i11 == 8) {
                return H(rVar);
            }
            if (i11 != 10) {
                if (i11 != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(rVar.t()));
                rVar.N(2);
                return date;
            }
            int iD = rVar.D();
            ArrayList arrayList = new ArrayList(iD);
            while (i12 < iD) {
                Serializable serializableG = G(rVar.z(), rVar);
                if (serializableG != null) {
                    i12 = i13;
                    arrayList.add(serializableG);
                } else {
                    i12 = i13;
                }
                i12++;
            }
            i12 = i13;
            return arrayList;
        }
        HashMap map = new HashMap();
        while (true) {
            while (true) {
                String strI = I(rVar);
                int iZ = rVar.z();
                if (iZ == 9) {
                    return map;
                }
                Serializable serializableG2 = G(iZ, rVar);
                if (serializableG2 != null) {
                    map.put(strI, serializableG2);
                }
            }
        }
    }

    public static HashMap H(r rVar) {
        int iD = rVar.D();
        HashMap map = new HashMap(iD);
        for (int i11 = 0; i11 < iD; i11++) {
            String strI = I(rVar);
            Serializable serializableG = G(rVar.z(), rVar);
            if (serializableG != null) {
                map.put(strI, serializableG);
            }
        }
        return map;
    }

    public static String I(r rVar) {
        int iG = rVar.G();
        int i11 = rVar.f29711b;
        rVar.N(iG);
        return new String(rVar.f29710a, i11, iG);
    }
}
