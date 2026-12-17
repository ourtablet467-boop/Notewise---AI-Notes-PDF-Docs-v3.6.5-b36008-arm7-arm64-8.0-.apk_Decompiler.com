package c6;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewParent;
import androidx.lifecycle.o;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.gms.internal.mlkit_vision_digital_ink.ba;
import com.google.android.gms.internal.mlkit_vision_digital_ink.gx;
import com.google.android.gms.internal.mlkit_vision_digital_ink.i;
import com.google.android.gms.internal.mlkit_vision_digital_ink.q;
import com.google.android.gms.internal.mlkit_vision_digital_ink.r;
import com.google.android.gms.internal.mlkit_vision_digital_ink.tr;
import com.google.android.gms.internal.mlkit_vision_digital_ink.u5;
import com.google.android.gms.internal.mlkit_vision_digital_ink.ua;
import com.google.android.gms.internal.mlkit_vision_digital_ink.yr;
import com.google.android.gms.internal.mlkit_vision_digital_ink.za;
import com.google.android.gms.internal.mlkit_vision_digital_ink.zzabq;
import com.google.android.gms.internal.mlkit_vision_digital_ink.zzabs;
import com.google.android.gms.internal.mlkit_vision_digital_ink.zzabu;
import com.google.android.gms.internal.mlkit_vision_digital_ink.zzxv;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import qo.f;
import s1.c0;
import s1.w0;
import v00.EMc.BQOEwofRsxA;
import w.h;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements ba {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f4093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f4094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f4095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f4096e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f4097f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f4098g;

    public static ViewPager2 b(RecyclerView recyclerView) {
        ViewParent parent = recyclerView.getParent();
        if (parent instanceof ViewPager2) {
            return (ViewPager2) parent;
        }
        throw new IllegalStateException("Expected ViewPager2 instance. Got: " + parent);
    }

    public gg.e a() {
        return new gg.e((JSONObject) this.f4094c, (Date) this.f4095d, (JSONArray) this.f4096e, (JSONObject) this.f4097f, this.f4093b, (JSONArray) this.f4098g);
    }

    public void c(boolean z5) {
        int currentItem;
        c0 c0Var;
        f fVar = (f) this.f4098g;
        c7.c cVar = fVar.f36851j;
        h hVar = fVar.f36847f;
        w0 w0Var = fVar.f36846e;
        if (w0Var.P() || ((ViewPager2) this.f4097f).getScrollState() != 0 || hVar.h() == 0 || fVar.a() == 0 || (currentItem = ((ViewPager2) this.f4097f).getCurrentItem()) >= fVar.a()) {
            return;
        }
        long j11 = currentItem;
        if ((j11 != this.f4093b || z5) && (c0Var = (c0) hVar.c(j11)) != null && c0Var.C()) {
            this.f4093b = j11;
            w0Var.getClass();
            s1.a aVar = new s1.a(w0Var);
            ArrayList arrayList = new ArrayList();
            int i11 = 0;
            c0 c0Var2 = null;
            for (int i12 = 0; i12 < hVar.h(); i12++) {
                long jE = hVar.e(i12);
                c0 c0Var3 = (c0) hVar.i(i12);
                if (c0Var3.C()) {
                    if (jE != this.f4093b) {
                        aVar.o(c0Var3, o.f1053e);
                        cVar.getClass();
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = ((CopyOnWriteArrayList) cVar.f4150c).iterator();
                        if (it.hasNext()) {
                            throw df.f.f(it);
                        }
                        arrayList.add(arrayList2);
                    } else {
                        c0Var2 = c0Var3;
                    }
                    boolean z11 = jE == this.f4093b;
                    if (c0Var3.F != z11) {
                        c0Var3.F = z11;
                    }
                }
            }
            if (c0Var2 != null) {
                aVar.o(c0Var2, o.f1054f);
                cVar.getClass();
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = ((CopyOnWriteArrayList) cVar.f4150c).iterator();
                if (it2.hasNext()) {
                    throw df.f.f(it2);
                }
                arrayList.add(arrayList3);
            }
            if (aVar.f38546c.isEmpty()) {
                return;
            }
            aVar.g();
            Collections.reverse(arrayList);
            int size = arrayList.size();
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                cVar.getClass();
                c7.c.j((List) obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_digital_ink.ba
    /* JADX INFO: renamed from: zza */
    public za mo0zza() throws zzxv {
        int i11;
        String strW = "";
        String str = (String) this.f4095d;
        Context context = (Context) this.f4094c;
        long j11 = this.f4093b;
        i iVar = (i) this.f4096e;
        tr trVar = (tr) this.f4097f;
        yr yrVar = (yr) this.f4098g;
        try {
            q qVarA = r.a(context);
            qVarA.c(j11, str);
            OutputStream outputStream = (OutputStream) iVar.c(qVarA.a(), new u5(2));
            i11 = 0;
            if (outputStream != null) {
                outputStream.close();
            }
        } catch (zzabq unused) {
            gx.g("%s: Failed to share after download for file %s, file group %s due to LimitExceededException", "AndroidSharingUtil", trVar.C(), yrVar.O());
            strW = k2.a.W("System limit exceeded for file ", trVar.C(), ", group ", yrVar.O());
            i11 = 25;
        } catch (zzabs unused2) {
            gx.g(BQOEwofRsxA.GGKnfFTFc, "AndroidSharingUtil", trVar.C(), yrVar.O());
            strW = k2.a.W("Malformed lease Uri for file ", trVar.C(), ", group ", yrVar.O());
            i11 = 18;
        } catch (zzabu e10) {
            strW = TextUtils.isEmpty(e10.getMessage()) ? "" : e10.getMessage();
            gx.k("%s: Failed to share file %s, file group %s. UnsupportedFileStorageOperation was thrown with message \"%s\"", "AndroidSharingUtil", trVar.C(), yrVar.O(), strW);
            strW = "UnsupportedFileStorageOperation was thrown: ".concat(String.valueOf(strW));
            i11 = 24;
        } catch (IOException unused3) {
            gx.g("%s: Failed to acquire lease for file %s, file group %s", "AndroidSharingUtil", trVar.C(), yrVar.O());
            strW = k2.a.W("Error while acquiring lease for file ", trVar.C(), ", group ", yrVar.O());
            i11 = 20;
        }
        if (i11 == 0) {
            return ua.f8097c;
        }
        throw new zzxv(i11, strW);
    }
}
