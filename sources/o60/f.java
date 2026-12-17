package o60;

import h00.p4;
import io.realm.v1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import r60.r;
import r60.v;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final LinkedHashSet f31561p = new LinkedHashSet(Arrays.asList(r60.b.class, r60.h.class, r60.f.class, r60.i.class, v.class, r60.o.class, r60.l.class));

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Map f31562q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f31563a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f31566d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f31570h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f31571i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final s60.b f31572j;
    public final List k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e f31573l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f31575n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final LinkedHashSet f31576o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31564b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31565c = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f31567e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f31568f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f31569g = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final LinkedHashMap f31574m = new LinkedHashMap();

    static {
        HashMap map = new HashMap();
        map.put(r60.b.class, new a(0));
        map.put(r60.h.class, new a(2));
        map.put(r60.f.class, new a(1));
        map.put(r60.i.class, new a(3));
        map.put(v.class, new a(6));
        map.put(r60.o.class, new a(5));
        map.put(r60.l.class, new a(4));
        f31562q = Collections.unmodifiableMap(map);
    }

    public f(ArrayList arrayList, s60.b bVar, ArrayList arrayList2) {
        ArrayList arrayList3 = new ArrayList();
        this.f31575n = arrayList3;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f31576o = linkedHashSet;
        this.f31571i = arrayList;
        this.f31572j = bVar;
        this.k = arrayList2;
        e eVar = new e(0);
        this.f31573l = eVar;
        arrayList3.add(eVar);
        linkedHashSet.add(eVar);
    }

    public final void a(t60.a aVar) {
        while (!h().b(aVar.d())) {
            e(h());
        }
        h().d().d(aVar.d());
        this.f31575n.add(aVar);
        this.f31576o.add(aVar);
    }

    public final void b(p pVar) {
        l lVar = pVar.f31628b;
        lVar.a();
        ArrayList arrayList = lVar.f31612c;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            r60.n nVar = (r60.n) obj;
            r rVar = pVar.f31627a;
            nVar.t();
            v1 v1Var = (v1) rVar.f23943e;
            nVar.f23943e = v1Var;
            if (v1Var != null) {
                v1Var.f23944f = nVar;
            }
            nVar.f23944f = rVar;
            rVar.f23943e = nVar;
            v1 v1Var2 = (v1) rVar.f23940b;
            nVar.f23940b = v1Var2;
            if (((v1) nVar.f23943e) == null) {
                v1Var2.f23941c = nVar;
            }
            String str = nVar.f37787g;
            LinkedHashMap linkedHashMap = this.f31574m;
            if (!linkedHashMap.containsKey(str)) {
                linkedHashMap.put(str, nVar);
            }
        }
    }

    public final void c() {
        CharSequence charSequenceSubSequence;
        if (this.f31566d) {
            int i11 = this.f31564b + 1;
            CharSequence charSequence = this.f31563a;
            CharSequence charSequenceSubSequence2 = charSequence.subSequence(i11, charSequence.length());
            int i12 = 4 - (this.f31565c % 4);
            StringBuilder sb2 = new StringBuilder(charSequenceSubSequence2.length() + i12);
            for (int i13 = 0; i13 < i12; i13++) {
                sb2.append(' ');
            }
            sb2.append(charSequenceSubSequence2);
            charSequenceSubSequence = sb2.toString();
        } else {
            CharSequence charSequence2 = this.f31563a;
            charSequenceSubSequence = charSequence2.subSequence(this.f31564b, charSequence2.length());
        }
        h().a(charSequenceSubSequence);
    }

    public final void d() {
        if (this.f31563a.charAt(this.f31564b) != '\t') {
            this.f31564b++;
            this.f31565c++;
        } else {
            this.f31564b++;
            int i11 = this.f31565c;
            this.f31565c = (4 - (i11 % 4)) + i11;
        }
    }

    public final void e(t60.a aVar) {
        if (h() == aVar) {
            ArrayList arrayList = this.f31575n;
            arrayList.remove(arrayList.size() - 1);
        }
        if (aVar instanceof p) {
            b((p) aVar);
        }
        aVar.c();
    }

    public final void f(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            e((t60.a) list.get(size));
        }
    }

    public final void g() {
        int i11 = this.f31564b;
        int i12 = this.f31565c;
        this.f31570h = true;
        int length = this.f31563a.length();
        while (i11 < length) {
            char cCharAt = this.f31563a.charAt(i11);
            if (cCharAt == '\t') {
                i11++;
                i12 += 4 - (i12 % 4);
            } else if (cCharAt != ' ') {
                this.f31570h = false;
                break;
            } else {
                i11++;
                i12++;
            }
        }
        this.f31567e = i11;
        this.f31568f = i12;
        this.f31569g = i12 - this.f31565c;
    }

    public final t60.a h() {
        return (t60.a) n2.q.f(1, this.f31575n);
    }

    public final void i(String str) {
        p4 p4VarA;
        int length = str.length();
        StringBuilder sb2 = null;
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt == 0) {
                if (sb2 == null) {
                    sb2 = new StringBuilder(length);
                    sb2.append((CharSequence) str, 0, i11);
                }
                sb2.append((char) 65533);
            } else if (sb2 != null) {
                sb2.append(cCharAt);
            }
        }
        if (sb2 != null) {
            str = sb2.toString();
        }
        this.f31563a = str;
        this.f31564b = 0;
        this.f31565c = 0;
        this.f31566d = false;
        ArrayList arrayList = this.f31575n;
        int i12 = 1;
        for (t60.a aVar : arrayList.subList(1, arrayList.size())) {
            g();
            nc.c cVarG = aVar.g(this);
            if (cVarG == null) {
                break;
            }
            if (cVarG.f30664c) {
                e(aVar);
                return;
            }
            int i13 = cVarG.f30662a;
            if (i13 != -1) {
                k(i13);
            } else {
                int i14 = cVarG.f30663b;
                if (i14 != -1) {
                    j(i14);
                }
            }
            i12++;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.subList(i12, arrayList.size()));
        aVar = (t60.a) arrayList.get(i12 - 1);
        boolean zIsEmpty = arrayList2.isEmpty();
        boolean zE = (aVar.d() instanceof r) || aVar.e();
        while (zE) {
            g();
            if (this.f31570h || (this.f31569g < 4 && Character.isLetter(Character.codePointAt(this.f31563a, this.f31567e)))) {
                k(this.f31567e);
                break;
            }
            j.p pVar = new j.p(aVar, 14);
            Iterator it = this.f31571i.iterator();
            do {
                if (!it.hasNext()) {
                    p4VarA = null;
                    break;
                }
                p4VarA = ((t60.b) it.next()).a(this, pVar);
            } while (p4VarA == null);
            if (p4VarA == null) {
                k(this.f31567e);
                break;
            }
            if (!zIsEmpty) {
                f(arrayList2);
                zIsEmpty = true;
            }
            int i15 = p4VarA.f21290a;
            if (i15 != -1) {
                k(i15);
            } else {
                int i16 = p4VarA.f21291b;
                if (i16 != -1) {
                    j(i16);
                }
            }
            if (p4VarA.f21292c) {
                t60.a aVarH = h();
                arrayList.remove(arrayList.size() - 1);
                this.f31576o.remove(aVarH);
                if (aVarH instanceof p) {
                    b((p) aVarH);
                }
                aVarH.d().t();
            }
            t60.a[] aVarArr = (t60.a[]) p4VarA.f21293d;
            for (t60.a aVar2 : aVarArr) {
                a(aVar2);
                zE = aVar2.e();
            }
        }
        if (!zIsEmpty && !this.f31570h) {
            t60.a aVarH2 = h();
            aVarH2.getClass();
            if (aVarH2 instanceof p) {
                c();
                return;
            }
        }
        if (!zIsEmpty) {
            f(arrayList2);
        }
        if (!aVar2.e()) {
            c();
        } else {
            if (this.f31570h) {
                return;
            }
            a(new p());
            c();
        }
    }

    public final void j(int i11) {
        int i12;
        int i13 = this.f31568f;
        if (i11 >= i13) {
            this.f31564b = this.f31567e;
            this.f31565c = i13;
        }
        int length = this.f31563a.length();
        while (true) {
            i12 = this.f31565c;
            if (i12 >= i11 || this.f31564b == length) {
                break;
            } else {
                d();
            }
        }
        if (i12 <= i11) {
            this.f31566d = false;
            return;
        }
        this.f31564b--;
        this.f31565c = i11;
        this.f31566d = true;
    }

    public final void k(int i11) {
        int i12 = this.f31567e;
        if (i11 >= i12) {
            this.f31564b = i12;
            this.f31565c = this.f31568f;
        }
        int length = this.f31563a.length();
        while (true) {
            int i13 = this.f31564b;
            if (i13 >= i11 || i13 == length) {
                break;
            } else {
                d();
            }
        }
        this.f31566d = false;
    }
}
