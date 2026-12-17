package m4;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Pair;
import com.huawei.hms.mlsdk.objects.internal.client.GQfX.kcUYe;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import m2.g;
import m2.h;
import n2.d0;
import na.ab;
import na.bb;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f28394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f28395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f28396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f28397f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String[] f28398g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f28399h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f28400i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c f28401j;
    public final HashMap k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f28402l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f28403m;

    public c(String str, String str2, long j11, long j12, f fVar, String[] strArr, String str3, String str4, c cVar) {
        this.f28392a = str;
        this.f28393b = str2;
        this.f28400i = str4;
        this.f28397f = fVar;
        this.f28398g = strArr;
        this.f28394c = str2 != null;
        this.f28395d = j11;
        this.f28396e = j12;
        str3.getClass();
        this.f28399h = str3;
        this.f28401j = cVar;
        this.k = new HashMap();
        this.f28402l = new HashMap();
    }

    public static c a(String str) {
        return new c(null, str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " "), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    public static SpannableStringBuilder e(String str, TreeMap treeMap) {
        if (!treeMap.containsKey(str)) {
            m2.a aVar = new m2.a();
            aVar.f28269a = new SpannableStringBuilder();
            aVar.f28270b = null;
            treeMap.put(str, aVar);
        }
        CharSequence charSequence = ((m2.a) treeMap.get(str)).f28269a;
        charSequence.getClass();
        return (SpannableStringBuilder) charSequence;
    }

    public final c b(int i11) {
        ArrayList arrayList = this.f28403m;
        if (arrayList != null) {
            return (c) arrayList.get(i11);
        }
        throw new IndexOutOfBoundsException();
    }

    public final int c() {
        ArrayList arrayList = this.f28403m;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final void d(TreeSet treeSet, boolean z5) {
        String str = this.f28392a;
        boolean zEquals = ok.a.PUSH_MINIFIED_BUTTON_ICON.equals(str);
        boolean zEquals2 = "div".equals(str);
        if (z5 || zEquals || (zEquals2 && this.f28400i != null)) {
            long j11 = this.f28395d;
            if (j11 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j11));
            }
            long j12 = this.f28396e;
            if (j12 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j12));
            }
        }
        if (this.f28403m == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f28403m.size(); i11++) {
            ((c) this.f28403m.get(i11)).d(treeSet, z5 || zEquals);
        }
    }

    public final boolean f(long j11) {
        long j12 = this.f28395d;
        long j13 = this.f28396e;
        if (j12 == -9223372036854775807L && j13 == -9223372036854775807L) {
            return true;
        }
        if (j12 <= j11 && j13 == -9223372036854775807L) {
            return true;
        }
        if (j12 != -9223372036854775807L || j11 >= j13) {
            return j12 <= j11 && j11 < j13;
        }
        return true;
    }

    public final void g(long j11, String str, ArrayList arrayList) {
        String str2;
        String str3 = this.f28399h;
        if (!"".equals(str3)) {
            str = str3;
        }
        if (f(j11) && "div".equals(this.f28392a) && (str2 = this.f28400i) != null) {
            arrayList.add(new Pair(str, str2));
            return;
        }
        for (int i11 = 0; i11 < c(); i11++) {
            b(i11).g(j11, str, arrayList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:143:0x020c  */
    /* JADX WARN: Code duplicated, block: B:146:0x021a  */
    /* JADX WARN: Code duplicated, block: B:148:0x021d  */
    /* JADX WARN: Code duplicated, block: B:150:0x0220  */
    /* JADX WARN: Code duplicated, block: B:151:0x0226  */
    /* JADX WARN: Code duplicated, block: B:153:0x0239  */
    /* JADX WARN: Code duplicated, block: B:165:0x026b  */
    /* JADX WARN: Code duplicated, block: B:168:0x0283  */
    /* JADX WARN: Code duplicated, block: B:169:0x0292  */
    /* JADX WARN: Code duplicated, block: B:172:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:174:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:177:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:180:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:193:0x02cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x02cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00be  */
    public final void h(long j11, Map map, HashMap map2, String str, TreeMap treeMap) {
        Iterator it;
        int i11;
        c cVar;
        int i12;
        f fVarA;
        int i13;
        float f10;
        float f11;
        float f12;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        RelativeSizeSpan[] relativeSizeSpanArr;
        int length;
        float sizeChange;
        int i14;
        RelativeSizeSpan relativeSizeSpan;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        Map map3 = map;
        if (f(j11)) {
            String str2 = this.f28399h;
            String str3 = "".equals(str2) ? str : str2;
            Iterator it2 = this.f28402l.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                String str4 = (String) entry.getKey();
                HashMap map4 = this.k;
                int iIntValue = map4.containsKey(str4) ? ((Integer) map4.get(str4)).intValue() : 0;
                int iIntValue2 = ((Integer) entry.getValue()).intValue();
                if (iIntValue != iIntValue2) {
                    m2.a aVar = (m2.a) treeMap.get(str4);
                    aVar.getClass();
                    e eVar = (e) map2.get(str3);
                    eVar.getClass();
                    int i21 = eVar.f28422j;
                    f fVarA2 = bb.a(this.f28397f, this.f28398g, map3);
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) aVar.f28269a;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                        aVar.f28269a = spannableStringBuilder;
                        aVar.f28270b = null;
                    }
                    if (fVarA2 != null) {
                        int i22 = fVarA2.f28430h;
                        int i23 = 1;
                        if (((i22 == -1 && fVarA2.f28431i == -1) ? -1 : (i22 == 1 ? (char) 1 : (char) 0) | (fVarA2.f28431i == 1 ? (char) 2 : (char) 0)) != -1) {
                            int i24 = fVarA2.f28430h;
                            if (i24 != -1) {
                                if (i24 == i23) {
                                    i17 = i23;
                                } else {
                                    i17 = 0;
                                }
                                if (fVarA2.f28431i == i23) {
                                    i18 = 2;
                                } else {
                                    i18 = 0;
                                }
                                i19 = i17 | i18;
                            } else if (fVarA2.f28431i == -1) {
                                i19 = -1;
                                i23 = 1;
                            } else {
                                i23 = 1;
                                if (i24 == i23) {
                                    i17 = i23;
                                } else {
                                    i17 = 0;
                                }
                                if (fVarA2.f28431i == i23) {
                                    i18 = 2;
                                } else {
                                    i18 = 0;
                                }
                                i19 = i17 | i18;
                            }
                            StyleSpan styleSpan = new StyleSpan(i19);
                            i11 = 33;
                            spannableStringBuilder.setSpan(styleSpan, iIntValue, iIntValue2, 33);
                        } else {
                            i11 = 33;
                        }
                        if (fVarA2.f28428f == i23) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), iIntValue, iIntValue2, i11);
                        }
                        if (fVarA2.f28429g == i23) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), iIntValue, iIntValue2, i11);
                        }
                        if (fVarA2.f28425c) {
                            if (!fVarA2.f28425c) {
                                throw new IllegalStateException("Font color has not been defined.");
                            }
                            ab.a(spannableStringBuilder, new ForegroundColorSpan(fVarA2.f28424b), iIntValue, iIntValue2);
                        }
                        if (fVarA2.f28427e) {
                            if (!fVarA2.f28427e) {
                                throw new IllegalStateException("Background color has not been defined.");
                            }
                            ab.a(spannableStringBuilder, new BackgroundColorSpan(fVarA2.f28426d), iIntValue, iIntValue2);
                        }
                        if (fVarA2.f28423a != null) {
                            ab.a(spannableStringBuilder, new TypefaceSpan(fVarA2.f28423a), iIntValue, iIntValue2);
                        }
                        b bVar = fVarA2.f28439r;
                        if (bVar != null) {
                            int i25 = bVar.f28389a;
                            if (i25 == -1) {
                                i25 = (i21 == 2 || i21 == 1) ? 3 : 1;
                                i16 = 1;
                            } else {
                                i16 = bVar.f28390b;
                            }
                            int i26 = bVar.f28391c;
                            if (i26 == -2) {
                                i26 = 1;
                            }
                            ab.a(spannableStringBuilder, new h(i25, i16, i26), iIntValue, iIntValue2);
                        }
                        int i27 = fVarA2.f28434m;
                        if (i27 == 2) {
                            c cVar2 = this.f28401j;
                            while (true) {
                                if (cVar2 == null) {
                                    cVar2 = null;
                                    break;
                                }
                                f fVarA3 = bb.a(cVar2.f28397f, cVar2.f28398g, map3);
                                if (fVarA3 != null && fVarA3.f28434m == 1) {
                                    break;
                                } else {
                                    cVar2 = cVar2.f28401j;
                                }
                            }
                            if (cVar2 != null) {
                                ArrayDeque arrayDeque = new ArrayDeque();
                                arrayDeque.push(cVar2);
                                while (true) {
                                    if (arrayDeque.isEmpty()) {
                                        cVar = null;
                                        break;
                                    }
                                    c cVar3 = (c) arrayDeque.pop();
                                    f fVarA4 = bb.a(cVar3.f28397f, cVar3.f28398g, map3);
                                    if (fVarA4 != null && fVarA4.f28434m == 3) {
                                        cVar = cVar3;
                                        break;
                                    }
                                    for (int iC = cVar3.c() - 1; iC >= 0; iC--) {
                                        arrayDeque.push(cVar3.b(iC));
                                    }
                                }
                                if (cVar != null) {
                                    if (cVar.c() == 1) {
                                        i12 = 0;
                                        if (cVar.b(0).f28393b != null) {
                                            String str5 = cVar.b(0).f28393b;
                                            String str6 = d0.f29648a;
                                            f fVarA5 = bb.a(cVar.f28397f, cVar.f28398g, map3);
                                            int i28 = fVarA5 != null ? fVarA5.f28435n : -1;
                                            if (i28 == -1 && (fVarA = bb.a(cVar2.f28397f, cVar2.f28398g, map3)) != null) {
                                                i28 = fVarA.f28435n;
                                            }
                                            spannableStringBuilder.setSpan(new g(str5, i28), iIntValue, iIntValue2, 33);
                                        }
                                    } else {
                                        i12 = 0;
                                    }
                                    n2.a.l("Skipping rubyText node without exactly one text child.");
                                }
                            }
                            if (fVarA2.f28438q == 1) {
                                ab.a(spannableStringBuilder, new m2.e(), iIntValue, iIntValue2);
                            }
                            i13 = fVarA2.f28432j;
                            f10 = 100.0f;
                            if (i13 != 1) {
                                it = it2;
                                f11 = 100.0f;
                                ab.a(spannableStringBuilder, new AbsoluteSizeSpan((int) fVarA2.k, true), iIntValue, iIntValue2);
                            } else if (i13 != 2) {
                                it = it2;
                                f11 = 100.0f;
                                ab.a(spannableStringBuilder, new RelativeSizeSpan(fVarA2.k), iIntValue, iIntValue2);
                            } else if (i13 != 3) {
                                it = it2;
                                f11 = 100.0f;
                            } else {
                                float f13 = fVarA2.k / 100.0f;
                                relativeSizeSpanArr = (RelativeSizeSpan[]) spannableStringBuilder.getSpans(iIntValue, iIntValue2, RelativeSizeSpan.class);
                                length = relativeSizeSpanArr.length;
                                int i29 = i12;
                                sizeChange = f13;
                                i14 = i29;
                                while (i14 < length) {
                                    float f14 = f10;
                                    relativeSizeSpan = relativeSizeSpanArr[i14];
                                    Iterator it3 = it2;
                                    if (spannableStringBuilder.getSpanStart(relativeSizeSpan) <= iIntValue && spannableStringBuilder.getSpanEnd(relativeSizeSpan) >= iIntValue2) {
                                        sizeChange = relativeSizeSpan.getSizeChange() * sizeChange;
                                    }
                                    if (spannableStringBuilder.getSpanStart(relativeSizeSpan) == iIntValue || spannableStringBuilder.getSpanEnd(relativeSizeSpan) != iIntValue2) {
                                        i15 = i14;
                                    } else {
                                        i15 = i14;
                                        if (spannableStringBuilder.getSpanFlags(relativeSizeSpan) == 33) {
                                            spannableStringBuilder.removeSpan(relativeSizeSpan);
                                        }
                                    }
                                    i14 = i15 + 1;
                                    f10 = f14;
                                    it2 = it3;
                                }
                                it = it2;
                                f11 = f10;
                                spannableStringBuilder.setSpan(new RelativeSizeSpan(sizeChange), iIntValue, iIntValue2, 33);
                            }
                            if (ok.a.PUSH_MINIFIED_BUTTON_ICON.equals(this.f28392a)) {
                                f12 = fVarA2.f28440s;
                                if (f12 != Float.MAX_VALUE) {
                                    aVar.f28284q = (f12 * (-90.0f)) / f11;
                                }
                                alignment = fVarA2.f28436o;
                                if (alignment != null) {
                                    aVar.f28271c = alignment;
                                }
                                alignment2 = fVarA2.f28437p;
                                if (alignment2 != null) {
                                    aVar.f28272d = alignment2;
                                }
                            }
                        } else if (i27 == 3 || i27 == 4) {
                            spannableStringBuilder.setSpan(new a(), iIntValue, iIntValue2, 33);
                        }
                        i12 = 0;
                        if (fVarA2.f28438q == 1) {
                            ab.a(spannableStringBuilder, new m2.e(), iIntValue, iIntValue2);
                        }
                        i13 = fVarA2.f28432j;
                        f10 = 100.0f;
                        if (i13 != 1) {
                            it = it2;
                            f11 = 100.0f;
                            ab.a(spannableStringBuilder, new AbsoluteSizeSpan((int) fVarA2.k, true), iIntValue, iIntValue2);
                        } else if (i13 != 2) {
                            it = it2;
                            f11 = 100.0f;
                            ab.a(spannableStringBuilder, new RelativeSizeSpan(fVarA2.k), iIntValue, iIntValue2);
                        } else if (i13 != 3) {
                            it = it2;
                            f11 = 100.0f;
                        } else {
                            float f15 = fVarA2.k / 100.0f;
                            relativeSizeSpanArr = (RelativeSizeSpan[]) spannableStringBuilder.getSpans(iIntValue, iIntValue2, RelativeSizeSpan.class);
                            length = relativeSizeSpanArr.length;
                            int i210 = i12;
                            sizeChange = f15;
                            i14 = i210;
                            while (i14 < length) {
                                float f16 = f10;
                                relativeSizeSpan = relativeSizeSpanArr[i14];
                                Iterator it4 = it2;
                                if (spannableStringBuilder.getSpanStart(relativeSizeSpan) <= iIntValue) {
                                    sizeChange = relativeSizeSpan.getSizeChange() * sizeChange;
                                }
                                if (spannableStringBuilder.getSpanStart(relativeSizeSpan) == iIntValue) {
                                    i15 = i14;
                                } else {
                                    i15 = i14;
                                }
                                i14 = i15 + 1;
                                f10 = f16;
                                it2 = it4;
                            }
                            it = it2;
                            f11 = f10;
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(sizeChange), iIntValue, iIntValue2, 33);
                        }
                        if (ok.a.PUSH_MINIFIED_BUTTON_ICON.equals(this.f28392a)) {
                            f12 = fVarA2.f28440s;
                            if (f12 != Float.MAX_VALUE) {
                                aVar.f28284q = (f12 * (-90.0f)) / f11;
                            }
                            alignment = fVarA2.f28436o;
                            if (alignment != null) {
                                aVar.f28271c = alignment;
                            }
                            alignment2 = fVarA2.f28437p;
                            if (alignment2 != null) {
                                aVar.f28272d = alignment2;
                            }
                        }
                    }
                    it2 = it;
                }
                it = it2;
                it2 = it;
            }
            int i31 = 0;
            while (i31 < c()) {
                b(i31).h(j11, map3, map2, str3, treeMap);
                i31++;
                map3 = map;
            }
        }
    }

    public final void i(long j11, boolean z5, String str, TreeMap treeMap) {
        HashMap map = this.k;
        map.clear();
        HashMap map2 = this.f28402l;
        map2.clear();
        String str2 = kcUYe.ZczE;
        String str3 = this.f28392a;
        if (str2.equals(str3)) {
            return;
        }
        String str4 = this.f28399h;
        String str5 = "".equals(str4) ? str : str4;
        if (this.f28394c && z5) {
            SpannableStringBuilder spannableStringBuilderE = e(str5, treeMap);
            String str6 = this.f28393b;
            str6.getClass();
            spannableStringBuilderE.append((CharSequence) str6);
            return;
        }
        if ("br".equals(str3) && z5) {
            e(str5, treeMap).append('\n');
            return;
        }
        if (f(j11)) {
            for (Map.Entry entry : treeMap.entrySet()) {
                String str7 = (String) entry.getKey();
                CharSequence charSequence = ((m2.a) entry.getValue()).f28269a;
                charSequence.getClass();
                map.put(str7, Integer.valueOf(charSequence.length()));
            }
            boolean zEquals = ok.a.PUSH_MINIFIED_BUTTON_ICON.equals(str3);
            for (int i11 = 0; i11 < c(); i11++) {
                b(i11).i(j11, z5 || zEquals, str5, treeMap);
            }
            if (zEquals) {
                SpannableStringBuilder spannableStringBuilderE2 = e(str5, treeMap);
                int length = spannableStringBuilderE2.length() - 1;
                while (length >= 0 && spannableStringBuilderE2.charAt(length) == ' ') {
                    length--;
                }
                if (length >= 0 && spannableStringBuilderE2.charAt(length) != '\n') {
                    spannableStringBuilderE2.append('\n');
                }
            }
            for (Map.Entry entry2 : treeMap.entrySet()) {
                String str8 = (String) entry2.getKey();
                CharSequence charSequence2 = ((m2.a) entry2.getValue()).f28269a;
                charSequence2.getClass();
                map2.put(str8, Integer.valueOf(charSequence2.length()));
            }
        }
    }
}
