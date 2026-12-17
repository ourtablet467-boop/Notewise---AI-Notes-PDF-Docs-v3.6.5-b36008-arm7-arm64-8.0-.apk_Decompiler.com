package x00;

import com.google.android.gms.internal.p000firebaseauthapi.e3;
import io.realm.v1;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import oa.qb;
import r60.u;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class i implements s60.a {
    public static final Pattern k = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Pattern f44788l = Pattern.compile("^ *(?:\n *)?");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Pattern f44789m = Pattern.compile("^[\\p{Zs}\t\r\n\f]");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Pattern f44790n = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Pattern f44791o = Pattern.compile("\\s+");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e3 f44792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f44793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BitSet f44794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f44795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f44796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public v1 f44797f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f44798g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f44799h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public o60.d f44800i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public o60.c f44801j;

    public i(e3 e3Var, boolean z5, List list, List list2) {
        l lVar;
        this.f44792a = e3Var;
        this.f44793b = z5;
        HashMap map = new HashMap(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h hVar = (h) it.next();
            char cD = hVar.d();
            List arrayList = (List) map.get(Character.valueOf(cD));
            if (arrayList == null) {
                arrayList = new ArrayList(1);
                map.put(Character.valueOf(cD), arrayList);
            }
            arrayList.add(hVar);
        }
        this.f44795d = map;
        HashMap map2 = new HashMap();
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            u60.a aVar = (u60.a) it2.next();
            char cE = aVar.e();
            char c8 = aVar.c();
            if (cE == c8) {
                u60.a aVar2 = (u60.a) map2.get(Character.valueOf(cE));
                if (aVar2 == null || aVar2.e() != aVar2.c()) {
                    b(cE, aVar, map2);
                } else {
                    if (aVar2 instanceof l) {
                        lVar = (l) aVar2;
                    } else {
                        l lVar2 = new l(cE);
                        lVar2.f(aVar2);
                        lVar = lVar2;
                    }
                    lVar.f(aVar);
                    map2.put(Character.valueOf(cE), lVar);
                }
            } else {
                b(cE, aVar, map2);
                b(c8, aVar, map2);
            }
        }
        this.f44796e = map2;
        Set setKeySet = this.f44795d.keySet();
        Set setKeySet2 = map2.keySet();
        BitSet bitSet = new BitSet();
        Iterator it3 = setKeySet.iterator();
        while (it3.hasNext()) {
            bitSet.set(((Character) it3.next()).charValue());
        }
        Iterator it4 = setKeySet2.iterator();
        while (it4.hasNext()) {
            bitSet.set(((Character) it4.next()).charValue());
        }
        this.f44794c = bitSet;
    }

    public static void b(char c8, u60.a aVar, HashMap map) {
        if (((u60.a) map.put(Character.valueOf(c8), aVar)) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c8 + "'");
    }

    @Override // s60.a
    public final void a(String str, v1 v1Var) {
        v1 uVar;
        v1 uVar2;
        boolean z5;
        boolean z11;
        o60.j jVar;
        this.f44798g = str.trim();
        this.f44799h = 0;
        this.f44800i = null;
        this.f44801j = null;
        this.f44797f = v1Var;
        while (true) {
            char cD = d();
            if (cD == 0) {
                uVar2 = null;
            } else {
                List<h> list = (List) this.f44795d.get(Character.valueOf(cD));
                if (list != null) {
                    int i11 = this.f44799h;
                    uVar2 = null;
                    for (h hVar : list) {
                        hVar.f44784a = this;
                        hVar.f44785b = this.f44797f;
                        hVar.f44786c = this.f44798g;
                        hVar.f44787d = this.f44799h;
                        uVar = hVar.b();
                        this.f44799h = hVar.f44787d;
                        if (uVar != null) {
                            uVar2 = uVar;
                            break;
                        } else {
                            this.f44799h = i11;
                            uVar2 = uVar;
                        }
                    }
                } else {
                    u60.a aVar = (u60.a) this.f44796e.get(Character.valueOf(cD));
                    if (aVar == null) {
                        int i12 = this.f44799h;
                        int length = this.f44798g.length();
                        while (true) {
                            int i13 = this.f44799h;
                            if (i13 == length) {
                                break;
                            }
                            if (this.f44794c.get(this.f44798g.charAt(i13))) {
                                break;
                            } else {
                                this.f44799h++;
                            }
                        }
                        int i14 = this.f44799h;
                        if (i12 != i14) {
                            uVar = new u(this.f44798g.substring(i12, i14));
                            uVar2 = uVar;
                            break;
                        }
                    } else {
                        int i15 = this.f44799h;
                        int i16 = 0;
                        while (d() == cD) {
                            i16++;
                            this.f44799h++;
                        }
                        if (i16 < aVar.d()) {
                            this.f44799h = i15;
                            jVar = null;
                        } else {
                            String strSubstring = i15 == 0 ? "\n" : this.f44798g.substring(i15 - 1, i15);
                            char cD2 = d();
                            String strValueOf = cD2 != 0 ? String.valueOf(cD2) : "\n";
                            Pattern pattern = k;
                            boolean zMatches = pattern.matcher(strSubstring).matches();
                            Pattern pattern2 = f44789m;
                            boolean zMatches2 = pattern2.matcher(strSubstring).matches();
                            boolean zMatches3 = pattern.matcher(strValueOf).matches();
                            boolean zMatches4 = pattern2.matcher(strValueOf).matches();
                            boolean z12 = !zMatches4 && (!zMatches3 || zMatches2 || zMatches);
                            boolean z13 = !zMatches2 && (!zMatches || zMatches4 || zMatches3);
                            if (cD == '_') {
                                z11 = z12 && (!z13 || zMatches);
                                z5 = z13 && (!z12 || zMatches3);
                            } else {
                                boolean z14 = z12 && cD == aVar.e();
                                z5 = z13 && cD == aVar.c();
                                z11 = z14;
                            }
                            this.f44799h = i15;
                            jVar = new o60.j(i16, z11, z5);
                        }
                        if (jVar != null) {
                            int i17 = jVar.f31588a;
                            int i18 = this.f44799h;
                            int i19 = i18 + i17;
                            this.f44799h = i19;
                            o60.j jVar2 = jVar;
                            u uVar3 = new u(this.f44798g.substring(i18, i19));
                            boolean z15 = jVar2.f31590c;
                            boolean z16 = jVar2.f31589b;
                            o60.d dVar = this.f44800i;
                            o60.d dVar2 = new o60.d(uVar3, cD, z15, z16, dVar);
                            this.f44800i = dVar2;
                            dVar2.f31557g = i17;
                            dVar2.f31558h = i17;
                            if (dVar != null) {
                                dVar.f31556f = dVar2;
                            }
                            uVar2 = uVar3;
                        }
                    }
                    uVar2 = null;
                }
                if (uVar2 == null) {
                    this.f44799h++;
                    uVar2 = new u(String.valueOf(cD));
                }
            }
            if (uVar2 == null) {
                break;
            } else {
                v1Var.d(uVar2);
            }
        }
        e(null);
        v1 v1Var2 = (v1) v1Var.f23941c;
        v1 v1Var3 = (v1) v1Var.f23942d;
        if (v1Var2 == v1Var3) {
            return;
        }
        qb.b(v1Var2, v1Var3);
    }

    public final String c(Pattern pattern) {
        if (this.f44799h >= this.f44798g.length()) {
            return null;
        }
        Matcher matcher = pattern.matcher(this.f44798g);
        matcher.region(this.f44799h, this.f44798g.length());
        if (!matcher.find()) {
            return null;
        }
        this.f44799h = matcher.end();
        return matcher.group();
    }

    public final char d() {
        if (this.f44799h < this.f44798g.length()) {
            return this.f44798g.charAt(this.f44799h);
        }
        return (char) 0;
    }

    public final void e(o60.d dVar) {
        boolean z5;
        v1 v1Var;
        HashMap map = new HashMap();
        o60.d dVar2 = this.f44800i;
        while (dVar2 != null) {
            o60.d dVar3 = dVar2.f31555e;
            if (dVar3 == dVar) {
                break;
            } else {
                dVar2 = dVar3;
            }
        }
        while (dVar2 != null) {
            u uVar = dVar2.f31551a;
            char c8 = dVar2.f31552b;
            u60.a aVar = (u60.a) this.f44796e.get(Character.valueOf(c8));
            if (!dVar2.f31554d || aVar == null) {
                dVar2 = dVar2.f31556f;
            } else {
                char cE = aVar.e();
                o60.d dVar4 = dVar2.f31555e;
                int iA = 0;
                boolean z11 = false;
                while (true) {
                    if (dVar4 == null || dVar4 == dVar || dVar4 == map.get(Character.valueOf(c8))) {
                        z5 = z11;
                        z11 = false;
                        break;
                    }
                    if (dVar4.f31553c && dVar4.f31552b == cE) {
                        iA = aVar.a(dVar4, dVar2);
                        z11 = true;
                        if (iA > 0) {
                            z5 = true;
                            break;
                        }
                    }
                    dVar4 = dVar4.f31555e;
                }
                if (z11) {
                    u uVar2 = dVar4.f31551a;
                    dVar4.f31557g -= iA;
                    dVar2.f31557g -= iA;
                    uVar2.f37793g = df.f.h(iA, 0, uVar2.f37793g);
                    uVar.f37793g = df.f.h(iA, 0, uVar.f37793g);
                    o60.d dVar5 = dVar2.f31555e;
                    while (dVar5 != null && dVar5 != dVar4) {
                        o60.d dVar6 = dVar5.f31555e;
                        f(dVar5);
                        dVar5 = dVar6;
                    }
                    if (uVar2 != uVar && (v1Var = (v1) uVar2.f23944f) != uVar) {
                        qb.b(v1Var, (v1) uVar.f23943e);
                    }
                    aVar.b(uVar2, uVar, iA);
                    if (dVar4.f31557g == 0) {
                        dVar4.f31551a.t();
                        f(dVar4);
                    }
                    if (dVar2.f31557g == 0) {
                        o60.d dVar7 = dVar2.f31556f;
                        uVar.t();
                        f(dVar2);
                        dVar2 = dVar7;
                    }
                } else {
                    if (!z5) {
                        map.put(Character.valueOf(c8), dVar2.f31555e);
                        if (!dVar2.f31553c) {
                            f(dVar2);
                        }
                    }
                    dVar2 = dVar2.f31556f;
                }
            }
        }
        while (true) {
            o60.d dVar8 = this.f44800i;
            if (dVar8 == null || dVar8 == dVar) {
                return;
            } else {
                f(dVar8);
            }
        }
    }

    public final void f(o60.d dVar) {
        o60.d dVar2 = dVar.f31555e;
        if (dVar2 != null) {
            dVar2.f31556f = dVar.f31556f;
        }
        o60.d dVar3 = dVar.f31556f;
        if (dVar3 == null) {
            this.f44800i = dVar2;
        } else {
            dVar3.f31555e = dVar2;
        }
    }
}
