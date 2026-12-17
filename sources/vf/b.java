package vf;

import a9.g;
import aa.d;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import bd.h;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import f3.o;
import io.realm.CompactOnLaunchCallback;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.security.Provider;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import javax.crypto.Mac;
import kotlin.jvm.internal.Intrinsics;
import l60.k;
import l60.z;
import m60.c;
import n2.d0;
import nc.p;
import pa.mg;
import sd.e;
import sd.f;
import ub.t;
import v0.s1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class b implements d, f2.b, h, t, e, he.a, CompactOnLaunchCallback, t40.h, nc.a, mg, q7.a, f, o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static b f43259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ b f43260d = new b(14);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static b f43261e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f43262b;

    public /* synthetic */ b(int i11) {
        this.f43262b = i11;
    }

    public static z g(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        k kVar = c.f28507a;
        Intrinsics.checkNotNullParameter(str, "<this>");
        l60.h hVar = new l60.h();
        hVar.d1(str);
        return c.d(hVar, false);
    }

    @Override // sd.f
    public List a(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (sd.b bVar : componentRegistrar.getComponents()) {
            String str = bVar.f39243a;
            if (str != null) {
                bVar = new sd.b(str, bVar.f39244b, bVar.f39245c, bVar.f39246d, bVar.f39247e, new g(27, str, bVar), bVar.f39249g);
            }
            arrayList.add(bVar);
        }
        return arrayList;
    }

    @Override // f3.o
    public Object b(Uri uri, p2.g gVar) {
        return Long.valueOf(d0.N(new BufferedReader(new InputStreamReader(gVar)).readLine()));
    }

    @Override // ub.t
    public s1 c(View view, s1 s1Var, m8.e eVar) {
        eVar.f28605d = s1Var.a() + eVar.f28605d;
        boolean z5 = true;
        if (view.getLayoutDirection() != 1) {
            z5 = false;
        }
        int iB = s1Var.b();
        int iC = s1Var.c();
        int i11 = eVar.f28602a + (z5 ? iC : iB);
        eVar.f28602a = i11;
        int i12 = eVar.f28604c;
        if (!z5) {
            iB = iC;
        }
        int i13 = i12 + iB;
        eVar.f28604c = i13;
        view.setPaddingRelative(i11, eVar.f28603b, i13, eVar.f28605d);
        return s1Var;
    }

    @Override // q7.a
    public File d(m7.e eVar) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0053  */
    @Override // he.a
    public StackTraceElement[] e(StackTraceElement[] stackTraceElementArr) {
        int i11;
        HashMap map = new HashMap();
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[stackTraceElementArr.length];
        int i12 = 0;
        int i13 = 0;
        int i14 = 1;
        while (i12 < stackTraceElementArr.length) {
            StackTraceElement stackTraceElement = stackTraceElementArr[i12];
            Integer num = (Integer) map.get(stackTraceElement);
            if (num == null) {
                stackTraceElementArr2[i13] = stackTraceElementArr[i12];
                i13++;
                i14 = 1;
                i11 = i12;
                break;
                break;
            }
            int iIntValue = num.intValue();
            int i15 = i12 - iIntValue;
            if (i12 + i15 <= stackTraceElementArr.length) {
                int i16 = 0;
                while (true) {
                    if (i16 >= i15) {
                        int iIntValue2 = i12 - num.intValue();
                        if (i14 < 10) {
                            System.arraycopy(stackTraceElementArr, i12, stackTraceElementArr2, i13, iIntValue2);
                            i13 += iIntValue2;
                            i14++;
                        }
                        i11 = (iIntValue2 - 1) + i12;
                        break;
                    }
                    if (!stackTraceElementArr[iIntValue + i16].equals(stackTraceElementArr[i12 + i16])) {
                        stackTraceElementArr2[i13] = stackTraceElementArr[i12];
                        i13++;
                        i14 = 1;
                        i11 = i12;
                        break;
                        break;
                    }
                    i16++;
                }
            } else {
                stackTraceElementArr2[i13] = stackTraceElementArr[i12];
                i13++;
                i14 = 1;
                i11 = i12;
                break;
            }
            map.put(stackTraceElement, Integer.valueOf(i12));
            i12 = i11 + 1;
        }
        StackTraceElement[] stackTraceElementArr3 = new StackTraceElement[i13];
        System.arraycopy(stackTraceElementArr2, 0, stackTraceElementArr3, 0, i13);
        return i13 < stackTraceElementArr.length ? stackTraceElementArr3 : stackTraceElementArr;
    }

    @Override // sd.e
    public Object f(lo.z zVar) {
        switch (this.f43262b) {
            case 12:
                return new gh.f((fh.a) zVar.a(fh.a.class), (gh.d) zVar.a(gh.d.class));
            default:
                return AnalyticsConnectorRegistrar.lambda$getComponents$0(zVar);
        }
    }

    public boolean h(CharSequence charSequence) {
        return charSequence instanceof t0.d;
    }

    @Override // q7.a
    public void j(m7.e eVar, ko.h hVar) {
    }

    @Override // aa.d
    public aa.c k(Context context, String str, aa.b bVar) {
        int iC;
        aa.c cVar = new aa.c();
        int iE = bVar.e(context, str);
        cVar.f243a = iE;
        int i11 = 1;
        int i12 = 0;
        if (iE != 0) {
            iC = bVar.c(context, str, false);
            cVar.f244b = iC;
        } else {
            iC = bVar.c(context, str, true);
            cVar.f244b = iC;
        }
        int i13 = cVar.f243a;
        if (i13 == 0) {
            if (iC == 0) {
                i11 = 0;
            }
            cVar.f245c = i11;
            return cVar;
        }
        i12 = i13;
        if (i12 >= iC) {
            i11 = -1;
        }
        cVar.f245c = i11;
        return cVar;
    }

    @Override // nc.a
    public nc.c m(float f10, float f11, float f12) {
        return new nc.c(p.e(f11, f12, f10, 255, 0), p.e(f11, f12, f10, 0, 255), false);
    }

    @Override // bd.h
    public Object q(Provider provider) {
        return provider == null ? Mac.getInstance("SHA-512") : Mac.getInstance("SHA-512", provider);
    }

    @Override // io.realm.CompactOnLaunchCallback
    public boolean shouldCompact(long j11, long j12) {
        return j11 > 52428800 && ((double) j12) / ((double) j11) < 0.5d;
    }

    @Override // pa.mg
    public Object zza(Object obj) {
        String str = (String) ((lh.b) obj).f21906a;
        if (str == null) {
            str = "";
        }
        return str;
    }

    public b(Context context, ka.o oVar) {
        this.f43262b = 17;
        ArrayList arrayList = new ArrayList();
        oVar.getClass();
        arrayList.add(new ff.f(context, oVar));
    }

    public b(LinearLayout linearLayout, ShapeableImageView shapeableImageView, TextView textView) {
        this.f43262b = 19;
    }

    public b(String str) {
        this.f43262b = 20;
    }
}
