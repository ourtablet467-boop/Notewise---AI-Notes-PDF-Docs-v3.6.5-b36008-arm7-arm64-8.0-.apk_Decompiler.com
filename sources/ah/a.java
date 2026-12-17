package ah;

import android.graphics.Bitmap;
import android.os.SystemClock;
import cb.c;
import com.google.android.gms.internal.mlkit_vision_digital_ink.ul;
import com.google.android.gms.internal.p000firebaseauthapi.e9;
import com.google.android.gms.tasks.Task;
import ee.d;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import ko.p;
import kotlin.jvm.internal.LongCompanionObject;
import la.a7;
import la.e7;
import la.f7;
import la.ha;
import la.j7;
import la.ka;
import la.ma;
import p9.e0;
import p9.m;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Bitmap f390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f393d;

    public a(Bitmap bitmap) {
        e0.g(bitmap);
        this.f390a = bitmap;
        this.f391b = bitmap.getWidth();
        this.f392c = bitmap.getHeight();
        this.f393d = -1;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0060  */
    /* JADX WARN: Code duplicated, block: B:21:0x007b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:25:0x00de  */
    public static a a(Bitmap bitmap) {
        ka kaVar;
        j7 j7Var;
        Task task;
        long jElapsedRealtime;
        HashMap map;
        a aVar;
        String strA;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        a aVar2 = new a(bitmap);
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        int allocationByteCount = bitmap.getAllocationByteCount();
        synchronized (ma.class) {
            byte b11 = (byte) (((byte) 1) | 2);
            if (b11 != 3) {
                StringBuilder sb2 = new StringBuilder();
                if ((b11 & 1) == 0) {
                    sb2.append(" enableFirelog");
                }
                if ((b11 & 2) == 0) {
                    sb2.append(" firelogEventType");
                }
                throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
            }
            ha haVar = new ha();
            synchronized (ma.class) {
                try {
                    if (ma.f27488a == null) {
                        ma.f27488a = new ul(2);
                    }
                    kaVar = (ka) ma.f27488a.k(haVar);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
            j7Var = j7.INPUT_IMAGE_CONSTRUCTION;
            task = kaVar.f27456e;
            jElapsedRealtime = SystemClock.elapsedRealtime();
            map = kaVar.f27460i;
            if (map.get(j7Var) == null) {
                aVar = aVar2;
            } else {
                aVar = aVar2;
                if (jElapsedRealtime - ((Long) map.get(j7Var)).longValue() <= TimeUnit.SECONDS.toMillis(30L)) {
                    return aVar;
                }
            }
            map.put(j7Var, Long.valueOf(jElapsedRealtime));
            d dVar = new d();
            dVar.f18072d = a7.BITMAP;
            dVar.f18071c = e7.BITMAP;
            dVar.f18073e = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
            dVar.f18075g = Integer.valueOf(height & Integer.MAX_VALUE);
            dVar.f18074f = Integer.valueOf(Integer.MAX_VALUE & width);
            dVar.f18070b = Long.valueOf(LongCompanionObject.MAX_VALUE & jElapsedRealtime3);
            dVar.f18076h = 0;
            f7 f7Var = new f7(dVar);
            p pVar = new p(7);
            pVar.f26616e = f7Var;
            e9 e9Var = new e9(pVar);
            if (task.isSuccessful()) {
                strA = (String) task.getResult();
            } else {
                strA = m.f34526c.a(kaVar.f27458g);
            }
            yg.m.f46384b.execute(new c(kaVar, e9Var, strA));
            return aVar;
        }
        long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
        j7Var = j7.INPUT_IMAGE_CONSTRUCTION;
        task = kaVar.f27456e;
        jElapsedRealtime = SystemClock.elapsedRealtime();
        map = kaVar.f27460i;
        if (map.get(j7Var) == null) {
            aVar = aVar2;
        } else {
            aVar = aVar2;
            if (jElapsedRealtime - ((Long) map.get(j7Var)).longValue() <= TimeUnit.SECONDS.toMillis(30L)) {
                return aVar;
            }
        }
        map.put(j7Var, Long.valueOf(jElapsedRealtime));
        d dVar2 = new d();
        dVar2.f18072d = a7.BITMAP;
        dVar2.f18071c = e7.BITMAP;
        dVar2.f18073e = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        dVar2.f18075g = Integer.valueOf(height & Integer.MAX_VALUE);
        dVar2.f18074f = Integer.valueOf(Integer.MAX_VALUE & width);
        dVar2.f18070b = Long.valueOf(LongCompanionObject.MAX_VALUE & jElapsedRealtime4);
        dVar2.f18076h = 0;
        f7 f7Var2 = new f7(dVar2);
        p pVar2 = new p(7);
        pVar2.f26616e = f7Var2;
        e9 e9Var2 = new e9(pVar2);
        if (task.isSuccessful()) {
            strA = (String) task.getResult();
        } else {
            strA = m.f34526c.a(kaVar.f27458g);
        }
        yg.m.f46384b.execute(new c(kaVar, e9Var2, strA));
        return aVar;
    }
}
