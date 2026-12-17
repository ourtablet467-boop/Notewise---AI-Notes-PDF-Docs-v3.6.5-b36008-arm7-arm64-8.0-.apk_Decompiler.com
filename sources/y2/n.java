package y2;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import com.huawei.hms.feature.dynamic.ModuleCopy;
import com.huawei.hms.network.embedded.p9;
import gt.ZllD.AZrwAcPg;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import k2.i0;
import n2.d0;
import oa.rc;
import uc.c1;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f45875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f45876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f45877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MediaCodecInfo.CodecCapabilities f45878d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f45879e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f45880f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f45881g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f45882h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f45883i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f45884j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f45885l;

    public n(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z5, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        str.getClass();
        this.f45875a = str;
        this.f45876b = str2;
        this.f45877c = str3;
        this.f45878d = codecCapabilities;
        this.f45881g = z5;
        this.f45879e = z13;
        this.f45880f = z14;
        this.f45882h = z15;
        this.f45883i = i0.n(str2);
        this.f45885l = -3.4028235E38f;
        this.f45884j = -1;
        this.k = -1;
    }

    public static boolean a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i11, int i12, double d11) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        Point point = new Point(d0.f(i11, widthAlignment) * widthAlignment, d0.f(i12, heightAlignment) * heightAlignment);
        int i13 = point.x;
        int i14 = point.y;
        if (d11 == -1.0d || d11 < 1.0d) {
            return videoCapabilities.isSizeSupported(i13, i14);
        }
        double dFloor = Math.floor(d11);
        if (!videoCapabilities.areSizeAndRateSupported(i13, i14, dFloor)) {
            return false;
        }
        Range<Double> achievableFrameRatesFor = videoCapabilities.getAchievableFrameRatesFor(i13, i14);
        return achievableFrameRatesFor == null || dFloor <= ((Double) achievableFrameRatesFor.getUpper()).doubleValue();
    }

    public final r2.e b(k2.t tVar, k2.t tVar2) {
        k2.t tVar3;
        k2.t tVar4;
        int i11;
        String str = tVar.f25634o;
        k2.j jVar = tVar.E;
        String str2 = tVar2.f25634o;
        k2.j jVar2 = tVar2.E;
        int i12 = !Objects.equals(str, str2) ? 8 : 0;
        if (this.f45883i) {
            if (tVar.A != tVar2.A) {
                i12 |= 1024;
            }
            boolean z5 = (tVar.f25641v == tVar2.f25641v && tVar.f25642w == tVar2.f25642w) ? false : true;
            if (!this.f45879e && z5) {
                i12 |= 512;
            }
            if ((!k2.j.e(jVar) || !k2.j.e(jVar2)) && !Objects.equals(jVar, jVar2)) {
                i12 |= ModuleCopy.f10510b;
            }
            if (Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.f45875a) && !tVar.b(tVar2)) {
                i12 |= 2;
            }
            int i13 = tVar.f25643x;
            if (i13 != -1 && (i11 = tVar.f25644y) != -1 && i13 == tVar2.f25643x && i11 == tVar2.f25644y && z5) {
                i12 |= 2;
            }
            if (i12 == 0 && Objects.equals(tVar2.f25634o, "video/dolby-vision")) {
                Pair pairB = n2.c.b(tVar);
                Pair pairB2 = n2.c.b(tVar2);
                if (pairB == null || pairB2 == null || !((Integer) pairB.first).equals(pairB2.first)) {
                    i12 |= 2;
                }
            }
            if (i12 == 0) {
                return new r2.e(this.f45875a, tVar, tVar2, tVar.b(tVar2) ? 3 : 2, 0);
            }
            tVar3 = tVar;
            tVar4 = tVar2;
        } else {
            tVar3 = tVar;
            tVar4 = tVar2;
            if (tVar3.G != tVar4.G) {
                i12 |= p9.b.k;
            }
            if (tVar3.H != tVar4.H) {
                i12 |= 8192;
            }
            if (tVar3.I != tVar4.I) {
                i12 |= 16384;
            }
            String str3 = this.f45876b;
            if (i12 == 0 && (str3.equals("audio/mp4a-latm") || str3.equals("audio/ac4"))) {
                Pair pairB3 = n2.c.b(tVar3);
                Pair pairB4 = n2.c.b(tVar4);
                if (pairB3 != null && pairB4 != null) {
                    int iIntValue = ((Integer) pairB3.first).intValue();
                    int iIntValue2 = ((Integer) pairB4.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new r2.e(this.f45875a, tVar3, tVar4, 3, 0);
                    }
                    if (str3.equals("audio/ac4") && pairB3.equals(pairB4)) {
                        return new r2.e(this.f45875a, tVar3, tVar4, 3, 0);
                    }
                }
            }
            if (i12 == 0 && (str3.equals("audio/eac3-joc") || str3.equals("audio/eac3"))) {
                return new r2.e(this.f45875a, tVar3, tVar4, 3, 0);
            }
            if (!tVar3.b(tVar4)) {
                i12 |= 32;
            }
            if ("audio/opus".equals(str3)) {
                i12 |= 2;
            }
            if (i12 == 0) {
                return new r2.e(this.f45875a, tVar3, tVar4, 1, 0);
            }
        }
        return new r2.e(this.f45875a, tVar3, tVar4, 0, i12);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00c2 A[PHI: r2
      0x00c2: PHI (r2v1 android.util.Pair) = (r2v0 android.util.Pair), (r2v0 android.util.Pair), (r2v0 android.util.Pair), (r2v14 android.util.Pair) binds: [B:3:0x000e, B:5:0x0016, B:10:0x002a, B:37:0x00c1] A[DONT_GENERATE, DONT_INLINE]] */
    public final boolean c(Context context, k2.t tVar, boolean z5) {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.AudioCapabilities audioCapabilities;
        Pair pair;
        String strA;
        Pair pairB = n2.c.b(tVar);
        String str = tVar.f25634o;
        String str2 = this.f45877c;
        if (str != null && str.equals("video/mv-hevc")) {
            String strO = i0.o(str2);
            if (strO.equals("video/mv-hevc")) {
                return true;
            }
            if (strO.equals("video/hevc")) {
                HashMap map = s.f45922a;
                List list = tVar.f25637r;
                int i11 = 0;
                loop0: while (true) {
                    if (i11 >= list.size()) {
                        pair = null;
                        strA = null;
                        break;
                    }
                    byte[] bArr = (byte[]) list.get(i11);
                    int length = bArr.length;
                    if (length > 3) {
                        boolean[] zArr = new boolean[3];
                        c1 c1VarK = f1.k();
                        int i12 = 0;
                        while (i12 < bArr.length) {
                            int iC = o2.n.c(bArr, i12, bArr.length, zArr);
                            if (iC != bArr.length) {
                                c1VarK.d(Integer.valueOf(iC));
                            }
                            i12 = iC + 3;
                        }
                        f1 f1VarG = c1VarK.g();
                        for (int i13 = 0; i13 < f1VarG.size(); i13++) {
                            if (((Integer) f1VarG.get(i13)).intValue() + 3 < length) {
                                o2.r rVar = new o2.r(bArr, ((Integer) f1VarG.get(i13)).intValue() + 3, length);
                                aa.c cVarH = o2.n.h(rVar);
                                if (cVarH.f243a == 33 && cVarH.f244b == 0) {
                                    rVar.j(4);
                                    int iE = rVar.e(3);
                                    rVar.i();
                                    pair = null;
                                    o2.h hVarI = o2.n.i(rVar, true, iE, null);
                                    strA = n2.c.a(hVarI.f31354a, hVarI.f31355b, hVarI.f31356c, hVarI.f31357d, hVarI.f31358e, hVarI.f31359f);
                                    break loop0;
                                }
                            }
                        }
                    }
                    i11++;
                }
                if (strA == null) {
                    pairB = pair;
                } else {
                    pairB = n2.c.c(strA, strA.trim().split("\\.", -1), tVar.E);
                }
            }
        }
        if (pairB == null) {
            return true;
        }
        int iIntValue = ((Integer) pairB.first).intValue();
        int iIntValue2 = ((Integer) pairB.second).intValue();
        boolean zEquals = "video/dolby-vision".equals(str);
        String str3 = this.f45876b;
        if (zEquals) {
            str3.getClass();
            switch (str3) {
                case "video/av01":
                case "video/hevc":
                    iIntValue = 2;
                    break;
                case "video/avc":
                    iIntValue = 8;
                    break;
            }
            iIntValue2 = 0;
        }
        if (!this.f45883i && !str3.equals("audio/ac4") && iIntValue != 42) {
            return true;
        }
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f45878d;
        if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
        }
        if (str3.equals("audio/ac4") && codecProfileLevelArr.length == 0) {
            int i14 = ((codecCapabilities == null || (audioCapabilities = codecCapabilities.getAudioCapabilities()) == null) ? 2 : audioCapabilities.getMaxInputChannelCount()) > 18 ? 16 : 8;
            codecProfileLevelArr = context.getPackageManager().hasSystemFeature("android.hardware.type.automotive") ? new MediaCodecInfo.CodecProfileLevel[]{s.b(1026, i14)} : new MediaCodecInfo.CodecProfileLevel[]{s.b(257, i14), s.b(513, i14), s.b(514, i14), s.b(1026, i14), s.b(1028, i14)};
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
            if (codecProfileLevel.profile == iIntValue && (codecProfileLevel.level >= iIntValue2 || !z5)) {
                if (!"video/hevc".equals(str3) || 2 != iIntValue) {
                    return true;
                }
                String str4 = Build.DEVICE;
                if (!"sailfish".equals(str4) && !"marlin".equals(str4)) {
                    return true;
                }
            }
        }
        h("codec.profileLevel, " + tVar.k + ", " + str2);
        return false;
    }

    public final boolean d(k2.t tVar) {
        return (Objects.equals(tVar.f25634o, "audio/flac") && tVar.I == 22 && Build.VERSION.SDK_INT < 34 && this.f45875a.equals("c2.android.flac.decoder")) ? false : true;
    }

    public final boolean e(Context context, k2.t tVar) {
        int i11;
        int i12;
        String str = tVar.f25634o;
        String str2 = this.f45876b;
        if ((!str2.equals(str) && !str2.equals(s.c(tVar))) || !c(context, tVar, true) || !d(tVar)) {
            return false;
        }
        if (this.f45883i) {
            int i13 = tVar.f25641v;
            if (i13 > 0 && (i12 = tVar.f25642w) > 0) {
                return g(i13, i12, tVar.f25645z);
            }
        } else {
            int i14 = tVar.H;
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.f45878d;
            if (i14 != -1) {
                if (codecCapabilities == null) {
                    h("sampleRate.caps");
                    return false;
                }
                MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities == null) {
                    h("sampleRate.aCaps");
                    return false;
                }
                if (!audioCapabilities.isSampleRateSupported(i14)) {
                    h("sampleRate.support, " + i14);
                    return false;
                }
            }
            int i15 = tVar.G;
            if (i15 != -1) {
                if (codecCapabilities == null) {
                    h("channelCount.caps");
                    return false;
                }
                MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities2 == null) {
                    h("channelCount.aCaps");
                    return false;
                }
                int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
                if (maxInputChannelCount <= 1 && maxInputChannelCount <= 0 && !"audio/mpeg".equals(str2) && !"audio/3gpp".equals(str2) && !"audio/amr-wb".equals(str2) && !"audio/mp4a-latm".equals(str2) && !"audio/vorbis".equals(str2) && !"audio/opus".equals(str2) && !"audio/raw".equals(str2) && !"audio/flac".equals(str2) && !"audio/g711-alaw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/gsm".equals(str2)) {
                    if ("audio/ac3".equals(str2)) {
                        i11 = 6;
                    } else {
                        i11 = "audio/eac3".equals(str2) ? 16 : 30;
                    }
                    StringBuilder sbN = a2.b.n(maxInputChannelCount, "AssumedMaxChannelAdjustment: ", this.f45875a, ", [", " to ");
                    sbN.append(i11);
                    sbN.append("]");
                    n2.a.u(sbN.toString());
                    maxInputChannelCount = i11;
                }
                if (maxInputChannelCount < i15) {
                    h("channelCount.support, " + i15);
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean f(k2.t tVar) {
        if (this.f45883i) {
            return this.f45879e;
        }
        Pair pairB = n2.c.b(tVar);
        return pairB != null && ((Integer) pairB.first).intValue() == 42;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0055  */
    public final boolean g(int i11, int i12, double d11) {
        String str;
        Boolean bool;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f45878d;
        if (codecCapabilities == null) {
            h("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            h("sizeAndRate.vCaps");
            return false;
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 29) {
            int iB = (i13 < 29 || ((bool = rc.f32339a) != null && bool.booleanValue())) ? 0 : k2.e.b(videoCapabilities, i11, i12, d11);
            if (iB != 2) {
                if (iB == 1) {
                    StringBuilder sbN = n2.q.n(i11, i12, "sizeAndRate.cover, ", "x", "@");
                    sbN.append(d11);
                    h(sbN.toString());
                    return false;
                }
                if (!a(videoCapabilities, i11, i12, d11)) {
                    if (i11 < i12) {
                        str = this.f45875a;
                        if ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str)) {
                            StringBuilder sbN2 = n2.q.n(i11, i12, "sizeAndRate.rotated, ", "x", "@");
                            sbN2.append(d11);
                            StringBuilder sbY = k2.a.Y("AssumedSupport [", sbN2.toString(), "] [", str, ", ");
                            sbY.append(this.f45876b);
                            sbY.append("] [");
                            sbY.append(d0.f29648a);
                            sbY.append("]");
                            n2.a.f(sbY.toString());
                            return true;
                        }
                        StringBuilder sbN3 = n2.q.n(i11, i12, "sizeAndRate.rotated, ", "x", "@");
                        sbN3.append(d11);
                        StringBuilder sbY2 = k2.a.Y("AssumedSupport [", sbN3.toString(), "] [", str, ", ");
                        sbY2.append(this.f45876b);
                        sbY2.append("] [");
                        sbY2.append(d0.f29648a);
                        sbY2.append("]");
                        n2.a.f(sbY2.toString());
                        return true;
                    }
                    StringBuilder sbN4 = n2.q.n(i11, i12, "sizeAndRate.support, ", "x", "@");
                    sbN4.append(d11);
                    h(sbN4.toString());
                    return false;
                }
            }
        } else if (!a(videoCapabilities, i11, i12, d11)) {
            if (i11 < i12) {
                str = this.f45875a;
                if (("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(Build.DEVICE)) && a(videoCapabilities, i12, i11, d11)) {
                    StringBuilder sbN5 = n2.q.n(i11, i12, "sizeAndRate.rotated, ", "x", "@");
                    sbN5.append(d11);
                    StringBuilder sbY3 = k2.a.Y("AssumedSupport [", sbN5.toString(), "] [", str, ", ");
                    sbY3.append(this.f45876b);
                    sbY3.append("] [");
                    sbY3.append(d0.f29648a);
                    sbY3.append("]");
                    n2.a.f(sbY3.toString());
                    return true;
                }
            }
            StringBuilder sbN6 = n2.q.n(i11, i12, "sizeAndRate.support, ", "x", "@");
            sbN6.append(d11);
            h(sbN6.toString());
            return false;
        }
        return true;
    }

    public final void h(String str) {
        StringBuilder sbO = df.f.o("NoSupport [", str, "] [");
        sbO.append(this.f45875a);
        sbO.append(", ");
        sbO.append(this.f45876b);
        sbO.append("] [");
        sbO.append(d0.f29648a);
        sbO.append("]");
        n2.a.f(sbO.toString());
    }

    public final String toString() {
        return this.f45875a;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0070  */
    public static n i(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z5, boolean z11, boolean z12, boolean z13) {
        boolean z14;
        boolean z15 = codecCapabilities != null && codecCapabilities.isFeatureSupported("adaptive-playback");
        if (codecCapabilities != null) {
            codecCapabilities.isFeatureSupported("tunneled-playback");
        }
        boolean z16 = z13 || (codecCapabilities != null && codecCapabilities.isFeatureSupported("secure-playback"));
        if (Build.VERSION.SDK_INT < 35 || codecCapabilities == null || !codecCapabilities.isFeatureSupported("detached-surface")) {
            z14 = false;
        } else {
            String str4 = Build.MANUFACTURER;
            if (str4.equals("Xiaomi") || str4.equals("OPPO") || str4.equals(AZrwAcPg.pVZt) || str4.equals("motorola") || str4.equals("LENOVO")) {
                z14 = false;
            } else {
                z14 = true;
            }
        }
        return new n(str, str2, str3, codecCapabilities, z5, z11, z12, z15, z16, z14);
    }
}
