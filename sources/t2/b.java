package t2;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import java.util.List;
import java.util.Objects;
import na.qh;
import oa.uc;
import uc.c1;
import uc.c2;
import uc.d1;
import uc.f1;
import uc.h2;
import uc.j1;
import uc.l1;
import uc.w3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d1 f39521e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f39522f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f1 f39523g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final l1 f39524h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f39525a = new SparseArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f39526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f1 f39527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f1 f39528d;

    static {
        int i11 = f1.f41183c;
        d1 d1Var = new d1((Object) 12);
        f39521e = d1Var;
        f39522f = new b(new d1(a.f39516d), d1Var, w3.f41348e);
        f39523g = f1.r(2, 5, 6);
        j1 j1Var = new j1(4);
        j1Var.c(5, 6);
        j1Var.c(17, 6);
        j1Var.c(7, 6);
        j1Var.c(30, 10);
        j1Var.c(18, 6);
        j1Var.c(6, 8);
        j1Var.c(8, 8);
        j1Var.c(14, 8);
        f39524h = j1Var.a(true);
    }

    public b(f1 f1Var, List list, List list2) {
        for (int i11 = 0; i11 < f1Var.size(); i11++) {
            a aVar = (a) f1Var.get(i11);
            this.f39525a.put(aVar.f39517a, aVar);
        }
        int iMax = 0;
        for (int i12 = 0; i12 < this.f39525a.size(); i12++) {
            iMax = Math.max(iMax, ((a) this.f39525a.valueAt(i12)).f39518b);
        }
        this.f39526b = iMax;
        this.f39527c = f1.n(list);
        this.f39528d = f1.n(list2);
    }

    public static f1 a(int i11, int[] iArr) {
        c1 c1VarK = f1.k();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i12 : iArr) {
            c1VarK.d(new a(i12, i11));
        }
        return c1VarK.g();
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0116  */
    /* JADX WARN: Code duplicated, block: B:53:0x0121  */
    public static b b(Context context, Intent intent, k2.g gVar, AudioDeviceInfo audioDeviceInfo, List list) {
        AudioManager audioManagerA = l2.f.a(context);
        if (audioDeviceInfo == null) {
            audioDeviceInfo = Build.VERSION.SDK_INT >= 33 ? e.k.b(audioManagerA, gVar) : null;
        }
        f1 f1VarB = audioDeviceInfo != null ? k0.b(audioDeviceInfo) : f39521e;
        if (Build.VERSION.SDK_INT < 33 || (!n2.d0.J(context) && !context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            for (AudioDeviceInfo audioDeviceInfo2 : audioDeviceInfo == null ? audioManagerA.getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfo}) {
                if (qh.a(audioDeviceInfo2.getType())) {
                    return new b(new d1(a.f39516d), f1VarB, list);
                }
            }
            c2 c2Var = new c2(0);
            c2Var.a(2);
            if (Build.VERSION.SDK_INT < 29 || (!n2.d0.J(context) && !context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
                ContentResolver contentResolver = context.getContentResolver();
                boolean z5 = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
                if (!z5) {
                    String str = Build.MANUFACTURER;
                    if (str.equals("Amazon") || str.equals("Xiaomi")) {
                        if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
                            c2Var.b(f39523g);
                        }
                    }
                } else if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
                    c2Var.b(f39523g);
                }
                if (intent == null || z5 || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
                    return new b(a(10, uc.e(c2Var.f())), f1VarB, list);
                }
                int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
                if (intArrayExtra != null) {
                    c2Var.b(uc.a(intArrayExtra));
                }
                return new b(a(intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10), uc.e(c2Var.f())), f1VarB, list);
            }
            c2Var.b(k2.e.h(gVar));
            return new b(a(10, uc.e(c2Var.f())), f1VarB, list);
        }
        return e.k.a(audioManagerA, gVar, f1VarB, list);
    }

    /* JADX WARN: Code duplicated, block: B:67:0x00e3  */
    public final Pair c(k2.g gVar, k2.t tVar) {
        String str = tVar.f25634o;
        str.getClass();
        int iC = k2.i0.c(str, tVar.k);
        Integer numValueOf = Integer.valueOf(iC);
        l1 l1Var = f39524h;
        if (l1Var.containsKey(numValueOf)) {
            int i11 = 6;
            SparseArray sparseArray = this.f39525a;
            if (iC == 18 && !n2.d0.j(18, sparseArray)) {
                iC = 6;
            } else if ((iC == 8 && !n2.d0.j(8, sparseArray)) || (iC == 30 && !n2.d0.j(30, sparseArray))) {
                iC = 7;
            }
            if (n2.d0.j(iC, sparseArray)) {
                a aVar = (a) sparseArray.get(iC);
                aVar.getClass();
                int iIntValue = aVar.f39518b;
                h2 h2Var = aVar.f39519c;
                int i12 = tVar.G;
                boolean zContains = false;
                if (i12 == -1 || iC == 18) {
                    int i13 = tVar.H;
                    if (i13 == -1) {
                        i13 = 48000;
                    }
                    int i14 = aVar.f39517a;
                    if (h2Var == null) {
                        if (Build.VERSION.SDK_INT >= 29) {
                            iIntValue = k2.e.i(i14, i13, gVar);
                        } else {
                            Object obj = l1Var.get(Integer.valueOf(i14));
                            iIntValue = ((Integer) (obj != null ? obj : 0)).intValue();
                        }
                    }
                    i12 = iIntValue;
                } else if (!tVar.f25634o.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
                    if (h2Var != null) {
                        int iQ = n2.d0.q(i12);
                        if (iQ != 0) {
                            zContains = h2Var.contains(Integer.valueOf(iQ));
                        }
                    } else if (i12 <= iIntValue) {
                        zContains = true;
                    }
                    if (zContains) {
                    }
                } else if (i12 <= 10) {
                }
                int i15 = Build.VERSION.SDK_INT;
                if (i15 > 28) {
                    i11 = i12;
                } else if (i12 == 7) {
                    i11 = 8;
                } else if (i12 != 3 && i12 != 4 && i12 != 5) {
                    i11 = i12;
                }
                if (i15 <= 26 && "fugu".equals(Build.DEVICE) && i11 == 1) {
                    i11 = 2;
                }
                int iQ2 = n2.d0.q(i11);
                if (iQ2 != 0) {
                    return Pair.create(Integer.valueOf(iC), Integer.valueOf(iQ2));
                }
            }
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (!n2.d0.k(this.f39525a, bVar.f39525a) || this.f39526b != bVar.f39526b || !Objects.equals(this.f39527c, bVar.f39527c) || !Objects.equals(this.f39528d, bVar.f39528d)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f39528d) + ((Objects.hashCode(this.f39527c) + ((n2.d0.l(this.f39525a) + (this.f39526b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f39526b + ", audioProfiles=" + this.f39525a + ", speakerLayoutChannelMasks=" + this.f39527c + ", spatializerChannelMasks=" + this.f39528d + "]";
    }
}
