package ev;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import cy.g7;
import java.util.ArrayList;
import la.x6;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g7 f18493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dv.d f18494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f18495c = new RectF();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f18496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f18497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f18498f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f18499g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f18500h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public uu.b f18501i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f18502j;

    public e(g7 g7Var, float f10, float f11, float f12, uu.b bVar) {
        ArrayList arrayList = new ArrayList();
        this.f18496d = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f18497e = arrayList2;
        this.f18498f = new ArrayList();
        this.f18499g = new ArrayList();
        this.f18500h = new Path();
        this.f18502j = 0.0f;
        this.f18494b = new dv.d(0.0f, x6.a(g7Var.p().x(), g7Var.p().v()));
        this.f18501i = bVar;
        this.f18493a = g7Var;
        arrayList.add(new PointF(f10, f11));
        arrayList2.add(Float.valueOf(f12));
    }
}
