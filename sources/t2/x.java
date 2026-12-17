package t2;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import androidx.media3.exoplayer.audio.AudioOutputProvider$ConfigurationException;
import com.google.android.gms.internal.mlkit_vision_digital_ink.rx;
import java.math.RoundingMode;
import java.util.List;
import java.util.Objects;
import oa.uc;
import oa.yb;
import uc.d1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class x implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f39701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f0 f39702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b0 f39703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rt.a f39704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f39705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public n2.l f39706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public n2.y f39707g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f39708h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public bf.a0 f39709i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Looper f39710j;
    public Context k;

    public x(w wVar) {
        Context context = wVar.f39696a;
        this.f39701a = context;
        b0 b0Var = wVar.f39697b;
        b0Var.getClass();
        this.f39703c = b0Var;
        this.f39702b = wVar.f39698c;
        this.f39708h = wVar.f39699d;
        this.f39704d = context == null ? null : new rt.a(this, 7);
        this.f39705e = wVar.f39700e;
        this.f39707g = n2.y.f29746a;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final v a(k kVar) throws Exception {
        Context context;
        Context context2;
        try {
            int i11 = kVar.f39638h;
            int i12 = kVar.f39639i;
            if (i12 == -1 || (context2 = this.f39701a) == null || Build.VERSION.SDK_INT < 34) {
                context = null;
            } else {
                Context context3 = this.k;
                if (context3 == null || context3.getDeviceId() != i12) {
                    this.k = context2.createDeviceContext(i12);
                }
                context = this.k;
                i11 = 0;
            }
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(kVar.f39634d ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : kVar.f39637g.a()).setAudioFormat(new AudioFormat.Builder().setSampleRate(kVar.f39632b).setChannelMask(kVar.f39633c).setEncoding(kVar.f39631a).build()).setTransferMode(1).setBufferSizeInBytes(kVar.f39636f).setSessionId(i11);
            int i13 = Build.VERSION.SDK_INT;
            if (i13 >= 29) {
                sessionId.setOffloadedPlayback(kVar.f39635e);
            }
            if (i13 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack audioTrackBuild = sessionId.build();
            if (audioTrackBuild.getState() == 1) {
                return new v(audioTrackBuild, kVar, this.f39704d, this.f39705e, this.f39707g);
            }
            try {
                audioTrackBuild.release();
            } catch (Exception unused) {
            }
            throw new Exception() { // from class: androidx.media3.exoplayer.audio.AudioOutputProvider$InitializationException
            };
        } catch (IllegalArgumentException e10) {
            e = e10;
            throw new Exception(e) { // from class: androidx.media3.exoplayer.audio.AudioOutputProvider$InitializationException
            };
        } catch (UnsupportedOperationException e11) {
            e = e11;
            throw new Exception(e) { // from class: androidx.media3.exoplayer.audio.AudioOutputProvider$InitializationException
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x004a  */
    public final i b(h hVar) {
        e(hVar);
        k2.t tVar = (k2.t) hVar.f39576a;
        k2.g gVar = (k2.g) hVar.f39577b;
        g gVarA = ((m1.b) this.f39703c).a(gVar, tVar);
        g5.h0 h0Var = new g5.h0();
        String str = tVar.f25634o;
        int i11 = tVar.I;
        int i12 = 0;
        if (Objects.equals(str, "audio/raw")) {
            if (i11 == 2) {
                i12 = 2;
            }
        } else if (this.f39708h.c(gVar, tVar) != null) {
            i12 = 2;
        }
        h0Var.f20040d = i12;
        h0Var.f20037a = gVarA.f39572a;
        h0Var.f20038b = gVarA.f39573b;
        h0Var.f20039c = gVarA.f39574c;
        return h0Var.a();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0097  */
    /* JADX WARN: Code duplicated, block: B:23:0x009b  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:55:0x010c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0112  */
    /* JADX WARN: Code duplicated, block: B:59:0x011f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0122  */
    /* JADX WARN: Code duplicated, block: B:62:0x0134  */
    /* JADX WARN: Code duplicated, block: B:66:0x018d  */
    /* JADX WARN: Code duplicated, block: B:67:0x018f  */
    public final k c(h hVar) {
        int iIntValue;
        int iR;
        boolean z5;
        char c8;
        boolean z11;
        int i11;
        int iMax;
        int minBufferSize;
        boolean z12;
        double d11;
        boolean z13;
        int iH;
        int iJ;
        boolean z14;
        int i12;
        int iJ2;
        boolean z15;
        boolean z16;
        boolean z17;
        k2.t tVar = (k2.t) hVar.f39576a;
        boolean z18 = hVar.f39579d;
        k2.g gVar = (k2.g) hVar.f39577b;
        e(hVar);
        String str = tVar.f25634o;
        int i13 = tVar.H;
        int iIntValue2 = tVar.I;
        int i14 = tVar.G;
        if (!Objects.equals(str, "audio/raw")) {
            g gVarA = z18 ? ((m1.b) this.f39703c).a(gVar, tVar) : g.f39571d;
            if (z18 && gVarA.f39572a) {
                str.getClass();
                int iC = k2.i0.c(str, tVar.k);
                int iQ = n2.d0.q(i14);
                boolean z19 = gVarA.f39573b;
                iIntValue2 = iC;
                iIntValue = iQ;
                z5 = z19;
                iR = -1;
                c8 = 1;
                z11 = true;
            } else {
                Pair pairC = this.f39708h.c(gVar, tVar);
                if (pairC == null) {
                    String str2 = "Unable to configure passthrough for: " + tVar;
                    str2.getClass();
                    throw new AudioOutputProvider$ConfigurationException(str2);
                }
                iIntValue2 = ((Integer) pairC.first).intValue();
                iIntValue = ((Integer) pairC.second).intValue();
                iR = -1;
                z5 = false;
                c8 = 2;
            }
            i11 = tVar.f25630j;
            if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr") && i11 == -1) {
                i11 = 768000;
            }
            iMax = hVar.f39583h;
            if (iMax != -1) {
                z13 = true;
            } else {
                minBufferSize = AudioTrack.getMinBufferSize(i13, iIntValue, iIntValue2);
                if (minBufferSize != -2) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                tc.b.q(z12);
                if (iR == -1) {
                    iR = 1;
                }
                if (z11) {
                    d11 = this.f39705e;
                } else {
                    d11 = 1.0d;
                }
                this.f39702b.getClass();
                if (c8 != 0) {
                    d11 = d11;
                    z13 = true;
                    long j11 = i13;
                    long j12 = iR;
                    iH = n2.d0.h(minBufferSize * 4, uc.b(((((long) 250000) * j11) * j12) / 1000000), uc.b(((((long) 750000) * j11) * j12) / 1000000));
                } else if (c8 != 1) {
                    z13 = true;
                    if (c8 == 2) {
                        throw new IllegalArgumentException();
                    }
                    if (iIntValue2 == 5) {
                        i12 = 500000;
                    } else if (iIntValue2 == 8) {
                        i12 = 1000000;
                    } else {
                        i12 = 250000;
                    }
                    if (i11 != -1) {
                        RoundingMode roundingMode = RoundingMode.CEILING;
                        iJ2 = yb.b(i11, 8);
                    } else {
                        iJ2 = j3.a.j(iIntValue2);
                        if (iJ2 != -2147483647) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        tc.b.q(z15);
                    }
                    iH = uc.b((((long) i12) * ((long) iJ2)) / 1000000);
                } else {
                    z13 = true;
                    iJ = j3.a.j(iIntValue2);
                    if (iJ != -2147483647) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    tc.b.q(z14);
                    iH = uc.b((((long) 50000000) * ((long) iJ)) / 1000000);
                }
                iMax = (((Math.max(minBufferSize, (int) (((double) iH) * d11)) + iR) - 1) / iR) * iR;
            }
            j jVar = new j();
            k2.g gVar2 = k2.g.f25520b;
            jVar.f39616i = -1;
            jVar.f39609b = i13;
            jVar.f39610c = iIntValue;
            jVar.f39608a = iIntValue2;
            jVar.f39613f = iMax;
            jVar.f39615h = hVar.f39580e;
            jVar.f39614g = gVar;
            z16 = z13;
            if (c8 == z16) {
                z17 = z16;
            } else {
                z17 = false;
            }
            jVar.f39612e = z17;
            jVar.f39611d = hVar.f39582g;
            jVar.f39617j = z11;
            jVar.k = z5;
            jVar.f39616i = hVar.f39581f;
            return new k(jVar);
        }
        tc.b.e(n2.d0.H(iIntValue2));
        iIntValue = n2.d0.q(i14);
        iR = n2.d0.r(iIntValue2) * i14;
        z5 = false;
        c8 = 0;
        z11 = false;
        i11 = tVar.f25630j;
        if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr")) {
            i11 = 768000;
        }
        iMax = hVar.f39583h;
        if (iMax != -1) {
            z13 = true;
        } else {
            minBufferSize = AudioTrack.getMinBufferSize(i13, iIntValue, iIntValue2);
            if (minBufferSize != -2) {
                z12 = true;
            } else {
                z12 = false;
            }
            tc.b.q(z12);
            if (iR == -1) {
                iR = 1;
            }
            if (z11) {
                d11 = this.f39705e;
            } else {
                d11 = 1.0d;
            }
            this.f39702b.getClass();
            if (c8 != 0) {
                d11 = d11;
                z13 = true;
                long j13 = i13;
                long j14 = iR;
                iH = n2.d0.h(minBufferSize * 4, uc.b(((((long) 250000) * j13) * j14) / 1000000), uc.b(((((long) 750000) * j13) * j14) / 1000000));
            } else if (c8 != 1) {
                z13 = true;
                if (c8 == 2) {
                    throw new IllegalArgumentException();
                }
                if (iIntValue2 == 5) {
                    i12 = 500000;
                } else if (iIntValue2 == 8) {
                    i12 = 1000000;
                } else {
                    i12 = 250000;
                }
                if (i11 != -1) {
                    RoundingMode roundingMode2 = RoundingMode.CEILING;
                    iJ2 = yb.b(i11, 8);
                } else {
                    iJ2 = j3.a.j(iIntValue2);
                    if (iJ2 != -2147483647) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    tc.b.q(z15);
                }
                iH = uc.b((((long) i12) * ((long) iJ2)) / 1000000);
            } else {
                z13 = true;
                iJ = j3.a.j(iIntValue2);
                if (iJ != -2147483647) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                tc.b.q(z14);
                iH = uc.b((((long) 50000000) * ((long) iJ)) / 1000000);
            }
            iMax = (((Math.max(minBufferSize, (int) (((double) iH) * d11)) + iR) - 1) / iR) * iR;
        }
        j jVar2 = new j();
        k2.g gVar3 = k2.g.f25520b;
        jVar2.f39616i = -1;
        jVar2.f39609b = i13;
        jVar2.f39610c = iIntValue;
        jVar2.f39608a = iIntValue2;
        jVar2.f39613f = iMax;
        jVar2.f39615h = hVar.f39580e;
        jVar2.f39614g = gVar;
        z16 = z13;
        if (c8 == z16) {
            z17 = z16;
        } else {
            z17 = false;
        }
        jVar2.f39612e = z17;
        jVar2.f39611d = hVar.f39582g;
        jVar2.f39617j = z11;
        jVar2.k = z5;
        jVar2.f39616i = hVar.f39581f;
        return new k(jVar2);
    }

    public final void d() {
        g3.d dVar;
        n2.l lVar = this.f39706f;
        if (lVar != null) {
            lVar.d();
        }
        bf.a0 a0Var = this.f39709i;
        if (a0Var != null) {
            Context context = (Context) a0Var.f3036b;
            if (!a0Var.f3035a) {
                return;
            }
            a0Var.f3043i = null;
            l2.f.a(context).unregisterAudioDeviceCallback((d) a0Var.f3039e);
            if (Build.VERSION.SDK_INT >= 32 && (dVar = (g3.d) a0Var.f3042h) != null) {
                dVar.e();
                a0Var.f3042h = null;
            }
            context.unregisterReceiver((rx) a0Var.f3040f);
            e eVar = (e) a0Var.f3041g;
            if (eVar != null) {
                eVar.f39538a.unregisterContentObserver(eVar);
            }
            a0Var.f3035a = false;
        }
    }

    public final void e(h hVar) {
        Context context;
        b bVarB;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) hVar.f39578c;
        k2.g gVar = (k2.g) hVar.f39577b;
        f();
        bf.a0 a0Var = this.f39709i;
        if (a0Var == null && (context = this.f39701a) != null) {
            bf.a0 a0Var2 = new bf.a0(context, new s2.c(this, 4), gVar, audioDeviceInfo);
            this.f39709i = a0Var2;
            Handler handler = (Handler) a0Var2.f3038d;
            Context context2 = (Context) a0Var2.f3036b;
            if (a0Var2.f3035a) {
                bVarB = (b) a0Var2.f3043i;
                bVarB.getClass();
            } else {
                a0Var2.f3035a = true;
                e eVar = (e) a0Var2.f3041g;
                int i11 = 0;
                if (eVar != null) {
                    eVar.f39538a.registerContentObserver(eVar.f39539b, false, eVar);
                }
                l2.f.a(context2).registerAudioDeviceCallback((d) a0Var2.f3039e, handler);
                if (Build.VERSION.SDK_INT >= 32 && ((g3.d) a0Var2.f3042h) == null) {
                    a0Var2.f3042h = new g3.d(context2, new c(a0Var2, i11), Boolean.valueOf(n2.d0.J(context2)));
                }
                bVarB = b.b(context2, context2.registerReceiver((rx) a0Var2.f3040f, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), (k2.g) a0Var2.k, (AudioDeviceInfo) a0Var2.f3044j, a0Var2.e());
                a0Var2.f3043i = bVarB;
            }
            this.f39708h = bVarB;
        } else if (a0Var != null) {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals((AudioDeviceInfo) a0Var.f3044j)) {
                a0Var.f3044j = audioDeviceInfo;
                Context context3 = (Context) a0Var.f3036b;
                k2.g gVar2 = (k2.g) a0Var.k;
                List listE = a0Var.e();
                d1 d1Var = b.f39521e;
                a0Var.g(b.b(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), gVar2, audioDeviceInfo, listE));
            }
            bf.a0 a0Var3 = this.f39709i;
            if (!Objects.equals(gVar, (k2.g) a0Var3.k)) {
                a0Var3.k = gVar;
                Context context4 = (Context) a0Var3.f3036b;
                AudioDeviceInfo audioDeviceInfo2 = (AudioDeviceInfo) a0Var3.f3044j;
                List listE2 = a0Var3.e();
                d1 d1Var2 = b.f39521e;
                a0Var3.g(b.b(context4, context4.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), gVar, audioDeviceInfo2, listE2));
            }
        }
        this.f39708h.getClass();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void f() {
        if (this.f39701a == null) {
            return;
        }
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f39710j;
        boolean z5 = looper == null || looper == looperMyLooper;
        String name = "null";
        String name2 = looper == null ? name : looper.getThread().getName();
        if (looperMyLooper != null) {
            name = looperMyLooper.getThread().getName();
        }
        if (!z5) {
            throw new IllegalStateException(tc.b.u("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name2, name));
        }
        this.f39710j = looperMyLooper;
    }
}
