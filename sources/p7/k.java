package p7;

import android.graphics.Bitmap;
import i8.l;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import oa.ce;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Bitmap.Config[] f34439d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Bitmap.Config[] f34440e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Bitmap.Config[] f34441f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Bitmap.Config[] f34442g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Bitmap.Config[] f34443h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f34444a = new e(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ce f34445b = new ce(2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f34446c = new HashMap();

    static {
        Bitmap.Config[] configArr = (Bitmap.Config[]) Arrays.copyOf(new Bitmap.Config[]{Bitmap.Config.ARGB_8888, null}, 3);
        configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        f34439d = configArr;
        f34440e = configArr;
        f34441f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f34442g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f34443h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    public static String c(int i11, Bitmap.Config config) {
        return "[" + i11 + "](" + config + ")";
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void a(Integer num, Bitmap bitmap) {
        NavigableMap navigableMapD = d(bitmap.getConfig());
        Integer num2 = (Integer) navigableMapD.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapD.remove(num);
                return;
            } else {
                navigableMapD.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + c(l.c(bitmap), bitmap.getConfig()) + ", this: " + this);
    }

    public final Bitmap b(int i11, int i12, Bitmap.Config config) {
        Bitmap.Config[] configArr;
        int iD = l.d(config) * i11 * i12;
        e eVar = this.f34444a;
        h hVarG = (h) ((ArrayDeque) eVar.f21090c).poll();
        if (hVarG == null) {
            hVarG = eVar.G();
        }
        j jVar = (j) hVarG;
        jVar.f34437b = iD;
        jVar.f34438c = config;
        if (Bitmap.Config.RGBA_F16.equals(config)) {
            configArr = f34440e;
        } else {
            int i13 = i.f34435a[config.ordinal()];
            if (i13 == 1) {
                configArr = f34439d;
            } else if (i13 == 2) {
                configArr = f34441f;
            } else if (i13 != 3) {
                configArr = i13 != 4 ? new Bitmap.Config[]{config} : f34443h;
            } else {
                configArr = f34442g;
            }
        }
        int length = configArr.length;
        int i14 = 0;
        while (true) {
            if (i14 < length) {
                Bitmap.Config config2 = configArr[i14];
                Integer num = (Integer) d(config2).ceilingKey(Integer.valueOf(iD));
                if (num != null && num.intValue() <= iD * 8) {
                    if (num.intValue() == iD) {
                        if (config2 == null) {
                            if (config != null) {
                            }
                        } else if (!config2.equals(config)) {
                        }
                    }
                    eVar.v(jVar);
                    int iIntValue = num.intValue();
                    h hVarG2 = (h) ((ArrayDeque) eVar.f21090c).poll();
                    if (hVarG2 == null) {
                        hVarG2 = eVar.G();
                    }
                    jVar = (j) hVarG2;
                    jVar.f34437b = iIntValue;
                    jVar.f34438c = config2;
                    break;
                }
                i14++;
            }
            break;
        }
        Bitmap bitmap = (Bitmap) this.f34445b.n(jVar);
        if (bitmap != null) {
            a(Integer.valueOf(jVar.f34437b), bitmap);
            bitmap.reconfigure(i11, i12, config);
        }
        return bitmap;
    }

    public final NavigableMap d(Bitmap.Config config) {
        HashMap map = this.f34446c;
        NavigableMap treeMap = (NavigableMap) map.get(config);
        if (treeMap == null) {
            treeMap = new TreeMap();
            map.put(config, treeMap);
        }
        return treeMap;
    }

    public final void e(Bitmap bitmap) {
        int iC = l.c(bitmap);
        Bitmap.Config config = bitmap.getConfig();
        e eVar = this.f34444a;
        h hVarG = (h) ((ArrayDeque) eVar.f21090c).poll();
        if (hVarG == null) {
            hVarG = eVar.G();
        }
        j jVar = (j) hVarG;
        jVar.f34437b = iC;
        jVar.f34438c = config;
        this.f34445b.w(jVar, bitmap);
        NavigableMap navigableMapD = d(bitmap.getConfig());
        Integer num = (Integer) navigableMapD.get(Integer.valueOf(jVar.f34437b));
        Integer numValueOf = Integer.valueOf(jVar.f34437b);
        int iIntValue = 1;
        if (num != null) {
            iIntValue = 1 + num.intValue();
        }
        navigableMapD.put(numValueOf, Integer.valueOf(iIntValue));
    }

    public final String toString() {
        StringBuilder sbC = z.d.c("SizeConfigStrategy{groupedMap=");
        sbC.append(this.f34445b);
        sbC.append(", sortedSizes=(");
        HashMap map = this.f34446c;
        for (Map.Entry entry : map.entrySet()) {
            sbC.append(entry.getKey());
            sbC.append('[');
            sbC.append(entry.getValue());
            sbC.append("], ");
        }
        if (!map.isEmpty()) {
            sbC.replace(sbC.length() - 2, sbC.length(), "");
        }
        sbC.append(")}");
        return sbC.toString();
    }
}
