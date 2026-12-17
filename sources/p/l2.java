package p;

import android.animation.TimeInterpolator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import android.view.animation.Interpolator;
import com.huawei.hms.network.inner.utils.CheckConfigUtils;
import java.util.ArrayList;
import na.jf;
import oa.x9;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l2 extends Property {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33854a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l2(Class cls, String str, int i11) {
        super(cls, str);
        this.f33854a = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.f33854a) {
            case 0:
                return Float.valueOf(((n2) obj).A);
            case 1:
                return Float.valueOf(((View) obj).getLayoutParams().width);
            case 2:
                return Float.valueOf(((View) obj).getLayoutParams().height);
            case 3:
                return Float.valueOf(((View) obj).getPaddingStart());
            case 4:
                return Float.valueOf(((View) obj).getPaddingEnd());
            case 5:
                return null;
            case 6:
                return null;
            case 7:
                return null;
            case 8:
                return null;
            case 9:
                return null;
            case 10:
                return Float.valueOf(w5.f0.f43874a.a((View) obj));
            case 11:
                return ((View) obj).getClipBounds();
            case 12:
                return Float.valueOf(((yb.h) obj).f46085i);
            case 13:
                return Float.valueOf(((yb.h) obj).f46086j);
            case 14:
                return Float.valueOf(((yb.j) obj).f46099i);
            case 15:
                return Float.valueOf(((yb.j) obj).f46100j);
            case 16:
                return Float.valueOf(((yb.n) obj).b());
            case 17:
                return Float.valueOf(((yb.t) obj).f46166i);
            default:
                return Float.valueOf(((yb.v) obj).f46178j);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.f33854a) {
            case 0:
                ((n2) obj).setThumbPosition(((Float) obj2).floatValue());
                break;
            case 1:
                View view = (View) obj;
                view.getLayoutParams().width = ((Float) obj2).intValue();
                view.requestLayout();
                break;
            case 2:
                View view2 = (View) obj;
                view2.getLayoutParams().height = ((Float) obj2).intValue();
                view2.requestLayout();
                break;
            case 3:
                View view3 = (View) obj;
                view3.setPaddingRelative(((Float) obj2).intValue(), view3.getPaddingTop(), view3.getPaddingEnd(), view3.getPaddingBottom());
                break;
            case 4:
                View view4 = (View) obj;
                view4.setPaddingRelative(view4.getPaddingStart(), view4.getPaddingTop(), ((Float) obj2).intValue(), view4.getPaddingBottom());
                break;
            case 5:
                w5.d dVar = (w5.d) obj;
                PointF pointF = (PointF) obj2;
                dVar.getClass();
                dVar.f43862a = Math.round(pointF.x);
                int iRound = Math.round(pointF.y);
                dVar.f43863b = iRound;
                int i11 = dVar.f43867f + 1;
                dVar.f43867f = i11;
                if (i11 == dVar.f43868g) {
                    w5.f0.a(dVar.f43866e, dVar.f43862a, iRound, dVar.f43864c, dVar.f43865d);
                    dVar.f43867f = 0;
                    dVar.f43868g = 0;
                }
                break;
            case 6:
                w5.d dVar2 = (w5.d) obj;
                PointF pointF2 = (PointF) obj2;
                dVar2.getClass();
                dVar2.f43864c = Math.round(pointF2.x);
                int iRound2 = Math.round(pointF2.y);
                dVar2.f43865d = iRound2;
                int i12 = dVar2.f43868g + 1;
                dVar2.f43868g = i12;
                if (dVar2.f43867f == i12) {
                    w5.f0.a(dVar2.f43866e, dVar2.f43862a, dVar2.f43863b, dVar2.f43864c, iRound2);
                    dVar2.f43867f = 0;
                    dVar2.f43868g = 0;
                }
                break;
            case 7:
                View view5 = (View) obj;
                PointF pointF3 = (PointF) obj2;
                w5.f0.a(view5, view5.getLeft(), view5.getTop(), Math.round(pointF3.x), Math.round(pointF3.y));
                break;
            case 8:
                View view6 = (View) obj;
                PointF pointF4 = (PointF) obj2;
                w5.f0.a(view6, Math.round(pointF4.x), Math.round(pointF4.y), view6.getRight(), view6.getBottom());
                break;
            case 9:
                View view7 = (View) obj;
                PointF pointF5 = (PointF) obj2;
                int iRound3 = Math.round(pointF5.x);
                int iRound4 = Math.round(pointF5.y);
                w5.f0.a(view7, iRound3, iRound4, view7.getWidth() + iRound3, view7.getHeight() + iRound4);
                break;
            case 10:
                w5.f0.f43874a.b((View) obj, ((Float) obj2).floatValue());
                break;
            case 11:
                ((View) obj).setClipBounds((Rect) obj2);
                break;
            case 12:
                yb.h hVar = (yb.h) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                hVar.f46085i = fFloatValue;
                int i13 = (int) (fFloatValue * 5400.0f);
                c2.a aVar = hVar.f46082f;
                ArrayList arrayList = (ArrayList) hVar.f5423c;
                yb.o oVar = (yb.o) arrayList.get(0);
                float f10 = hVar.f46085i * 1520.0f;
                oVar.f46132a = (-20.0f) + f10;
                oVar.f46133b = f10;
                for (int i14 = 0; i14 < 4; i14++) {
                    oVar.f46133b = (aVar.getInterpolation(com.google.android.gms.internal.p000firebaseauthapi.n.h(i13, yb.h.f46075l[i14], 667)) * 250.0f) + oVar.f46133b;
                    oVar.f46132a = (aVar.getInterpolation(com.google.android.gms.internal.p000firebaseauthapi.n.h(i13, yb.h.f46076m[i14], 667)) * 250.0f) + oVar.f46132a;
                }
                float f11 = oVar.f46132a;
                float f12 = oVar.f46133b;
                oVar.f46132a = (((f12 - f11) * hVar.f46086j) + f11) / 360.0f;
                oVar.f46133b = f12 / 360.0f;
                for (int i15 = 0; i15 < 4; i15++) {
                    float fH = com.google.android.gms.internal.p000firebaseauthapi.n.h(i13, yb.h.f46077n[i15], 333);
                    if (fH > 0.0f && fH < 1.0f) {
                        int i16 = i15 + hVar.f46084h;
                        int[] iArr = hVar.f46083g.f46053e;
                        int length = i16 % iArr.length;
                        int length2 = (length + 1) % iArr.length;
                        ((yb.o) arrayList.get(0)).f46134c = bb.b.a(aVar.getInterpolation(fH), Integer.valueOf(iArr[length]), Integer.valueOf(iArr[length2])).intValue();
                        break;
                    }
                }
                ((yb.r) hVar.f5422b).invalidateSelf();
                break;
            case 13:
                ((yb.h) obj).f46086j = ((Float) obj2).floatValue();
                break;
            case 14:
                yb.j jVar = (yb.j) obj;
                float fFloatValue2 = ((Float) obj2).floatValue();
                jVar.f46099i = fFloatValue2;
                int i17 = (int) (fFloatValue2 * 6000.0f);
                TimeInterpolator timeInterpolator = jVar.f46096f;
                ArrayList arrayList2 = (ArrayList) jVar.f5423c;
                yb.o oVar2 = (yb.o) arrayList2.get(0);
                float f13 = jVar.f46099i * 1080.0f;
                int[] iArr2 = yb.j.f46090m;
                float interpolation = 0.0f;
                for (int i18 : iArr2) {
                    interpolation += timeInterpolator.getInterpolation(com.google.android.gms.internal.p000firebaseauthapi.n.h(i17, i18, 500)) * 90.0f;
                }
                oVar2.f46138g = f13 + interpolation;
                float interpolation2 = timeInterpolator.getInterpolation(com.google.android.gms.internal.p000firebaseauthapi.n.h(i17, 0, CheckConfigUtils.Constants.MAX_REQUEST_DISCRETE_TIME)) - timeInterpolator.getInterpolation(com.google.android.gms.internal.p000firebaseauthapi.n.h(i17, CheckConfigUtils.Constants.MAX_REQUEST_DISCRETE_TIME, CheckConfigUtils.Constants.MAX_REQUEST_DISCRETE_TIME));
                oVar2.f46132a = 0.0f;
                float[] fArr = yb.j.f46091n;
                float fA = x9.a(fArr[0], fArr[1], interpolation2);
                oVar2.f46133b = fA;
                float f14 = jVar.f46100j;
                if (f14 > 0.0f) {
                    oVar2.f46133b = (1.0f - f14) * fA;
                }
                for (int i19 = 0; i19 < iArr2.length; i19++) {
                    float fH2 = com.google.android.gms.internal.p000firebaseauthapi.n.h(i17, iArr2[i19], 100);
                    if (fH2 >= 0.0f && fH2 <= 1.0f) {
                        int i21 = i19 + jVar.f46098h;
                        int[] iArr3 = jVar.f46097g.f46053e;
                        int length3 = i21 % iArr3.length;
                        int length4 = (length3 + 1) % iArr3.length;
                        ((yb.o) arrayList2.get(0)).f46134c = bb.b.a(timeInterpolator.getInterpolation(fH2), Integer.valueOf(iArr3[length3]), Integer.valueOf(iArr3[length4])).intValue();
                        break;
                    }
                }
                ((yb.r) jVar.f5422b).invalidateSelf();
                break;
            case 15:
                ((yb.j) obj).f46100j = ((Float) obj2).floatValue();
                break;
            case 16:
                yb.n nVar = (yb.n) obj;
                float fFloatValue3 = ((Float) obj2).floatValue();
                if (nVar.f46129j != fFloatValue3) {
                    nVar.f46129j = fFloatValue3;
                    nVar.invalidateSelf();
                }
                break;
            case 17:
                yb.t tVar = (yb.t) obj;
                float fFloatValue4 = ((Float) obj2).floatValue();
                tVar.f46166i = fFloatValue4;
                ArrayList arrayList3 = (ArrayList) tVar.f5423c;
                ((yb.o) arrayList3.get(0)).f46132a = 0.0f;
                float fH3 = com.google.android.gms.internal.p000firebaseauthapi.n.h((int) (fFloatValue4 * 333.0f), 0, 667);
                yb.o oVar3 = (yb.o) arrayList3.get(0);
                yb.o oVar4 = (yb.o) arrayList3.get(1);
                c2.a aVar2 = tVar.f46162e;
                float interpolation3 = aVar2.getInterpolation(fH3);
                oVar4.f46132a = interpolation3;
                oVar3.f46133b = interpolation3;
                yb.o oVar5 = (yb.o) arrayList3.get(1);
                yb.o oVar6 = (yb.o) arrayList3.get(2);
                float interpolation4 = aVar2.getInterpolation(fH3 + 0.49925038f);
                oVar6.f46132a = interpolation4;
                oVar5.f46133b = interpolation4;
                ((yb.o) arrayList3.get(2)).f46133b = 1.0f;
                if (tVar.f46165h && ((yb.o) arrayList3.get(1)).f46133b < 1.0f) {
                    ((yb.o) arrayList3.get(2)).f46134c = ((yb.o) arrayList3.get(1)).f46134c;
                    ((yb.o) arrayList3.get(1)).f46134c = ((yb.o) arrayList3.get(0)).f46134c;
                    ((yb.o) arrayList3.get(0)).f46134c = tVar.f46163f.f46053e[tVar.f46164g];
                    tVar.f46165h = false;
                }
                ((yb.r) tVar.f5422b).invalidateSelf();
                break;
            default:
                yb.v vVar = (yb.v) obj;
                float fFloatValue5 = ((Float) obj2).floatValue();
                vVar.f46178j = fFloatValue5;
                int i22 = (int) (fFloatValue5 * 1800.0f);
                Interpolator[] interpolatorArr = vVar.f46174f;
                ArrayList arrayList4 = (ArrayList) vVar.f5423c;
                for (int i23 = 0; i23 < arrayList4.size(); i23++) {
                    yb.o oVar7 = (yb.o) arrayList4.get(i23);
                    int[] iArr4 = yb.v.f46170m;
                    int i24 = i23 * 2;
                    int i25 = iArr4[i24];
                    int[] iArr5 = yb.v.f46169l;
                    oVar7.f46132a = jf.a(interpolatorArr[i24].getInterpolation(com.google.android.gms.internal.p000firebaseauthapi.n.h(i22, i25, iArr5[i24])), 0.0f, 1.0f);
                    int i26 = i24 + 1;
                    oVar7.f46133b = jf.a(interpolatorArr[i26].getInterpolation(com.google.android.gms.internal.p000firebaseauthapi.n.h(i22, iArr4[i26], iArr5[i26])), 0.0f, 1.0f);
                }
                if (vVar.f46177i) {
                    int size = arrayList4.size();
                    int i27 = 0;
                    while (i27 < size) {
                        Object obj3 = arrayList4.get(i27);
                        i27++;
                        ((yb.o) obj3).f46134c = vVar.f46175g.f46053e[vVar.f46176h];
                    }
                    vVar.f46177i = false;
                }
                ((yb.r) vVar.f5422b).invalidateSelf();
                break;
        }
    }
}
