package lo;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements g4.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f27996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f27997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f27998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f27999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f28000f;

    public /* synthetic */ o(ViewGroup viewGroup, View view, View view2, MaterialButton materialButton, TextView textView) {
        this.f27996b = viewGroup;
        this.f27998d = view;
        this.f27999e = view2;
        this.f27997c = materialButton;
        this.f28000f = textView;
    }

    @Override // g4.d
    public int a(long j11) {
        long[] jArr = (long[]) this.f27998d;
        int iB = n2.d0.b(jArr, j11, false);
        if (iB < jArr.length) {
            return iB;
        }
        return -1;
    }

    @Override // g4.d
    public long c(int i11) {
        return ((long[]) this.f27998d)[i11];
    }

    @Override // g4.d
    public List h(long j11) {
        m4.c cVar = (m4.c) this.f27996b;
        Map map = (Map) this.f27999e;
        HashMap map2 = (HashMap) this.f28000f;
        HashMap map3 = (HashMap) this.f27997c;
        ArrayList arrayList = new ArrayList();
        cVar.g(j11, cVar.f28399h, arrayList);
        TreeMap treeMap = new TreeMap();
        cVar.i(j11, false, cVar.f28399h, treeMap);
        cVar.h(j11, map, map2, cVar.f28399h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            Pair pair = (Pair) obj;
            String str = (String) map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                m4.e eVar = (m4.e) map2.get(pair.first);
                eVar.getClass();
                arrayList2.add(new m2.b(null, null, null, bitmapDecodeByteArray, eVar.f28415c, 0, eVar.f28417e, eVar.f28414b, 0, IntCompanionObject.MIN_VALUE, -3.4028235E38f, eVar.f28418f, eVar.f28419g, false, -16777216, eVar.f28422j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            m4.e eVar2 = (m4.e) map2.get(entry.getKey());
            eVar2.getClass();
            m2.a aVar = (m2.a) entry.getValue();
            CharSequence charSequence = aVar.f28269a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (m4.a aVar2 : (m4.a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), m4.a.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(aVar2), spannableStringBuilder.getSpanEnd(aVar2), (CharSequence) "");
            }
            for (int i12 = 0; i12 < spannableStringBuilder.length(); i12++) {
                if (spannableStringBuilder.charAt(i12) == ' ') {
                    int i13 = i12 + 1;
                    int i14 = i13;
                    while (i14 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i14) == ' ') {
                        i14++;
                    }
                    int i15 = i14 - i13;
                    if (i15 > 0) {
                        spannableStringBuilder.delete(i12, i15 + i12);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            for (int i16 = 0; i16 < spannableStringBuilder.length() - 1; i16++) {
                if (spannableStringBuilder.charAt(i16) == '\n') {
                    int i17 = i16 + 1;
                    if (spannableStringBuilder.charAt(i17) == ' ') {
                        spannableStringBuilder.delete(i17, i16 + 2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            for (int i18 = 0; i18 < spannableStringBuilder.length() - 1; i18++) {
                if (spannableStringBuilder.charAt(i18) == ' ') {
                    int i19 = i18 + 1;
                    if (spannableStringBuilder.charAt(i19) == '\n') {
                        spannableStringBuilder.delete(i18, i19);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            float f10 = eVar2.f28415c;
            int i21 = eVar2.f28416d;
            aVar.f28273e = f10;
            aVar.f28274f = i21;
            aVar.f28275g = eVar2.f28417e;
            aVar.f28276h = eVar2.f28414b;
            aVar.f28279l = eVar2.f28418f;
            float f11 = eVar2.f28421i;
            int i22 = eVar2.f28420h;
            aVar.k = f11;
            aVar.f28278j = i22;
            aVar.f28283p = eVar2.f28422j;
            arrayList2.add(aVar.a());
        }
        return arrayList2;
    }

    @Override // g4.d
    public int i() {
        return ((long[]) this.f27998d).length;
    }

    public /* synthetic */ o(ViewGroup viewGroup, View view, ImageView imageView, View view2, View view3) {
        this.f27996b = viewGroup;
        this.f27999e = view;
        this.f27998d = imageView;
        this.f28000f = view2;
        this.f27997c = view3;
    }

    public /* synthetic */ o(ViewGroup viewGroup, MaterialButton materialButton, View view, View view2, TextView textView) {
        this.f27996b = viewGroup;
        this.f27997c = materialButton;
        this.f27998d = view;
        this.f27999e = view2;
        this.f28000f = textView;
    }

    public /* synthetic */ o(LinearLayout linearLayout, View view, View view2, View view3, Object obj) {
        this.f27996b = linearLayout;
        this.f27998d = view;
        this.f27999e = view2;
        this.f28000f = view3;
        this.f27997c = obj;
    }

    public o(m4.c cVar, HashMap map, HashMap map2, HashMap map3) {
        this.f27996b = cVar;
        this.f28000f = map2;
        this.f27997c = map3;
        this.f27999e = Collections.unmodifiableMap(map);
        TreeSet treeSet = new TreeSet();
        int i11 = 0;
        cVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i11] = ((Long) it.next()).longValue();
            i11++;
        }
        this.f27998d = jArr;
    }
}
