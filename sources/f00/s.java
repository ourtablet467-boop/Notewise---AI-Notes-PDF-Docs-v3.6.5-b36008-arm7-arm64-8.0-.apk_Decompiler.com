package f00;

import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g60.u f18875c = new g60.u(String.valueOf(','), 4);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final s f18876d = new s(i.f18781c, false, new s(new i(2), true, new s()));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f18877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f18878b;

    public s(j jVar, boolean z5, s sVar) {
        String strE = jVar.e();
        tc.b.f(!strE.contains(","), "Comma is currently not allowed in message encoding");
        int size = sVar.f18877a.size();
        LinkedHashMap linkedHashMap = new LinkedHashMap(sVar.f18877a.containsKey(jVar.e()) ? size : size + 1);
        for (r rVar : sVar.f18877a.values()) {
            String strE2 = rVar.f18873a.e();
            if (!strE2.equals(strE)) {
                linkedHashMap.put(strE2, new r(rVar.f18873a, rVar.f18874b));
            }
        }
        linkedHashMap.put(strE, new r(jVar, z5));
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        this.f18877a = mapUnmodifiableMap;
        HashSet hashSet = new HashSet(mapUnmodifiableMap.size());
        for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
            if (((r) entry.getValue()).f18874b) {
                hashSet.add((String) entry.getKey());
            }
        }
        this.f18878b = f18875c.e(Collections.unmodifiableSet(hashSet)).getBytes(Charset.forName("US-ASCII"));
    }

    public s() {
        this.f18877a = new LinkedHashMap(0);
        this.f18878b = new byte[0];
    }
}
