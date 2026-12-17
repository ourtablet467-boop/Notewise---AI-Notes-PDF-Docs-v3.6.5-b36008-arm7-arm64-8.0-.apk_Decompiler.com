package b7;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import ko.n;
import t6.a0;
import t6.t;
import w6.p;
import w6.q;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements v6.e, w6.a, y6.f {
    public float A;
    public BlurMaskFilter B;
    public h C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f2473a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix f2474b = new Matrix();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f2475c = new Matrix();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f2476d = new h(1, 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f2477e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f2478f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h f2479g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h f2480h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f2481i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RectF f2482j;
    public final RectF k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final RectF f2483l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final RectF f2484m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Matrix f2485n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final t f2486o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final d f2487p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final n f2488q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final w6.h f2489r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public a f2490s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public a f2491t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public List f2492u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ArrayList f2493v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final q f2494w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f2495x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f2496y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public h f2497z;

    public a(t tVar, d dVar) {
        boolean z5 = true;
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.f2477e = new h(mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f2478f = new h(mode2);
        h hVar = new h(1, 2);
        this.f2479g = hVar;
        PorterDuff.Mode mode3 = PorterDuff.Mode.CLEAR;
        h hVar2 = new h();
        hVar2.setXfermode(new PorterDuffXfermode(mode3));
        this.f2480h = hVar2;
        this.f2481i = new RectF();
        this.f2482j = new RectF();
        this.k = new RectF();
        this.f2483l = new RectF();
        this.f2484m = new RectF();
        this.f2485n = new Matrix();
        this.f2493v = new ArrayList();
        this.f2495x = true;
        this.A = 0.0f;
        this.f2486o = tVar;
        this.f2487p = dVar;
        List list = dVar.f2505h;
        if (dVar.f2517u == 3) {
            hVar.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            hVar.setXfermode(new PorterDuffXfermode(mode));
        }
        z6.d dVar2 = dVar.f2506i;
        dVar2.getClass();
        q qVar = new q(dVar2);
        this.f2494w = qVar;
        qVar.b(this);
        if (list != null && !list.isEmpty()) {
            n nVar = new n(list);
            this.f2488q = nVar;
            ArrayList arrayList = (ArrayList) nVar.f26606c;
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                ((w6.d) obj).a(this);
            }
            ArrayList arrayList2 = (ArrayList) this.f2488q.f26607d;
            int size2 = arrayList2.size();
            int i12 = 0;
            while (i12 < size2) {
                Object obj2 = arrayList2.get(i12);
                i12++;
                w6.d dVar3 = (w6.d) obj2;
                g(dVar3);
                dVar3.a(this);
            }
        }
        d dVar4 = this.f2487p;
        if (dVar4.f2516t.isEmpty()) {
            if (true != this.f2495x) {
                this.f2495x = true;
                this.f2486o.invalidateSelf();
            }
            return;
        }
        w6.h hVar3 = new w6.h(dVar4.f2516t);
        this.f2489r = hVar3;
        hVar3.f43998b = true;
        hVar3.a(new p(this, 3));
        if (((Float) this.f2489r.e()).floatValue() != 1.0f) {
            z5 = false;
        }
        if (z5 != this.f2495x) {
            this.f2495x = z5;
            this.f2486o.invalidateSelf();
        }
        g(this.f2489r);
    }

    @Override // w6.a
    public final void b() {
        this.f2486o.invalidateSelf();
    }

    @Override // v6.c
    public final void c(List list, List list2) {
    }

    @Override // y6.f
    public void d(gf.h hVar, Object obj) {
        this.f2494w.c(hVar, obj);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x023e  */
    /* JADX WARN: Code duplicated, block: B:105:0x024b  */
    /* JADX WARN: Code duplicated, block: B:109:0x025e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0285  */
    /* JADX WARN: Code duplicated, block: B:113:0x028b  */
    /* JADX WARN: Code duplicated, block: B:115:0x028f  */
    /* JADX WARN: Code duplicated, block: B:117:0x0293  */
    /* JADX WARN: Code duplicated, block: B:118:0x029d  */
    /* JADX WARN: Code duplicated, block: B:120:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:121:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:124:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:128:0x02c2 A[LOOP:2: B:122:0x02a8->B:128:0x02c2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:130:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:132:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:134:0x0307  */
    /* JADX WARN: Code duplicated, block: B:135:0x0332  */
    /* JADX WARN: Code duplicated, block: B:137:0x033a  */
    /* JADX WARN: Code duplicated, block: B:138:0x034a  */
    /* JADX WARN: Code duplicated, block: B:140:0x0350  */
    /* JADX WARN: Code duplicated, block: B:141:0x037c  */
    /* JADX WARN: Code duplicated, block: B:142:0x038c  */
    /* JADX WARN: Code duplicated, block: B:144:0x0396  */
    /* JADX WARN: Code duplicated, block: B:145:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:150:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:160:0x03e8 A[EDGE_INSN: B:160:0x03e8->B:147:0x03e8 BREAK  A[LOOP:1: B:107:0x0250->B:146:0x03e2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x02c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x02ba A[EDGE_INSN: B:168:0x02ba->B:126:0x02ba BREAK  A[LOOP:2: B:122:0x02a8->B:128:0x02c2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x011e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0122  */
    @Override // v6.e
    public final void e(Canvas canvas, Matrix matrix, int i11, f7.a aVar) {
        n nVar;
        Path path;
        float f10;
        int i12;
        RectF rectF;
        h hVar;
        float f11;
        int i13;
        Paint paint;
        int i14;
        List list;
        ArrayList arrayList;
        w6.d dVar;
        w6.d dVar2;
        boolean z5;
        int iE;
        int i15;
        Paint paint2;
        Path path2;
        Path path3;
        int i16;
        Integer num;
        if (this.f2495x) {
            d dVar3 = this.f2487p;
            boolean z11 = dVar3.f2518v;
            int i17 = dVar3.f2521y;
            if (z11) {
                return;
            }
            i();
            Matrix matrix2 = this.f2474b;
            matrix2.reset();
            matrix2.set(matrix);
            for (int size = this.f2492u.size() - 1; size >= 0; size--) {
                matrix2.preConcat(((a) this.f2492u.get(size)).f2494w.e());
            }
            q qVar = this.f2494w;
            w6.d dVar4 = qVar.f44051p;
            int iIntValue = (int) ((((i11 / 255.0f) * ((dVar4 == null || (num = (Integer) dVar4.e()) == null) ? 100 : num.intValue())) / 100.0f) * 255.0f);
            if (this.f2490s == null && !m() && i17 == 1) {
                matrix2.preConcat(qVar.e());
                k(canvas, matrix2, iIntValue, aVar);
                n();
                return;
            }
            RectF rectF2 = this.f2481i;
            f(rectF2, matrix2, false);
            if (this.f2490s != null && dVar3.f2517u != 3) {
                RectF rectF3 = this.f2483l;
                rectF3.set(0.0f, 0.0f, 0.0f, 0.0f);
                this.f2490s.f(rectF3, matrix, true);
                if (!rectF2.intersect(rectF3)) {
                    rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
                }
            }
            matrix2.preConcat(qVar.e());
            RectF rectF4 = this.k;
            rectF4.set(0.0f, 0.0f, 0.0f, 0.0f);
            boolean zM = m();
            n nVar2 = this.f2488q;
            Path path4 = this.f2473a;
            if (zM) {
                int size2 = ((List) nVar2.f26608e).size();
                int i18 = 0;
                while (true) {
                    if (i18 < size2) {
                        a7.f fVar = (a7.f) ((List) nVar2.f26608e).get(i18);
                        Path path5 = (Path) ((w6.d) ((ArrayList) nVar2.f26606c).get(i18)).e();
                        if (path5 == null) {
                            i12 = size2;
                        } else {
                            path4.set(path5);
                            path4.transform(matrix2);
                            int iE2 = z.d.e(fVar.f139a);
                            i12 = size2;
                            if (iE2 != 0) {
                                if (iE2 != 1) {
                                    if (iE2 != 2) {
                                        if (iE2 == 3) {
                                        }
                                        rectF = this.f2484m;
                                        path4.computeBounds(rectF, false);
                                        if (i18 == 0) {
                                            rectF4.set(rectF);
                                        } else {
                                            rectF4.set(Math.min(rectF4.left, rectF.left), Math.min(rectF4.top, rectF.top), Math.max(rectF4.right, rectF.right), Math.max(rectF4.bottom, rectF.bottom));
                                        }
                                        i18++;
                                        size2 = i12;
                                        nVar2 = nVar2;
                                        path4 = path4;
                                    }
                                }
                                nVar = nVar2;
                                path = path4;
                                f10 = 0.0f;
                            }
                            if (fVar.f142d) {
                                nVar = nVar2;
                                path = path4;
                                f10 = 0.0f;
                            }
                            rectF = this.f2484m;
                            path4.computeBounds(rectF, false);
                            if (i18 == 0) {
                                rectF4.set(rectF);
                            } else {
                                rectF4.set(Math.min(rectF4.left, rectF.left), Math.min(rectF4.top, rectF.top), Math.max(rectF4.right, rectF.right), Math.max(rectF4.bottom, rectF.bottom));
                            }
                            i18++;
                            size2 = i12;
                            nVar2 = nVar2;
                            path4 = path4;
                        }
                        i18++;
                        size2 = i12;
                        nVar2 = nVar2;
                        path4 = path4;
                    } else {
                        nVar = nVar2;
                        path = path4;
                        if (rectF2.intersect(rectF4)) {
                            f10 = 0.0f;
                        } else {
                            f10 = 0.0f;
                            rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                    }
                }
            } else {
                nVar = nVar2;
                path = path4;
                f10 = 0.0f;
            }
            float width = canvas.getWidth();
            float height = canvas.getHeight();
            RectF rectF5 = this.f2482j;
            rectF5.set(f10, f10, width, height);
            Matrix matrix3 = this.f2475c;
            canvas.getMatrix(matrix3);
            if (!matrix3.isIdentity()) {
                matrix3.invert(matrix3);
                matrix3.mapRect(rectF5);
            }
            if (!rectF2.intersect(rectF5)) {
                rectF2.set(f10, f10, f10, f10);
            }
            if (rectF2.width() >= 1.0f && rectF2.height() >= 1.0f) {
                h hVar2 = this.f2476d;
                hVar2.setAlpha(255);
                int iE3 = z.d.e(i17);
                if (iE3 == 1) {
                    f11 = 1.0f;
                    i13 = Build.VERSION.SDK_INT >= 29 ? 25 : 14;
                } else if (iE3 != 2) {
                    i13 = 16;
                    f11 = 1.0f;
                    if (iE3 != 3) {
                        if (iE3 == 4) {
                            i13 = 17;
                        } else if (iE3 != 5) {
                            i13 = iE3 != 16 ? 0 : 13;
                        } else {
                            i13 = 18;
                        }
                    }
                } else {
                    f11 = 1.0f;
                    i13 = 15;
                }
                m0.c.a(i13, hVar2);
                Matrix matrix4 = f7.i.f19096a;
                canvas.saveLayer(rectF2, hVar2);
                if (i17 != 2) {
                    j(canvas);
                } else {
                    if (Build.VERSION.SDK_INT < 29) {
                        if (this.C == null) {
                            h hVar3 = new h();
                            this.C = hVar3;
                            hVar3.setColor(-1);
                        }
                        canvas.drawRect(rectF2.left - f11, rectF2.top - f11, rectF2.right + f11, rectF2.bottom + f11, this.C);
                    }
                    k(canvas, matrix2, iIntValue, aVar);
                    if (m()) {
                        paint = this.f2477e;
                        canvas.saveLayer(rectF2, paint);
                        if (Build.VERSION.SDK_INT < 28) {
                            j(canvas);
                        }
                        i14 = 0;
                        while (true) {
                            list = (List) nVar.f26608e;
                            arrayList = (ArrayList) nVar.f26606c;
                            if (i14 < list.size()) {
                                break;
                            }
                            a7.f fVar2 = (a7.f) list.get(i14);
                            dVar = (w6.d) arrayList.get(i14);
                            dVar2 = (w6.d) ((ArrayList) nVar.f26607d).get(i14);
                            int i19 = fVar2.f139a;
                            z5 = fVar2.f142d;
                            iE = z.d.e(i19);
                            i15 = i14;
                            paint2 = this.f2478f;
                            if (iE != 0) {
                                path2 = path;
                                if (z5) {
                                    Matrix matrix5 = f7.i.f19096a;
                                    canvas.saveLayer(rectF2, hVar2);
                                    canvas.drawRect(rectF2, hVar2);
                                    path2.set((Path) dVar.e());
                                    path2.transform(matrix2);
                                    hVar2.setAlpha((int) (((Integer) dVar2.e()).intValue() * 2.55f));
                                    canvas.drawPath(path2, paint2);
                                    canvas.restore();
                                } else {
                                    path2.set((Path) dVar.e());
                                    path2.transform(matrix2);
                                    hVar2.setAlpha((int) (((Integer) dVar2.e()).intValue() * 2.55f));
                                    canvas.drawPath(path2, hVar2);
                                }
                            } else if (iE != 1) {
                                path2 = path;
                                if (i15 == 0) {
                                    hVar2.setColor(-16777216);
                                    hVar2.setAlpha(255);
                                    canvas.drawRect(rectF2, hVar2);
                                }
                                if (z5) {
                                    Matrix matrix6 = f7.i.f19096a;
                                    canvas.saveLayer(rectF2, paint2);
                                    canvas.drawRect(rectF2, hVar2);
                                    paint2.setAlpha((int) (((Integer) dVar2.e()).intValue() * 2.55f));
                                    path2.set((Path) dVar.e());
                                    path2.transform(matrix2);
                                    canvas.drawPath(path2, paint2);
                                    canvas.restore();
                                } else {
                                    path2.set((Path) dVar.e());
                                    path2.transform(matrix2);
                                    canvas.drawPath(path2, paint2);
                                }
                            } else if (iE != 2) {
                                if (z5) {
                                    Matrix matrix7 = f7.i.f19096a;
                                    canvas.saveLayer(rectF2, paint);
                                    canvas.drawRect(rectF2, hVar2);
                                    paint2.setAlpha((int) (((Integer) dVar2.e()).intValue() * 2.55f));
                                    path3 = path;
                                    path3.set((Path) dVar.e());
                                    path3.transform(matrix2);
                                    canvas.drawPath(path3, paint2);
                                    canvas.restore();
                                } else {
                                    path3 = path;
                                    Matrix matrix8 = f7.i.f19096a;
                                    canvas.saveLayer(rectF2, paint);
                                    path3.set((Path) dVar.e());
                                    path3.transform(matrix2);
                                    hVar2.setAlpha((int) (((Integer) dVar2.e()).intValue() * 2.55f));
                                    canvas.drawPath(path3, hVar2);
                                    canvas.restore();
                                }
                                path2 = path3;
                            } else if (iE != 3) {
                                path2 = path;
                            } else {
                                if (arrayList.isEmpty()) {
                                    i16 = 0;
                                    while (true) {
                                        if (i16 < list.size()) {
                                            hVar2.setAlpha(255);
                                            canvas.drawRect(rectF2, hVar2);
                                            break;
                                        } else if (((a7.f) list.get(i16)).f139a != 4) {
                                            break;
                                        } else {
                                            i16++;
                                        }
                                    }
                                }
                                path2 = path;
                            }
                            i14 = i15 + 1;
                            path = path2;
                        }
                        canvas.restore();
                    }
                    if (this.f2490s != null) {
                        canvas.saveLayer(rectF2, this.f2479g);
                        j(canvas);
                        this.f2490s.e(canvas, matrix, i11, null);
                        canvas.restore();
                    }
                    canvas.restore();
                }
                k(canvas, matrix2, iIntValue, aVar);
                if (m()) {
                    paint = this.f2477e;
                    canvas.saveLayer(rectF2, paint);
                    if (Build.VERSION.SDK_INT < 28) {
                        j(canvas);
                    }
                    i14 = 0;
                    while (true) {
                        list = (List) nVar.f26608e;
                        arrayList = (ArrayList) nVar.f26606c;
                        if (i14 < list.size()) {
                            break;
                            break;
                        }
                        a7.f fVar3 = (a7.f) list.get(i14);
                        dVar = (w6.d) arrayList.get(i14);
                        dVar2 = (w6.d) ((ArrayList) nVar.f26607d).get(i14);
                        int i110 = fVar3.f139a;
                        z5 = fVar3.f142d;
                        iE = z.d.e(i110);
                        i15 = i14;
                        paint2 = this.f2478f;
                        if (iE != 0) {
                            path2 = path;
                            if (z5) {
                                Matrix matrix9 = f7.i.f19096a;
                                canvas.saveLayer(rectF2, hVar2);
                                canvas.drawRect(rectF2, hVar2);
                                path2.set((Path) dVar.e());
                                path2.transform(matrix2);
                                hVar2.setAlpha((int) (((Integer) dVar2.e()).intValue() * 2.55f));
                                canvas.drawPath(path2, paint2);
                                canvas.restore();
                            } else {
                                path2.set((Path) dVar.e());
                                path2.transform(matrix2);
                                hVar2.setAlpha((int) (((Integer) dVar2.e()).intValue() * 2.55f));
                                canvas.drawPath(path2, hVar2);
                            }
                        } else if (iE != 1) {
                            path2 = path;
                            if (i15 == 0) {
                                hVar2.setColor(-16777216);
                                hVar2.setAlpha(255);
                                canvas.drawRect(rectF2, hVar2);
                            }
                            if (z5) {
                                Matrix matrix10 = f7.i.f19096a;
                                canvas.saveLayer(rectF2, paint2);
                                canvas.drawRect(rectF2, hVar2);
                                paint2.setAlpha((int) (((Integer) dVar2.e()).intValue() * 2.55f));
                                path2.set((Path) dVar.e());
                                path2.transform(matrix2);
                                canvas.drawPath(path2, paint2);
                                canvas.restore();
                            } else {
                                path2.set((Path) dVar.e());
                                path2.transform(matrix2);
                                canvas.drawPath(path2, paint2);
                            }
                        } else if (iE != 2) {
                            if (z5) {
                                Matrix matrix11 = f7.i.f19096a;
                                canvas.saveLayer(rectF2, paint);
                                canvas.drawRect(rectF2, hVar2);
                                paint2.setAlpha((int) (((Integer) dVar2.e()).intValue() * 2.55f));
                                path3 = path;
                                path3.set((Path) dVar.e());
                                path3.transform(matrix2);
                                canvas.drawPath(path3, paint2);
                                canvas.restore();
                            } else {
                                path3 = path;
                                Matrix matrix12 = f7.i.f19096a;
                                canvas.saveLayer(rectF2, paint);
                                path3.set((Path) dVar.e());
                                path3.transform(matrix2);
                                hVar2.setAlpha((int) (((Integer) dVar2.e()).intValue() * 2.55f));
                                canvas.drawPath(path3, hVar2);
                                canvas.restore();
                            }
                            path2 = path3;
                        } else if (iE != 3) {
                            path2 = path;
                        } else {
                            if (arrayList.isEmpty()) {
                                i16 = 0;
                                while (true) {
                                    if (i16 < list.size()) {
                                        hVar2.setAlpha(255);
                                        canvas.drawRect(rectF2, hVar2);
                                        break;
                                    } else {
                                        if (((a7.f) list.get(i16)).f139a != 4) {
                                            break;
                                            break;
                                        }
                                        i16++;
                                    }
                                }
                            }
                            path2 = path;
                        }
                        i14 = i15 + 1;
                        path = path2;
                    }
                    canvas.restore();
                }
                if (this.f2490s != null) {
                    canvas.saveLayer(rectF2, this.f2479g);
                    j(canvas);
                    this.f2490s.e(canvas, matrix, i11, null);
                    canvas.restore();
                }
                canvas.restore();
            }
            if (this.f2496y && (hVar = this.f2497z) != null) {
                hVar.setStyle(Paint.Style.STROKE);
                this.f2497z.setColor(-251901);
                this.f2497z.setStrokeWidth(4.0f);
                canvas.drawRect(rectF2, this.f2497z);
                this.f2497z.setStyle(Paint.Style.FILL);
                this.f2497z.setColor(1357638635);
                canvas.drawRect(rectF2, this.f2497z);
            }
            n();
        }
    }

    @Override // v6.e
    public void f(RectF rectF, Matrix matrix, boolean z5) {
        this.f2481i.set(0.0f, 0.0f, 0.0f, 0.0f);
        i();
        Matrix matrix2 = this.f2485n;
        matrix2.set(matrix);
        if (z5) {
            List list = this.f2492u;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    matrix2.preConcat(((a) this.f2492u.get(size)).f2494w.e());
                }
            } else {
                a aVar = this.f2491t;
                if (aVar != null) {
                    matrix2.preConcat(aVar.f2494w.e());
                }
            }
        }
        matrix2.preConcat(this.f2494w.e());
    }

    public final void g(w6.d dVar) {
        if (dVar == null) {
            return;
        }
        this.f2493v.add(dVar);
    }

    @Override // y6.f
    public final void h(y6.e eVar, int i11, ArrayList arrayList, y6.e eVar2) {
        a aVar = this.f2490s;
        d dVar = this.f2487p;
        if (aVar != null) {
            String str = aVar.f2487p.f2500c;
            y6.e eVar3 = new y6.e(eVar2);
            eVar3.f45995a.add(str);
            if (eVar.a(i11, this.f2490s.f2487p.f2500c)) {
                a aVar2 = this.f2490s;
                y6.e eVar4 = new y6.e(eVar3);
                eVar4.f45996b = aVar2;
                arrayList.add(eVar4);
            }
            if (eVar.c(i11, this.f2490s.f2487p.f2500c) && eVar.d(i11, dVar.f2500c)) {
                this.f2490s.p(eVar, eVar.b(i11, this.f2490s.f2487p.f2500c) + i11, arrayList, eVar3);
            }
        }
        String str2 = dVar.f2500c;
        String str3 = dVar.f2500c;
        if (eVar.c(i11, str2)) {
            if (!"__container".equals(str3)) {
                y6.e eVar5 = new y6.e(eVar2);
                eVar5.f45995a.add(str3);
                if (eVar.a(i11, str3)) {
                    y6.e eVar6 = new y6.e(eVar5);
                    eVar6.f45996b = this;
                    arrayList.add(eVar6);
                }
                eVar2 = eVar5;
            }
            if (eVar.d(i11, str3)) {
                p(eVar, eVar.b(i11, str3) + i11, arrayList, eVar2);
            }
        }
    }

    public final void i() {
        if (this.f2492u != null) {
            return;
        }
        if (this.f2491t == null) {
            this.f2492u = Collections.EMPTY_LIST;
            return;
        }
        this.f2492u = new ArrayList();
        for (a aVar = this.f2491t; aVar != null; aVar = aVar.f2491t) {
            this.f2492u.add(aVar);
        }
    }

    public final void j(Canvas canvas) {
        RectF rectF = this.f2481i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f2480h);
    }

    public abstract void k(Canvas canvas, Matrix matrix, int i11, f7.a aVar);

    public c7.c l() {
        return this.f2487p.f2519w;
    }

    public final boolean m() {
        n nVar = this.f2488q;
        return (nVar == null || ((ArrayList) nVar.f26606c).isEmpty()) ? false : true;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void n() {
        a0 a0Var = this.f2486o.f40036b.f39987a;
        String str = this.f2487p.f2500c;
        HashMap map = a0Var.f39965c;
        if (a0Var.f39963a) {
            f7.f fVar = (f7.f) map.get(str);
            if (fVar == null) {
                fVar = new f7.f();
                map.put(str, fVar);
            }
            int i11 = fVar.f19069a + 1;
            fVar.f19069a = i11;
            if (i11 == Integer.MAX_VALUE) {
                fVar.f19069a = i11 / 2;
            }
            if (str.equals("__container")) {
                w.f fVar2 = a0Var.f39964b;
                fVar2.getClass();
                w.a aVar = new w.a(fVar2);
                if (aVar.hasNext()) {
                    aVar.next().getClass();
                    throw new ClassCastException();
                }
            }
        }
    }

    public final void o(w6.d dVar) {
        this.f2493v.remove(dVar);
    }

    public void p(y6.e eVar, int i11, ArrayList arrayList, y6.e eVar2) {
    }

    public void q(boolean z5) {
        if (z5 && this.f2497z == null) {
            this.f2497z = new h();
        }
        this.f2496y = z5;
    }

    public void r(float f10) {
        q qVar = this.f2494w;
        w6.d dVar = qVar.f44051p;
        if (dVar != null) {
            dVar.i(f10);
        }
        w6.d dVar2 = qVar.f44057v;
        if (dVar2 != null) {
            dVar2.i(f10);
        }
        w6.d dVar3 = qVar.f44058w;
        if (dVar3 != null) {
            dVar3.i(f10);
        }
        w6.d dVar4 = qVar.f44047l;
        if (dVar4 != null) {
            dVar4.i(f10);
        }
        w6.d dVar5 = qVar.f44048m;
        if (dVar5 != null) {
            dVar5.i(f10);
        }
        w6.d dVar6 = qVar.f44049n;
        if (dVar6 != null) {
            dVar6.i(f10);
        }
        w6.d dVar7 = qVar.f44050o;
        if (dVar7 != null) {
            dVar7.i(f10);
        }
        w6.h hVar = qVar.f44052q;
        if (hVar != null) {
            hVar.i(f10);
        }
        w6.h hVar2 = qVar.f44053r;
        if (hVar2 != null) {
            hVar2.i(f10);
        }
        w6.h hVar3 = qVar.f44054s;
        if (hVar3 != null) {
            hVar3.i(f10);
        }
        w6.h hVar4 = qVar.f44055t;
        if (hVar4 != null) {
            hVar4.i(f10);
        }
        w6.h hVar5 = qVar.f44056u;
        if (hVar5 != null) {
            hVar5.i(f10);
        }
        int i11 = 0;
        n nVar = this.f2488q;
        if (nVar != null) {
            ArrayList arrayList = (ArrayList) nVar.f26606c;
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                ((w6.d) arrayList.get(i12)).i(f10);
            }
        }
        w6.h hVar6 = this.f2489r;
        if (hVar6 != null) {
            hVar6.i(f10);
        }
        a aVar = this.f2490s;
        if (aVar != null) {
            aVar.r(f10);
        }
        while (true) {
            ArrayList arrayList2 = this.f2493v;
            if (i11 >= arrayList2.size()) {
                return;
            }
            ((w6.d) arrayList2.get(i11)).i(f10);
            i11++;
        }
    }
}
