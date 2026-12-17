package dc;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import b3.g0;
import b3.g1;
import b3.h0;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import k2.t0;
import la.q6;
import r2.c1;
import r2.f0;
import r2.u0;
import r2.v0;
import r2.w0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f16809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f16810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f16811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f16812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f16813e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f16814f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f16815g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f16816h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f16817i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f16818j;
    public Object k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f16819l;

    public q() {
        this.f16810b = new y[4];
        this.f16811c = new Matrix[4];
        this.f16812d = new Matrix[4];
        this.f16813e = new PointF();
        this.f16814f = new Path();
        this.f16815g = new Path();
        this.f16818j = new y();
        this.k = new float[2];
        this.f16819l = new float[2];
        this.f16816h = new Path();
        this.f16817i = new Path();
        this.f16809a = true;
        for (int i11 = 0; i11 < 4; i11++) {
            ((y[]) this.f16810b)[i11] = new y();
            ((Matrix[]) this.f16811c)[i11] = new Matrix();
            ((Matrix[]) this.f16812d)[i11] = new Matrix();
        }
    }

    public t0 a(int i11, ArrayList arrayList, g1 g1Var) {
        ArrayList arrayList2 = (ArrayList) this.f16811c;
        if (!arrayList.isEmpty()) {
            this.k = g1Var;
            for (int i12 = i11; i12 < arrayList.size() + i11; i12++) {
                w0 w0Var = (w0) arrayList.get(i12 - i11);
                if (i12 > 0) {
                    w0 w0Var2 = (w0) arrayList2.get(i12 - 1);
                    w0Var.f37519d = w0Var2.f37516a.f2334o.f2263b.o() + w0Var2.f37519d;
                    w0Var.f37520e = false;
                    w0Var.f37518c.clear();
                } else {
                    w0Var.f37519d = 0;
                    w0Var.f37520e = false;
                    w0Var.f37518c.clear();
                }
                int iO = w0Var.f37516a.f2334o.f2263b.o();
                for (int i13 = i12; i13 < arrayList2.size(); i13++) {
                    ((w0) arrayList2.get(i13)).f37519d += iO;
                }
                arrayList2.add(i12, w0Var);
                ((HashMap) this.f16813e).put(w0Var.f37517b, w0Var);
                if (this.f16809a) {
                    g(w0Var);
                    if (((IdentityHashMap) this.f16812d).isEmpty()) {
                        ((HashSet) this.f16816h).add(w0Var);
                    } else {
                        v0 v0Var = (v0) ((HashMap) this.f16815g).get(w0Var);
                        if (v0Var != null) {
                            v0Var.f37511a.b(v0Var.f37512b);
                        }
                    }
                }
            }
        }
        return c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b(o oVar, float[] fArr, float f10, RectF rectF, c7.d dVar, Path path) {
        char c8;
        int i11;
        f fVar;
        Path path2;
        c7.d dVar2;
        char c11;
        d cVar;
        q6 q6Var;
        c7.d dVar3 = dVar;
        Path path3 = path;
        Matrix[] matrixArr = (Matrix[]) this.f16812d;
        float[] fArr2 = (float[]) this.k;
        y[] yVarArr = (y[]) this.f16810b;
        Matrix[] matrixArr2 = (Matrix[]) this.f16811c;
        path3.rewind();
        Path path4 = (Path) this.f16814f;
        path4.rewind();
        Path path5 = (Path) this.f16815g;
        path5.rewind();
        path5.addRect(rectF, Path.Direction.CW);
        int i12 = 0;
        while (true) {
            c8 = 0;
            int i13 = 1;
            if (i12 >= 4) {
                break;
            }
            PointF pointF = (PointF) this.f16813e;
            if (fArr != null) {
                cVar = new c(fArr[i12]);
                i13 = 1;
            } else if (i12 == 1) {
                cVar = oVar.f16803g;
            } else if (i12 != 2) {
                cVar = i12 != 3 ? oVar.f16802f : oVar.f16801e;
            } else {
                cVar = oVar.f16804h;
            }
            if (i12 == i13) {
                q6Var = oVar.f16799c;
            } else if (i12 != 2) {
                q6Var = i12 != 3 ? oVar.f16798b : oVar.f16797a;
            } else {
                q6Var = oVar.f16800d;
            }
            Matrix[] matrixArr3 = matrixArr;
            y yVar = yVarArr[i12];
            q6Var.getClass();
            q6Var.a(yVar, f10, cVar.a(rectF));
            int i14 = i12 + 1;
            float f11 = (i14 % 4) * 90;
            matrixArr2[i12].reset();
            if (i12 == 1) {
                pointF.set(rectF.right, rectF.bottom);
            } else if (i12 == 2) {
                pointF.set(rectF.left, rectF.bottom);
            } else if (i12 != 3) {
                pointF.set(rectF.right, rectF.top);
            } else {
                pointF.set(rectF.left, rectF.top);
            }
            matrixArr2[i12].setTranslate(pointF.x, pointF.y);
            matrixArr2[i12].preRotate(f11);
            y yVar2 = yVarArr[i12];
            fArr2[0] = yVar2.f16840c;
            fArr2[1] = yVar2.f16841d;
            matrixArr2[i12].mapPoints(fArr2);
            matrixArr3[i12].reset();
            matrixArr3[i12].setTranslate(fArr2[0], fArr2[1]);
            matrixArr3[i12].preRotate(f11);
            i12 = i14;
            matrixArr = matrixArr3;
        }
        Matrix[] matrixArr4 = matrixArr;
        char c12 = 1;
        int i15 = 0;
        for (i11 = 4; i15 < i11; i11 = 4) {
            y yVar3 = yVarArr[i15];
            fArr2[c8] = yVar3.f16838a;
            fArr2[c12] = yVar3.f16839b;
            matrixArr2[i15].mapPoints(fArr2);
            if (i15 == 0) {
                path3.moveTo(fArr2[c8], fArr2[c12]);
            } else {
                path3.lineTo(fArr2[c8], fArr2[c12]);
            }
            yVarArr[i15].b(matrixArr2[i15], path3);
            if (dVar3 != null) {
                y yVar4 = yVarArr[i15];
                Matrix matrix = matrixArr2[i15];
                j jVar = (j) dVar3.f4152c;
                BitSet bitSet = jVar.f16773f;
                yVar4.getClass();
                bitSet.set(i15, (boolean) c8);
                x[] xVarArr = jVar.f16771d;
                yVar4.a(yVar4.f16843f);
                xVarArr[i15] = new r(new ArrayList(yVar4.f16845h), new Matrix(matrix));
            }
            Path path6 = (Path) this.f16816h;
            y yVar5 = (y) this.f16818j;
            int i16 = i15 + 1;
            int i17 = i16 % 4;
            y yVar6 = yVarArr[i15];
            y[] yVarArr2 = yVarArr;
            fArr2[0] = yVar6.f16840c;
            fArr2[1] = yVar6.f16841d;
            matrixArr2[i15].mapPoints(fArr2);
            float[] fArr3 = (float[]) this.f16819l;
            y yVar7 = yVarArr2[i17];
            Matrix[] matrixArr5 = matrixArr2;
            fArr3[0] = yVar7.f16838a;
            fArr3[1] = yVar7.f16839b;
            matrixArr5[i17].mapPoints(fArr3);
            float fMax = Math.max(((float) Math.hypot(fArr2[0] - fArr3[0], fArr2[1] - fArr3[1])) - 0.001f, 0.0f);
            y yVar8 = yVarArr2[i15];
            fArr2[0] = yVar8.f16840c;
            fArr2[1] = yVar8.f16841d;
            matrixArr5[i15].mapPoints(fArr2);
            float fAbs = (i15 == 1 || i15 == 3) ? Math.abs(rectF.centerX() - fArr2[0]) : Math.abs(rectF.centerY() - fArr2[1]);
            yVar5.d(0.0f, 0.0f, 270.0f, 0.0f);
            if (i15 == 1) {
                fVar = oVar.k;
            } else if (i15 != 2) {
                fVar = i15 != 3 ? oVar.f16806j : oVar.f16805i;
            } else {
                fVar = oVar.f16807l;
            }
            fVar.o(fMax, fAbs, f10, yVar5);
            path6.reset();
            yVar5.b(matrixArr4[i15], path6);
            if (this.f16809a && (fVar.n() || f(path6, i15) || f(path6, i17))) {
                path6.op(path6, path5, Path.Op.DIFFERENCE);
                fArr2[0] = yVar5.f16838a;
                c12 = 1;
                fArr2[1] = yVar5.f16839b;
                matrixArr4[i15].mapPoints(fArr2);
                path4.moveTo(fArr2[0], fArr2[1]);
                yVar5.b(matrixArr4[i15], path4);
                path2 = path;
            } else {
                c12 = 1;
                path2 = path;
                yVar5.b(matrixArr4[i15], path2);
            }
            if (dVar != null) {
                Matrix matrix2 = matrixArr4[i15];
                dVar2 = dVar;
                j jVar2 = (j) dVar2.f4152c;
                c11 = 0;
                jVar2.f16773f.set(i15 + 4, false);
                x[] xVarArr2 = jVar2.f16772e;
                yVar5.a(yVar5.f16843f);
                xVarArr2[i15] = new r(new ArrayList(yVar5.f16845h), new Matrix(matrix2));
            } else {
                dVar2 = dVar;
                c11 = 0;
            }
            path3 = path2;
            dVar3 = dVar2;
            i15 = i16;
            c8 = c11;
            yVarArr = yVarArr2;
            matrixArr2 = matrixArr5;
        }
        Path path7 = path3;
        path7.close();
        path4.close();
        if (path4.isEmpty()) {
            return;
        }
        path7.op(path4, Path.Op.UNION);
    }

    public t0 c() {
        ArrayList arrayList = (ArrayList) this.f16811c;
        if (arrayList.isEmpty()) {
            return t0.f25646a;
        }
        int iO = 0;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            w0 w0Var = (w0) arrayList.get(i11);
            w0Var.f37519d = iO;
            iO += w0Var.f37516a.f2334o.f2263b.o();
        }
        return new c1(arrayList, (g1) this.k);
    }

    public void d() {
        Iterator it = ((HashSet) this.f16816h).iterator();
        while (true) {
            while (it.hasNext()) {
                w0 w0Var = (w0) it.next();
                if (w0Var.f37518c.isEmpty()) {
                    v0 v0Var = (v0) ((HashMap) this.f16815g).get(w0Var);
                    if (v0Var != null) {
                        v0Var.f37511a.b(v0Var.f37512b);
                    }
                    it.remove();
                }
            }
            return;
        }
    }

    public void e(w0 w0Var) {
        if (w0Var.f37520e && w0Var.f37518c.isEmpty()) {
            v0 v0Var = (v0) ((HashMap) this.f16815g).remove(w0Var);
            v0Var.getClass();
            u0 u0Var = v0Var.f37513c;
            b3.a aVar = v0Var.f37511a;
            aVar.n(v0Var.f37512b);
            aVar.q(u0Var);
            aVar.p(u0Var);
            ((HashSet) this.f16816h).remove(w0Var);
        }
    }

    public boolean f(Path path, int i11) {
        Path path2 = (Path) this.f16817i;
        path2.reset();
        ((y[]) this.f16810b)[i11].b(((Matrix[]) this.f16811c)[i11], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [b3.c0, r2.p0] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void g(w0 w0Var) {
        b3.w wVar = w0Var.f37516a;
        ?? r11 = new b3.c0() { // from class: r2.p0
            @Override // b3.c0
            public final void a(b3.a aVar, k2.t0 t0Var) {
                n2.a0 a0Var = ((f0) this.f37477a.f16814f).f37326i;
                a0Var.f(2);
                a0Var.g(22);
            }
        };
        u0 u0Var = new u0(this, w0Var);
        ((HashMap) this.f16815g).put(w0Var, new v0(wVar, r11, u0Var));
        String str = n2.d0.f29648a;
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = Looper.getMainLooper();
        }
        Handler handler = new Handler(looperMyLooper, null);
        wVar.getClass();
        h0 h0Var = wVar.f2092c;
        h0Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = h0Var.f2185c;
        g0 g0Var = new g0();
        g0Var.f2174a = handler;
        g0Var.f2175b = u0Var;
        copyOnWriteArrayList.add(g0Var);
        Looper looperMyLooper2 = Looper.myLooper();
        if (looperMyLooper2 == null) {
            looperMyLooper2 = Looper.getMainLooper();
        }
        new Handler(looperMyLooper2, null);
        h0 h0Var2 = wVar.f2093d;
        h0Var2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = h0Var2.f2185c;
        w2.b bVar = new w2.b();
        bVar.f43775a = u0Var;
        copyOnWriteArrayList2.add(bVar);
        wVar.j(r11, (p2.p) this.f16819l, (s2.j) this.f16810b);
    }

    public void h(b3.z zVar) {
        IdentityHashMap identityHashMap = (IdentityHashMap) this.f16812d;
        w0 w0Var = (w0) identityHashMap.remove(zVar);
        w0Var.getClass();
        w0Var.f37516a.m(zVar);
        w0Var.f37518c.remove(((b3.t) zVar).f2288b);
        if (!identityHashMap.isEmpty()) {
            d();
        }
        e(w0Var);
    }

    public void i(int i11, int i12) {
        ArrayList arrayList = (ArrayList) this.f16811c;
        for (int i13 = i12 - 1; i13 >= i11; i13--) {
            w0 w0Var = (w0) arrayList.remove(i13);
            ((HashMap) this.f16813e).remove(w0Var.f37517b);
            int i14 = -w0Var.f37516a.f2334o.f2263b.o();
            for (int i15 = i13; i15 < arrayList.size(); i15++) {
                ((w0) arrayList.get(i15)).f37519d += i14;
            }
            w0Var.f37520e = true;
            if (this.f16809a) {
                e(w0Var);
            }
        }
    }

    public q(f0 f0Var, s2.f fVar, n2.a0 a0Var, s2.j jVar) {
        this.f16810b = jVar;
        this.f16814f = f0Var;
        this.k = new g1();
        this.f16812d = new IdentityHashMap();
        this.f16813e = new HashMap();
        this.f16811c = new ArrayList();
        this.f16817i = fVar;
        this.f16818j = a0Var;
        this.f16815g = new HashMap();
        this.f16816h = new HashSet();
    }
}
