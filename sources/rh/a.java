package rh;

import com.huawei.hms.network.embedded.ra;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap f38174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashMap f38175d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f38176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f38177b;

    static {
        int[] iArr = {48, 57};
        int[] iArr2 = {9, 10, 12, 13, 32, 32};
        int[] iArr3 = {48, 57, 65, 90, 95, 95, 97, 122};
        HashMap map = new HashMap();
        f38174c = map;
        map.put("\\d", new a(1, iArr));
        map.put("\\D", new a(-1, iArr));
        map.put("\\s", new a(1, iArr2));
        map.put("\\S", new a(-1, iArr2));
        map.put("\\w", new a(1, iArr3));
        map.put("\\W", new a(-1, iArr3));
        int[] iArr4 = {48, 57, 65, 90, 97, 122};
        int[] iArr5 = {65, 90, 97, 122};
        int[] iArr6 = {0, 127};
        int[] iArr7 = {9, 9, 32, 32};
        int[] iArr8 = {0, 31, 127, 127};
        int[] iArr9 = {48, 57};
        int[] iArr10 = {33, ra.f13630r};
        int[] iArr11 = {97, 122};
        int[] iArr12 = {32, ra.f13630r};
        int[] iArr13 = {33, 47, 58, 64, 91, 96, 123, ra.f13630r};
        int[] iArr14 = {9, 13, 32, 32};
        int[] iArr15 = {65, 90};
        int[] iArr16 = {48, 57, 65, 90, 95, 95, 97, 122};
        int[] iArr17 = {48, 57, 65, 70, 97, 102};
        HashMap map2 = new HashMap();
        f38175d = map2;
        map2.put("[:alnum:]", new a(1, iArr4));
        map2.put("[:^alnum:]", new a(-1, iArr4));
        map2.put("[:alpha:]", new a(1, iArr5));
        map2.put("[:^alpha:]", new a(-1, iArr5));
        map2.put("[:ascii:]", new a(1, iArr6));
        map2.put("[:^ascii:]", new a(-1, iArr6));
        map2.put("[:blank:]", new a(1, iArr7));
        map2.put("[:^blank:]", new a(-1, iArr7));
        map2.put("[:cntrl:]", new a(1, iArr8));
        map2.put("[:^cntrl:]", new a(-1, iArr8));
        map2.put("[:digit:]", new a(1, iArr9));
        map2.put("[:^digit:]", new a(-1, iArr9));
        map2.put("[:graph:]", new a(1, iArr10));
        map2.put("[:^graph:]", new a(-1, iArr10));
        map2.put("[:lower:]", new a(1, iArr11));
        map2.put("[:^lower:]", new a(-1, iArr11));
        map2.put("[:print:]", new a(1, iArr12));
        map2.put("[:^print:]", new a(-1, iArr12));
        map2.put("[:punct:]", new a(1, iArr13));
        map2.put("[:^punct:]", new a(-1, iArr13));
        map2.put("[:space:]", new a(1, iArr14));
        map2.put("[:^space:]", new a(-1, iArr14));
        map2.put("[:upper:]", new a(1, iArr15));
        map2.put("[:^upper:]", new a(-1, iArr15));
        map2.put("[:word:]", new a(1, iArr16));
        map2.put("[:^word:]", new a(-1, iArr16));
        map2.put("[:xdigit:]", new a(1, iArr17));
        map2.put("[:^xdigit:]", new a(-1, iArr17));
    }

    public a(int i11, int[] iArr) {
        this.f38176a = i11;
        this.f38177b = iArr;
    }
}
