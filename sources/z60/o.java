package z60;

import android.graphics.Color;
import com.onesignal.common.threading.sag.isCTHrQmz;
import java.util.HashMap;
import java.util.StringTokenizer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class o extends d implements p1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final HashMap f47624h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w70.b f47625e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w70.b f47626f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q1 f47627g;

    public o(d dVar, w70.b bVar, w70.b bVar2) {
        this.f47627g = new q1(dVar);
        this.f47625e = bVar;
        this.f47626f = bVar2;
    }

    public static w70.b g(float f10, float f11, float f12, float f13) {
        float f14 = 1.0f - f13;
        return new w70.b((1.0f - f10) * f14, (1.0f - f11) * f14, (1.0f - f12) * f14);
    }

    public static w70.b h(String str) {
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.length() >= 1) {
                if (strTrim.charAt(0) == '#') {
                    return new w70.b(Color.parseColor(strTrim));
                }
                if (strTrim.indexOf(44) != -1 || strTrim.indexOf(59) != -1) {
                    StringTokenizer stringTokenizer = new StringTokenizer(strTrim, ";,");
                    int iCountTokens = stringTokenizer.countTokens();
                    if (iCountTokens == 3) {
                        try {
                            String strTrim2 = stringTokenizer.nextToken().trim();
                            String strTrim3 = stringTokenizer.nextToken().trim();
                            String strTrim4 = stringTokenizer.nextToken().trim();
                            float f10 = Float.parseFloat(strTrim2);
                            float f11 = Float.parseFloat(strTrim3);
                            float f12 = Float.parseFloat(strTrim4);
                            return (f10 == ((float) ((int) f10)) && f11 == ((float) ((int) f11)) && f12 == ((float) ((int) f12)) && strTrim2.indexOf(46) == -1 && strTrim3.indexOf(46) == -1 && strTrim4.indexOf(46) == -1) ? new w70.b((int) Math.min(255.0f, Math.max(0.0f, f10)), (int) Math.min(255.0f, Math.max(0.0f, f11)), (int) Math.min(255.0f, Math.max(0.0f, f12))) : new w70.b(Math.min(1.0f, Math.max(0.0f, f10)), Math.min(1.0f, Math.max(0.0f, f11)), Math.min(1.0f, Math.max(0.0f, f12)));
                        } catch (NumberFormatException unused) {
                            return w70.b.f44095b;
                        }
                    }
                    if (iCountTokens == 4) {
                        try {
                            return g(Math.min(1.0f, Math.max(0.0f, Float.parseFloat(stringTokenizer.nextToken().trim()))), Math.min(1.0f, Math.max(0.0f, Float.parseFloat(stringTokenizer.nextToken().trim()))), Math.min(1.0f, Math.max(0.0f, Float.parseFloat(stringTokenizer.nextToken().trim()))), Math.min(1.0f, Math.max(0.0f, Float.parseFloat(stringTokenizer.nextToken().trim()))));
                        } catch (NumberFormatException unused2) {
                            return w70.b.f44095b;
                        }
                    }
                }
                w70.b bVar = (w70.b) f47624h.get(strTrim.toLowerCase());
                if (bVar != null) {
                    return bVar;
                }
                if (strTrim.indexOf(46) != -1) {
                    try {
                        float fMin = Math.min(1.0f, Math.max(Float.parseFloat(strTrim), 0.0f));
                        return new w70.b(fMin, fMin, fMin);
                    } catch (NumberFormatException unused3) {
                    }
                }
                return new w70.b(Color.parseColor("#".concat(strTrim)));
            }
        }
        return w70.b.f44095b;
    }

    @Override // z60.p1
    public final void a(c3.c cVar) {
        this.f47627g.f47655g = cVar;
    }

    @Override // z60.d
    public final h d(a2 a2Var) {
        a2Var.getClass();
        a2 a2VarA = a2Var.a();
        w70.b bVar = this.f47625e;
        if (bVar != null) {
            a2VarA.f47435a = bVar;
        }
        w70.b bVar2 = this.f47626f;
        if (bVar2 != null) {
            a2VarA.f47436b = bVar2;
        }
        return this.f47627g.d(a2VarA);
    }

    @Override // z60.d
    public final int e() {
        return this.f47627g.e();
    }

    @Override // z60.d
    public final int f() {
        return this.f47627g.f();
    }

    static {
        HashMap map = new HashMap();
        f47624h = map;
        map.put("black", w70.b.f44095b);
        map.put("white", w70.b.f44096c);
        map.put(isCTHrQmz.rtCeacuZoX, w70.b.f44097d);
        map.put("green", w70.b.f44098e);
        map.put("blue", w70.b.f44099f);
        map.put("cyan", w70.b.f44100g);
        map.put("magenta", w70.b.f44101h);
        map.put("yellow", w70.b.f44102i);
        map.put("greenyellow", g(0.15f, 0.0f, 0.69f, 0.0f));
        map.put("goldenrod", g(0.0f, 0.1f, 0.84f, 0.0f));
        map.put("dandelion", g(0.0f, 0.29f, 0.84f, 0.0f));
        map.put("apricot", g(0.0f, 0.32f, 0.52f, 0.0f));
        map.put("peach", g(0.0f, 0.5f, 0.7f, 0.0f));
        map.put("melon", g(0.0f, 0.46f, 0.5f, 0.0f));
        map.put("yelloworange", g(0.0f, 0.42f, 1.0f, 0.0f));
        map.put("orange", g(0.0f, 0.61f, 0.87f, 0.0f));
        map.put("burntorange", g(0.0f, 0.51f, 1.0f, 0.0f));
        map.put("bittersweet", g(0.0f, 0.75f, 1.0f, 0.24f));
        map.put("redorange", g(0.0f, 0.77f, 0.87f, 0.0f));
        map.put("mahogany", g(0.0f, 0.85f, 0.87f, 0.35f));
        map.put("maroon", g(0.0f, 0.87f, 0.68f, 0.32f));
        map.put("brickred", g(0.0f, 0.89f, 0.94f, 0.28f));
        map.put("orangered", g(0.0f, 1.0f, 0.5f, 0.0f));
        map.put("rubinered", g(0.0f, 1.0f, 0.13f, 0.0f));
        map.put("wildstrawberry", g(0.0f, 0.96f, 0.39f, 0.0f));
        map.put("salmon", g(0.0f, 0.53f, 0.38f, 0.0f));
        map.put("carnationpink", g(0.0f, 0.63f, 0.0f, 0.0f));
        map.put("magenta", g(0.0f, 1.0f, 0.0f, 0.0f));
        map.put("violetred", g(0.0f, 0.81f, 0.0f, 0.0f));
        map.put("rhodamine", g(0.0f, 0.82f, 0.0f, 0.0f));
        map.put("mulberry", g(0.34f, 0.9f, 0.0f, 0.02f));
        map.put("redviolet", g(0.07f, 0.9f, 0.0f, 0.34f));
        map.put("fuchsia", g(0.47f, 0.91f, 0.0f, 0.08f));
        map.put("lavender", g(0.0f, 0.48f, 0.0f, 0.0f));
        map.put("thistle", g(0.12f, 0.59f, 0.0f, 0.0f));
        map.put("orchid", g(0.32f, 0.64f, 0.0f, 0.0f));
        map.put("darkorchid", g(0.4f, 0.8f, 0.2f, 0.0f));
        map.put("purple", g(0.45f, 0.86f, 0.0f, 0.0f));
        map.put("plum", g(0.5f, 1.0f, 0.0f, 0.0f));
        map.put("violet", g(0.79f, 0.88f, 0.0f, 0.0f));
        map.put("royalpurple", g(0.75f, 0.9f, 0.0f, 0.0f));
        map.put("blueviolet", g(0.86f, 0.91f, 0.0f, 0.04f));
        map.put("periwinkle", g(0.57f, 0.55f, 0.0f, 0.0f));
        map.put("cadetblue", g(0.62f, 0.57f, 0.23f, 0.0f));
        map.put("cornflowerblue", g(0.65f, 0.13f, 0.0f, 0.0f));
        map.put("midnightblue", g(0.98f, 0.13f, 0.0f, 0.43f));
        map.put("navyblue", g(0.94f, 0.54f, 0.0f, 0.0f));
        map.put("royalblue", g(1.0f, 0.5f, 0.0f, 0.0f));
        map.put("cerulean", g(0.94f, 0.11f, 0.0f, 0.0f));
        map.put("processblue", g(0.96f, 0.0f, 0.0f, 0.0f));
        map.put("skyblue", g(0.62f, 0.0f, 0.12f, 0.0f));
        map.put("turquoise", g(0.85f, 0.0f, 0.2f, 0.0f));
        map.put("tealblue", g(0.86f, 0.0f, 0.34f, 0.02f));
        map.put("aquamarine", g(0.82f, 0.0f, 0.3f, 0.0f));
        map.put("bluegreen", g(0.85f, 0.0f, 0.33f, 0.0f));
        map.put("emerald", g(1.0f, 0.0f, 0.5f, 0.0f));
        map.put("junglegreen", g(0.99f, 0.0f, 0.52f, 0.0f));
        map.put("seagreen", g(0.69f, 0.0f, 0.5f, 0.0f));
        map.put("forestgreen", g(0.91f, 0.0f, 0.88f, 0.12f));
        map.put("pinegreen", g(0.92f, 0.0f, 0.59f, 0.25f));
        map.put("limegreen", g(0.5f, 0.0f, 1.0f, 0.0f));
        map.put("yellowgreen", g(0.44f, 0.0f, 0.74f, 0.0f));
        map.put("springgreen", g(0.26f, 0.0f, 0.76f, 0.0f));
        map.put("olivegreen", g(0.64f, 0.0f, 0.95f, 0.4f));
        map.put("rawsienna", g(0.0f, 0.72f, 1.0f, 0.45f));
        map.put("sepia", g(0.0f, 0.83f, 1.0f, 0.7f));
        map.put("brown", g(0.0f, 0.81f, 1.0f, 0.6f));
        map.put("tan", g(0.14f, 0.42f, 0.56f, 0.0f));
        map.put("gray", g(0.0f, 0.0f, 0.0f, 0.5f));
    }
}
