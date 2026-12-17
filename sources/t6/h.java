package t6;

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashMap f39989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashMap f39990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f39991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public HashMap f39992f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f39993g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public w.l f39994h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public w.h f39995i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList f39996j;
    public Rect k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f39997l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f39998m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f39999n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f40000o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f39987a = new a0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f39988b = new HashSet();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f40001p = 0;

    public final void a(String str) {
        f7.c.b(str);
        this.f39988b.add(str);
    }

    public final float b() {
        return (long) (((this.f39998m - this.f39997l) / this.f39999n) * 1000.0f);
    }

    public final Map c() {
        float fC = f7.i.c();
        if (fC != this.f39991e) {
            for (Map.Entry entry : this.f39990d.entrySet()) {
                HashMap map = this.f39990d;
                String str = (String) entry.getKey();
                v vVar = (v) entry.getValue();
                float f10 = this.f39991e / fC;
                int i11 = (int) (vVar.f40066a * f10);
                int i12 = (int) (vVar.f40067b * f10);
                v vVar2 = new v(i11, i12, vVar.f40068c, vVar.f40069d, vVar.f40070e);
                Bitmap bitmap = vVar.f40071f;
                if (bitmap != null) {
                    vVar2.f40071f = Bitmap.createScaledBitmap(bitmap, i11, i12, true);
                }
                map.put(str, vVar2);
            }
        }
        this.f39991e = fC;
        return this.f39990d;
    }

    public final y6.h d(String str) {
        int i11;
        int size = this.f39993g.size();
        for (0; i11 < size; i11 + 1) {
            y6.h hVar = (y6.h) this.f39993g.get(i11);
            String str2 = hVar.f45999a;
            i11 = (str2.equalsIgnoreCase(str) || (str2.endsWith("\r") && str2.substring(0, str2.length() - 1).equalsIgnoreCase(str))) ? 0 : i11 + 1;
            return hVar;
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LottieComposition:\n");
        ArrayList arrayList = this.f39996j;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            sb2.append(((b7.d) obj).a("\t"));
        }
        return sb2.toString();
    }
}
