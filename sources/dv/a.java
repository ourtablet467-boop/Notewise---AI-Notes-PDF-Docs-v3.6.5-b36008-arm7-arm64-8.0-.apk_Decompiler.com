package dv;

import com.yygg.note.app.R;
import cy.u6;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f17057l = new a(0.6f, 0.05f, 360.0f, true, 0.8f, 1.0f, 1.0f, 0.1f, 0.75f, 0.05f, R.drawable.creative_brush_tip_detail);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f17058m = new a(0.8f, 0.0f, 0.0f, true, 1.0f, 0.0f, 2.0f, 0.75f, 1.0f, 0.05f, R.drawable.creative_brush_tip_wet);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f17059n = new a(0.5f, 0.2f, 360.0f, false, 0.5f, 1.0f, 2.0f, 0.5f, 0.8f, 0.1f, R.drawable.creative_brush_tip_spill);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f17060o = new a(0.5f, 0.0f, 360.0f, false, 0.9f, 1.0f, 2.0f, 0.25f, 0.75f, 0.1f, R.drawable.creative_brush_tip_stain);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final a f17061p = new a(0.3f, 0.05f, 5.0f, false, 1.0f, 1.0f, 2.0f, 1.0f, 1.0f, 0.0f, R.drawable.creative_brush_tip_bamboo);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f17062q = new a(0.1f, 0.0f, 0.0f, true, 1.0f, 1.0f, 2.0f, 1.0f, 1.0f, 0.0f, R.drawable.creative_brush_tip_scratches);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f17063r = new a(0.5f, 0.1f, 360.0f, false, 1.0f, 0.0f, 2.0f, 1.0f, 1.0f, 0.0f, R.drawable.creative_brush_tip_dots);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final a f17064s = new a(1.0f, 0.2f, 360.0f, false, 1.0f, 0.0f, 2.0f, 1.0f, 1.0f, 0.0f, R.drawable.creative_brush_tip_leaves);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f17065t = new a(1.0f, 0.0f, 360.0f, false, 1.0f, 0.0f, 2.0f, 1.0f, 1.0f, 0.0f, R.drawable.creative_brush_tip_cross);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f17066u = new a(0.2f, 0.0f, 0.0f, false, 1.0f, 0.0f, 2.0f, 0.1f, 0.8f, 0.0f, R.drawable.creative_brush_tip_plastic);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f17067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f17069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f17070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f17071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f17072f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f17073g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f17074h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f17075i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f17076j;
    public final float k;

    public a(float f10, float f11, float f12, boolean z5, float f13, float f14, float f15, float f16, float f17, float f18, int i11) {
        this.f17067a = f10;
        this.f17069c = f11;
        this.f17070d = f12;
        this.f17071e = z5;
        this.f17072f = f13;
        this.f17073g = f14;
        this.f17074h = f15;
        this.f17075i = f16;
        this.f17076j = f17;
        this.k = f18;
        this.f17068b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static a a(u6 u6Var) {
        switch (u6Var) {
            case CREATIVE_BRUSH_TYPE_UNKNOWN:
            case CREATIVE_BRUSH_TYPE_PENCIL:
            case UNRECOGNIZED:
                return f17057l;
            case CREATIVE_BRUSH_TYPE_OIL:
                return f17058m;
            case CREATIVE_BRUSH_TYPE_SPILL:
                return f17059n;
            case CREATIVE_BRUSH_TYPE_WATERCOLOR:
                return f17060o;
            case CREATIVE_BRUSH_TYPE_COMICS:
                return f17061p;
            case CREATIVE_BRUSH_TYPE_SCRATCHES:
                return f17062q;
            case CREATIVE_BRUSH_TYPE_DOTS:
                return f17063r;
            case CREATIVE_BRUSH_TYPE_LEAVES:
                return f17064s;
            case CREATIVE_BRUSH_TYPE_CROSS:
                return f17065t;
            case CREATIVE_BRUSH_TYPE_GLOW:
                return f17066u;
            default:
                throw new IncompatibleClassChangeError();
        }
    }
}
