package es;

import android.graphics.PointF;
import at.e0;
import bt.d0;
import bt.p;
import java.util.Comparator;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Stream;
import uc.b0;
import uc.f1;
import uc.h2;
import uc.w3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f18266a;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    static {
        int i11 = f1.f41183c;
        w3 w3Var = w3.f41348e;
        if (w3Var == null) {
            throw new NullPointerException("Null playgroundSectionList");
        }
        f18266a = new b(w3Var);
    }

    public Optional a() {
        f1 f1VarB = b();
        return f1VarB.isEmpty() ? Optional.empty() : Optional.of(Integer.valueOf(((c) f1VarB.get(0)).l()));
    }

    public f1 b() {
        f1 f1Var = ((b) this).f18234b;
        if (f1Var.isEmpty()) {
            int i11 = f1.f41183c;
            return w3.f41348e;
        }
        Stream map = f1Var.stream().map(new d0(27));
        int i12 = f1.f41183c;
        Collector collector = b0.f41128a;
        f1 f1Var2 = (f1) map.collect(collector);
        int i13 = 0;
        f1 f1Var3 = (f1) f1Var2.stream().filter(new e0(14)).map(new d0(28)).sorted(Comparator.comparingInt(new e(i13))).collect(collector);
        if (!f1Var3.isEmpty()) {
            return f1Var3;
        }
        return (f1) f1Var2.stream().filter(new f(0, ((Float) f1Var2.stream().map(new d0(29)).max(new p(13)).orElse(Float.valueOf(0.0f))).floatValue())).map(new g(i13)).sorted(Comparator.comparingInt(new e(i13))).collect(collector);
    }

    public String c() {
        f1 f1VarB = b();
        if (f1VarB.isEmpty()) {
            return null;
        }
        return ((c) f1VarB.get(0)).k();
    }

    public abstract Optional d();

    public abstract Optional e();

    public String f() {
        f1 f1VarB = b();
        if (f1VarB.isEmpty()) {
            return null;
        }
        return ((c) s.f.o(1, f1VarB)).k();
    }

    public final PointF g(String str, float f10, float f11) {
        c cVar = (c) i(str).orElse(null);
        if (cVar == null) {
            return null;
        }
        float[] fArr = {f10, f11};
        cVar.p().mapPoints(fArr);
        return new PointF(fArr[0], fArr[1]);
    }

    public abstract h2 h();

    public final Optional i(String str) {
        return ((b) this).f18234b.stream().filter(new ap.d(str, 7)).findAny();
    }

    public final boolean j() {
        f1 f1Var = ((b) this).f18234b;
        return f1Var.stream().allMatch(new e0(15)) && !f1Var.isEmpty();
    }
}
