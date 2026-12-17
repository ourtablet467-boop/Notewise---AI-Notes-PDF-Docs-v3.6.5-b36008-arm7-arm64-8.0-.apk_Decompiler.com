package aa;

import android.graphics.Path;
import android.graphics.PathMeasure;
import com.google.android.gms.internal.measurement.f0;
import com.google.android.gms.internal.measurement.ib;
import com.google.android.gms.internal.measurement.ig;
import com.google.android.gms.internal.measurement.wg;
import com.google.android.gms.internal.mlkit_vision_digital_ink.b8;
import com.google.android.gms.internal.mlkit_vision_digital_ink.i1;
import com.google.android.gms.internal.mlkit_vision_digital_ink.or;
import com.google.android.gms.internal.mlkit_vision_digital_ink.p5;
import com.google.android.gms.internal.mlkit_vision_digital_ink.u1;
import com.google.android.gms.internal.p000firebaseauthapi.g3;
import com.google.android.gms.internal.p000firebaseauthapi.j5;
import com.google.android.gms.internal.p000firebaseauthapi.lg;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.Random;
import java.util.TimeZone;
import java.util.WeakHashMap;
import javax.crypto.Cipher;
import ka.u;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i extends ThreadLocal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f263a;

    public /* synthetic */ i(int i11) {
        this.f263a = i11;
    }

    /* JADX WARN: Code duplicated, block: B:93:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:96:0x01b5  */
    /* JADX WARN: Unreachable blocks removed: 8, instructions: 8 */
    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        SecureRandom secureRandom;
        Provider provider = null;
        switch (this.f263a) {
            case 0:
                return 0L;
            case 1:
                return Boolean.FALSE;
            case 2:
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.ENGLISH);
                GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("UTC"));
                gregorianCalendar.setGregorianChange(new Date(Long.MIN_VALUE));
                simpleDateFormat.setCalendar(gregorianCalendar);
                return simpleDateFormat;
            case 3:
                try {
                    return (Cipher) lg.f5383b.f5388a.a("AES/GCM/NoPadding");
                } catch (GeneralSecurityException e10) {
                    throw new IllegalStateException(e10);
                }
            case 4:
                try {
                    Cipher cipher = (Cipher) lg.f5383b.f5388a.a("AES/GCM-SIV/NoPadding");
                    if (j5.a(cipher)) {
                        return cipher;
                    }
                    return null;
                } catch (GeneralSecurityException e11) {
                    throw new IllegalStateException(e11);
                }
            case 5:
                Provider providerT = g3.t();
                if (providerT == null) {
                    provider = (Provider) Class.forName("org.conscrypt.Conscrypt").getMethod("newProvider", null).invoke(null, null);
                    if (provider != null) {
                        secureRandom = SecureRandom.getInstance("SHA1PRNG", provider);
                    } else {
                        secureRandom = new SecureRandom();
                    }
                    break;
                } else {
                    try {
                        secureRandom = SecureRandom.getInstance("SHA1PRNG", providerT);
                    } catch (GeneralSecurityException unused) {
                        try {
                            provider = (Provider) Class.forName("org.conscrypt.Conscrypt").getMethod("newProvider", null).invoke(null, null);
                        } catch (Throwable unused2) {
                        }
                        if (provider != null) {
                            try {
                                secureRandom = SecureRandom.getInstance("SHA1PRNG", provider);
                            } catch (GeneralSecurityException unused3) {
                                secureRandom = new SecureRandom();
                            }
                        } else {
                            secureRandom = new SecureRandom();
                        }
                    }
                    break;
                }
                secureRandom.nextLong();
                return secureRandom;
            case 6:
                try {
                    return (Cipher) lg.f5383b.f5388a.a("AES/ECB/NoPadding");
                } catch (GeneralSecurityException e12) {
                    throw new IllegalStateException(e12);
                }
            case 7:
                try {
                    return (Cipher) lg.f5383b.f5388a.a("AES/CTR/NoPadding");
                } catch (GeneralSecurityException e13) {
                    throw new IllegalStateException(e13);
                }
            case 8:
                try {
                    return (Cipher) lg.f5383b.f5388a.a("AES/CTR/NOPADDING");
                } catch (GeneralSecurityException e14) {
                    throw new IllegalStateException(e14);
                }
            case 9:
                try {
                    return (Cipher) lg.f5383b.f5388a.a("AES/CTR/NoPadding");
                } catch (GeneralSecurityException e15) {
                    throw new IllegalStateException(e15);
                }
            case 10:
                f0 f0Var = new f0();
                f0Var.f6060b = 0;
                return f0Var;
            case 11:
                ib.e(Thread.currentThread());
                wg wgVar = new wg();
                wgVar.f6766a = false;
                wgVar.f6767b = null;
                Thread threadCurrentThread = Thread.currentThread();
                WeakHashMap weakHashMap = ig.f6238c;
                synchronized (weakHashMap) {
                    weakHashMap.put(threadCurrentThread, wgVar);
                    break;
                }
                return wgVar;
            case 12:
                return new Random();
            case 13:
                p5.j(Thread.currentThread());
                u1 u1Var = new u1();
                u1Var.f8078a = false;
                u1Var.f8079b = null;
                Thread threadCurrentThread2 = Thread.currentThread();
                WeakHashMap weakHashMap2 = i1.f7369c;
                synchronized (weakHashMap2) {
                    weakHashMap2.put(threadCurrentThread2, u1Var);
                    break;
                }
                return u1Var;
            case 14:
                SecureRandom secureRandom2 = new SecureRandom();
                secureRandom2.nextLong();
                return secureRandom2;
            case 15:
                return new Random();
            case 16:
                b8 b8Var = new b8();
                b8Var.f6958b = 0;
                return b8Var;
            case 17:
                SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                simpleDateFormat2.setLenient(false);
                simpleDateFormat2.setTimeZone(or.f7768d);
                return simpleDateFormat2;
            case 18:
                return new Random();
            case 19:
                return new PathMeasure();
            case 20:
                return new Path();
            case 21:
                return new Path();
            case 22:
                return new float[4];
            case 23:
                return new io.realm.d();
            case 24:
                return new u(18);
            case 25:
                return new u(18);
            case 26:
                return new u(18);
            default:
                return new m10.c();
        }
    }
}
