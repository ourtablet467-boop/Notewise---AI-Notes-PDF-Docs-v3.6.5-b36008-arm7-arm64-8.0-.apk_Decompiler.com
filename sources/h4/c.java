package h4;

import com.huawei.hms.network.ai.o0;
import com.huawei.hms.network.embedded.a1;
import com.huawei.hms.network.embedded.q1;
import com.huawei.hms.network.embedded.ra;
import com.revenuecat.purchases.common.networking.RCHTTPStatusCodes;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import n2.r;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends i {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f21735i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f21736j;
    public final int k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public List f21740o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public List f21741p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f21742q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f21743r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f21744s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f21745t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public byte f21746u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public byte f21747v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f21749x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f21750y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f21733z = {11, 1, 3, 12, 14, 5, 7, 9};
    public static final int[] A = {0, 4, 8, 12, 16, 20, 24, 28};
    public static final int[] B = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
    public static final int[] C = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, a1.f11732q, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};
    public static final int[] D = {174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};
    public static final int[] E = {193, RCHTTPStatusCodes.CREATED, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, q1.f13317j, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};
    public static final int[] F = {195, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, ra.f13630r, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};
    public static final boolean[] G = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final r f21734h = new r();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f21738m = new ArrayList();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public b f21739n = new b(0, 4);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f21748w = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f21737l = 16000000;

    public c(String str, int i11) {
        this.f21735i = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i11 == 1) {
            this.k = 0;
            this.f21736j = 0;
        } else if (i11 == 2) {
            this.k = 1;
            this.f21736j = 0;
        } else if (i11 == 3) {
            this.k = 0;
            this.f21736j = 1;
        } else if (i11 != 4) {
            n2.a.u("Invalid channel. Defaulting to CC1.");
            this.k = 0;
            this.f21736j = 0;
        } else {
            this.k = 1;
            this.f21736j = 1;
        }
        l(0);
        k();
        this.f21749x = true;
        this.f21750y = -9223372036854775807L;
    }

    @Override // h4.i
    public final f9.c f() {
        List list = this.f21740o;
        this.f21741p = list;
        list.getClass();
        return new f9.c(list);
    }

    @Override // h4.i, q2.c
    public final void flush() {
        super.flush();
        this.f21740o = null;
        this.f21741p = null;
        l(0);
        this.f21743r = 4;
        this.f21739n.f21732h = 4;
        k();
        this.f21744s = false;
        this.f21745t = false;
        this.f21746u = (byte) 0;
        this.f21747v = (byte) 0;
        this.f21748w = 0;
        this.f21749x = true;
        this.f21750y = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:123:0x01bf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x01cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:131:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:133:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:134:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:137:0x01e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:140:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:141:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:142:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:143:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:148:0x022a A[LOOP:1: B:146:0x0224->B:148:0x022a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:149:0x022e  */
    /* JADX WARN: Code duplicated, block: B:151:0x0234 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:152:0x0236  */
    /* JADX WARN: Code duplicated, block: B:153:0x023b  */
    /* JADX WARN: Code duplicated, block: B:154:0x0242  */
    /* JADX WARN: Code duplicated, block: B:155:0x024d  */
    /* JADX WARN: Code duplicated, block: B:156:0x0258  */
    /* JADX WARN: Code duplicated, block: B:157:0x0263  */
    /* JADX WARN: Code duplicated, block: B:158:0x0268  */
    /* JADX WARN: Code duplicated, block: B:159:0x026d  */
    /* JADX WARN: Code duplicated, block: B:161:0x027e  */
    /* JADX WARN: Code duplicated, block: B:179:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x00cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x0015 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x0015 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x0015 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x005f  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b6 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:64:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:83:0x0117 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0119  */
    /* JADX WARN: Code duplicated, block: B:91:0x0141  */
    /* JADX WARN: Code duplicated, block: B:93:0x0145  */
    @Override // h4.i
    public final void g(h hVar) {
        boolean z5;
        int i11;
        int[] iArr;
        int i12;
        int i13;
        int i14;
        ArrayList arrayList;
        int iMin;
        ByteBuffer byteBuffer = hVar.f36107f;
        byteBuffer.getClass();
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        r rVar = this.f21734h;
        rVar.K(iLimit, bArrArray);
        boolean z11 = false;
        while (true) {
            int iA = rVar.a();
            int i15 = this.f21735i;
            if (iA < i15) {
                break;
            }
            int iZ = i15 == 2 ? -4 : rVar.z();
            int iZ2 = rVar.z();
            int iZ3 = rVar.z();
            if ((iZ & 2) == 0 && (iZ & 1) == this.f21736j) {
                byte b11 = (byte) (iZ2 & 127);
                byte b12 = (byte) (iZ3 & 127);
                if (b11 != 0 || b12 != 0) {
                    boolean z12 = this.f21744s;
                    if ((iZ & 4) == 4) {
                        boolean[] zArr = G;
                        if (zArr[iZ2] && zArr[iZ3]) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                    } else {
                        z5 = false;
                    }
                    this.f21744s = z5;
                    if (!z5 || (b11 & 240) != 16) {
                        this.f21745t = false;
                        if (!z5) {
                            if (1 > b11 && b11 <= 15) {
                                this.f21749x = false;
                            } else if ((b11 & 246) == 20) {
                                if (b12 == 32 && b12 != 47) {
                                    switch (b12) {
                                        default:
                                            switch (b12) {
                                                case WIRE_AI_ERROR_SESSION_NOT_FOUND_VALUE:
                                                case 43:
                                                    this.f21749x = false;
                                                    break;
                                            }
                                        case 37:
                                        case 38:
                                        case 39:
                                            this.f21749x = true;
                                            break;
                                    }
                                } else {
                                    this.f21749x = true;
                                }
                            }
                            if (this.f21749x) {
                                i11 = b11 & MessagePack.Code.NEGFIXINT_PREFIX;
                                if (i11 == 0) {
                                    this.f21748w = (b11 >> 3) & 1;
                                }
                                if (this.f21748w != this.k) {
                                    if (i11 == 0) {
                                        i12 = b11 & 247;
                                        if (i12 == 17 || (b12 & 240) != 48) {
                                            i13 = b11 & 246;
                                            if (i13 != 18 && (b12 & MessagePack.Code.NEGFIXINT_PREFIX) == 32) {
                                                this.f21739n.b();
                                                this.f21739n.a((char) ((b11 & 1) == 0 ? E[b12 & 31] : F[b12 & 31]));
                                            } else if (i12 != 17 && (b12 & 240) == 32) {
                                                this.f21739n.a(' ');
                                                boolean z13 = (b12 & 1) == 1;
                                                b bVar = this.f21739n;
                                                bVar.f21725a.add(new a((b12 >> 1) & 7, z13, bVar.f21727c.length()));
                                            } else if ((b11 & 240) != 16 && (b12 & MessagePack.Code.NIL) == 64) {
                                                int i16 = f21733z[b11 & 7];
                                                if ((b12 & 32) != 0) {
                                                    i16++;
                                                }
                                                b bVar2 = this.f21739n;
                                                if (i16 != bVar2.f21728d) {
                                                    if (this.f21742q != 1 && !bVar2.e()) {
                                                        b bVar3 = new b(this.f21742q, this.f21743r);
                                                        this.f21739n = bVar3;
                                                        this.f21738m.add(bVar3);
                                                    }
                                                    this.f21739n.f21728d = i16;
                                                }
                                                boolean z14 = (b12 & 16) == 16;
                                                boolean z15 = (b12 & 1) == 1;
                                                int i17 = (b12 >> 1) & 7;
                                                b bVar4 = this.f21739n;
                                                bVar4.f21725a.add(new a(z14 ? 8 : i17, z15, bVar4.f21727c.length()));
                                                if (z14) {
                                                    this.f21739n.f21729e = A[i17];
                                                }
                                            } else if (i12 != 23 && b12 >= 33 && b12 <= 35) {
                                                this.f21739n.f21730f = b12 + MessagePack.Code.NEGFIXINT_PREFIX;
                                            } else if (i13 == 20 && (b12 & 240) == 32) {
                                                if (b12 == 32) {
                                                    l(2);
                                                } else if (b12 != 41) {
                                                    switch (b12) {
                                                        case 37:
                                                            l(1);
                                                            this.f21743r = 2;
                                                            this.f21739n.f21732h = 2;
                                                            break;
                                                        case 38:
                                                            l(1);
                                                            this.f21743r = 3;
                                                            this.f21739n.f21732h = 3;
                                                            break;
                                                        case 39:
                                                            l(1);
                                                            this.f21743r = 4;
                                                            this.f21739n.f21732h = 4;
                                                            break;
                                                        default:
                                                            i14 = this.f21742q;
                                                            if (i14 != 0) {
                                                                if (b12 != 33) {
                                                                    switch (b12) {
                                                                        case o0.f11476g /* 44 */:
                                                                            this.f21740o = Collections.EMPTY_LIST;
                                                                            if (i14 != 1 || i14 == 3) {
                                                                                k();
                                                                            }
                                                                            break;
                                                                        case 45:
                                                                            if (i14 == 1 && !this.f21739n.e()) {
                                                                                b bVar5 = this.f21739n;
                                                                                arrayList = bVar5.f21726b;
                                                                                arrayList.add(bVar5.d());
                                                                                bVar5.f21727c.setLength(0);
                                                                                bVar5.f21725a.clear();
                                                                                iMin = Math.min(bVar5.f21732h, bVar5.f21728d);
                                                                                while (arrayList.size() >= iMin) {
                                                                                    arrayList.remove(0);
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 46:
                                                                            k();
                                                                            break;
                                                                        case 47:
                                                                            this.f21740o = j();
                                                                            k();
                                                                            break;
                                                                    }
                                                                } else {
                                                                    this.f21739n.b();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    l(3);
                                                }
                                            }
                                        } else {
                                            this.f21739n.a((char) D[b12 & 15]);
                                        }
                                    } else {
                                        b bVar6 = this.f21739n;
                                        int i18 = (b11 & ByteCompanionObject.MAX_VALUE) - 32;
                                        iArr = C;
                                        bVar6.a((char) iArr[i18]);
                                        if ((b12 & MessagePack.Code.NEGFIXINT_PREFIX) != 0) {
                                            this.f21739n.a((char) iArr[(b12 & ByteCompanionObject.MAX_VALUE) - 32]);
                                        }
                                    }
                                    z11 = true;
                                }
                            }
                        } else if (z12) {
                            k();
                            z11 = true;
                        }
                    } else if (this.f21745t && this.f21746u == b11 && this.f21747v == b12) {
                        this.f21745t = false;
                    } else {
                        this.f21745t = true;
                        this.f21746u = b11;
                        this.f21747v = b12;
                        if (!z5) {
                            if (1 > b11) {
                                if ((b11 & 246) == 20) {
                                    if (b12 == 32) {
                                        this.f21749x = true;
                                    } else {
                                        this.f21749x = true;
                                    }
                                }
                            } else if ((b11 & 246) == 20) {
                                if (b12 == 32) {
                                    this.f21749x = true;
                                } else {
                                    this.f21749x = true;
                                }
                            }
                            if (this.f21749x) {
                                i11 = b11 & MessagePack.Code.NEGFIXINT_PREFIX;
                                if (i11 == 0) {
                                    this.f21748w = (b11 >> 3) & 1;
                                }
                                if (this.f21748w != this.k) {
                                    if (i11 == 0) {
                                        i12 = b11 & 247;
                                        if (i12 == 17) {
                                            i13 = b11 & 246;
                                            if (i13 != 18) {
                                                if (i12 != 17) {
                                                    if ((b11 & 240) != 16) {
                                                        if (i12 != 23) {
                                                            if (i13 == 20) {
                                                                if (b12 == 32) {
                                                                    l(2);
                                                                } else if (b12 != 41) {
                                                                    switch (b12) {
                                                                        case 37:
                                                                            l(1);
                                                                            this.f21743r = 2;
                                                                            this.f21739n.f21732h = 2;
                                                                            break;
                                                                        case 38:
                                                                            l(1);
                                                                            this.f21743r = 3;
                                                                            this.f21739n.f21732h = 3;
                                                                            break;
                                                                        case 39:
                                                                            l(1);
                                                                            this.f21743r = 4;
                                                                            this.f21739n.f21732h = 4;
                                                                            break;
                                                                        default:
                                                                            i14 = this.f21742q;
                                                                            if (i14 != 0) {
                                                                                if (b12 != 33) {
                                                                                    switch (b12) {
                                                                                        case o0.f11476g /* 44 */:
                                                                                            this.f21740o = Collections.EMPTY_LIST;
                                                                                            if (i14 != 1) {
                                                                                                k();
                                                                                            } else {
                                                                                                k();
                                                                                            }
                                                                                            break;
                                                                                        case 45:
                                                                                            if (i14 == 1) {
                                                                                                b bVar7 = this.f21739n;
                                                                                                arrayList = bVar7.f21726b;
                                                                                                arrayList.add(bVar7.d());
                                                                                                bVar7.f21727c.setLength(0);
                                                                                                bVar7.f21725a.clear();
                                                                                                iMin = Math.min(bVar7.f21732h, bVar7.f21728d);
                                                                                                while (arrayList.size() >= iMin) {
                                                                                                    arrayList.remove(0);
                                                                                                }
                                                                                            }
                                                                                            break;
                                                                                        case 46:
                                                                                            k();
                                                                                            break;
                                                                                        case 47:
                                                                                            this.f21740o = j();
                                                                                            k();
                                                                                            break;
                                                                                    }
                                                                                } else {
                                                                                    this.f21739n.b();
                                                                                    break;
                                                                                }
                                                                            }
                                                                            break;
                                                                    }
                                                                } else {
                                                                    l(3);
                                                                }
                                                            }
                                                        } else if (i13 == 20) {
                                                            if (b12 == 32) {
                                                                l(2);
                                                            } else if (b12 != 41) {
                                                                switch (b12) {
                                                                    case 37:
                                                                        l(1);
                                                                        this.f21743r = 2;
                                                                        this.f21739n.f21732h = 2;
                                                                        break;
                                                                    case 38:
                                                                        l(1);
                                                                        this.f21743r = 3;
                                                                        this.f21739n.f21732h = 3;
                                                                        break;
                                                                    case 39:
                                                                        l(1);
                                                                        this.f21743r = 4;
                                                                        this.f21739n.f21732h = 4;
                                                                        break;
                                                                    default:
                                                                        i14 = this.f21742q;
                                                                        if (i14 != 0) {
                                                                            if (b12 != 33) {
                                                                                switch (b12) {
                                                                                    case o0.f11476g /* 44 */:
                                                                                        this.f21740o = Collections.EMPTY_LIST;
                                                                                        if (i14 != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i14 == 1) {
                                                                                            b bVar8 = this.f21739n;
                                                                                            arrayList = bVar8.f21726b;
                                                                                            arrayList.add(bVar8.d());
                                                                                            bVar8.f21727c.setLength(0);
                                                                                            bVar8.f21725a.clear();
                                                                                            iMin = Math.min(bVar8.f21732h, bVar8.f21728d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f21740o = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f21739n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i12 != 23) {
                                                        if (i13 == 20) {
                                                            if (b12 == 32) {
                                                                l(2);
                                                            } else if (b12 != 41) {
                                                                switch (b12) {
                                                                    case 37:
                                                                        l(1);
                                                                        this.f21743r = 2;
                                                                        this.f21739n.f21732h = 2;
                                                                        break;
                                                                    case 38:
                                                                        l(1);
                                                                        this.f21743r = 3;
                                                                        this.f21739n.f21732h = 3;
                                                                        break;
                                                                    case 39:
                                                                        l(1);
                                                                        this.f21743r = 4;
                                                                        this.f21739n.f21732h = 4;
                                                                        break;
                                                                    default:
                                                                        i14 = this.f21742q;
                                                                        if (i14 != 0) {
                                                                            if (b12 != 33) {
                                                                                switch (b12) {
                                                                                    case o0.f11476g /* 44 */:
                                                                                        this.f21740o = Collections.EMPTY_LIST;
                                                                                        if (i14 != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i14 == 1) {
                                                                                            b bVar9 = this.f21739n;
                                                                                            arrayList = bVar9.f21726b;
                                                                                            arrayList.add(bVar9.d());
                                                                                            bVar9.f21727c.setLength(0);
                                                                                            bVar9.f21725a.clear();
                                                                                            iMin = Math.min(bVar9.f21732h, bVar9.f21728d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f21740o = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f21739n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i13 == 20) {
                                                        if (b12 == 32) {
                                                            l(2);
                                                        } else if (b12 != 41) {
                                                            switch (b12) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f21743r = 2;
                                                                    this.f21739n.f21732h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f21743r = 3;
                                                                    this.f21739n.f21732h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f21743r = 4;
                                                                    this.f21739n.f21732h = 4;
                                                                    break;
                                                                default:
                                                                    i14 = this.f21742q;
                                                                    if (i14 != 0) {
                                                                        if (b12 != 33) {
                                                                            switch (b12) {
                                                                                case o0.f11476g /* 44 */:
                                                                                    this.f21740o = Collections.EMPTY_LIST;
                                                                                    if (i14 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i14 == 1) {
                                                                                        b bVar10 = this.f21739n;
                                                                                        arrayList = bVar10.f21726b;
                                                                                        arrayList.add(bVar10.d());
                                                                                        bVar10.f21727c.setLength(0);
                                                                                        bVar10.f21725a.clear();
                                                                                        iMin = Math.min(bVar10.f21732h, bVar10.f21728d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f21740o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f21739n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if ((b11 & 240) != 16) {
                                                    if (i12 != 23) {
                                                        if (i13 == 20) {
                                                            if (b12 == 32) {
                                                                l(2);
                                                            } else if (b12 != 41) {
                                                                switch (b12) {
                                                                    case 37:
                                                                        l(1);
                                                                        this.f21743r = 2;
                                                                        this.f21739n.f21732h = 2;
                                                                        break;
                                                                    case 38:
                                                                        l(1);
                                                                        this.f21743r = 3;
                                                                        this.f21739n.f21732h = 3;
                                                                        break;
                                                                    case 39:
                                                                        l(1);
                                                                        this.f21743r = 4;
                                                                        this.f21739n.f21732h = 4;
                                                                        break;
                                                                    default:
                                                                        i14 = this.f21742q;
                                                                        if (i14 != 0) {
                                                                            if (b12 != 33) {
                                                                                switch (b12) {
                                                                                    case o0.f11476g /* 44 */:
                                                                                        this.f21740o = Collections.EMPTY_LIST;
                                                                                        if (i14 != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i14 == 1) {
                                                                                            b bVar11 = this.f21739n;
                                                                                            arrayList = bVar11.f21726b;
                                                                                            arrayList.add(bVar11.d());
                                                                                            bVar11.f21727c.setLength(0);
                                                                                            bVar11.f21725a.clear();
                                                                                            iMin = Math.min(bVar11.f21732h, bVar11.f21728d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f21740o = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f21739n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i13 == 20) {
                                                        if (b12 == 32) {
                                                            l(2);
                                                        } else if (b12 != 41) {
                                                            switch (b12) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f21743r = 2;
                                                                    this.f21739n.f21732h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f21743r = 3;
                                                                    this.f21739n.f21732h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f21743r = 4;
                                                                    this.f21739n.f21732h = 4;
                                                                    break;
                                                                default:
                                                                    i14 = this.f21742q;
                                                                    if (i14 != 0) {
                                                                        if (b12 != 33) {
                                                                            switch (b12) {
                                                                                case o0.f11476g /* 44 */:
                                                                                    this.f21740o = Collections.EMPTY_LIST;
                                                                                    if (i14 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i14 == 1) {
                                                                                        b bVar12 = this.f21739n;
                                                                                        arrayList = bVar12.f21726b;
                                                                                        arrayList.add(bVar12.d());
                                                                                        bVar12.f21727c.setLength(0);
                                                                                        bVar12.f21725a.clear();
                                                                                        iMin = Math.min(bVar12.f21732h, bVar12.f21728d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f21740o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f21739n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i12 != 23) {
                                                    if (i13 == 20) {
                                                        if (b12 == 32) {
                                                            l(2);
                                                        } else if (b12 != 41) {
                                                            switch (b12) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f21743r = 2;
                                                                    this.f21739n.f21732h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f21743r = 3;
                                                                    this.f21739n.f21732h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f21743r = 4;
                                                                    this.f21739n.f21732h = 4;
                                                                    break;
                                                                default:
                                                                    i14 = this.f21742q;
                                                                    if (i14 != 0) {
                                                                        if (b12 != 33) {
                                                                            switch (b12) {
                                                                                case o0.f11476g /* 44 */:
                                                                                    this.f21740o = Collections.EMPTY_LIST;
                                                                                    if (i14 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i14 == 1) {
                                                                                        b bVar13 = this.f21739n;
                                                                                        arrayList = bVar13.f21726b;
                                                                                        arrayList.add(bVar13.d());
                                                                                        bVar13.f21727c.setLength(0);
                                                                                        bVar13.f21725a.clear();
                                                                                        iMin = Math.min(bVar13.f21732h, bVar13.f21728d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f21740o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f21739n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i13 == 20) {
                                                    if (b12 == 32) {
                                                        l(2);
                                                    } else if (b12 != 41) {
                                                        switch (b12) {
                                                            case 37:
                                                                l(1);
                                                                this.f21743r = 2;
                                                                this.f21739n.f21732h = 2;
                                                                break;
                                                            case 38:
                                                                l(1);
                                                                this.f21743r = 3;
                                                                this.f21739n.f21732h = 3;
                                                                break;
                                                            case 39:
                                                                l(1);
                                                                this.f21743r = 4;
                                                                this.f21739n.f21732h = 4;
                                                                break;
                                                            default:
                                                                i14 = this.f21742q;
                                                                if (i14 != 0) {
                                                                    if (b12 != 33) {
                                                                        switch (b12) {
                                                                            case o0.f11476g /* 44 */:
                                                                                this.f21740o = Collections.EMPTY_LIST;
                                                                                if (i14 != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i14 == 1) {
                                                                                    b bVar14 = this.f21739n;
                                                                                    arrayList = bVar14.f21726b;
                                                                                    arrayList.add(bVar14.d());
                                                                                    bVar14.f21727c.setLength(0);
                                                                                    bVar14.f21725a.clear();
                                                                                    iMin = Math.min(bVar14.f21732h, bVar14.f21728d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.f21740o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f21739n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if (i12 != 17) {
                                                if ((b11 & 240) != 16) {
                                                    if (i12 != 23) {
                                                        if (i13 == 20) {
                                                            if (b12 == 32) {
                                                                l(2);
                                                            } else if (b12 != 41) {
                                                                switch (b12) {
                                                                    case 37:
                                                                        l(1);
                                                                        this.f21743r = 2;
                                                                        this.f21739n.f21732h = 2;
                                                                        break;
                                                                    case 38:
                                                                        l(1);
                                                                        this.f21743r = 3;
                                                                        this.f21739n.f21732h = 3;
                                                                        break;
                                                                    case 39:
                                                                        l(1);
                                                                        this.f21743r = 4;
                                                                        this.f21739n.f21732h = 4;
                                                                        break;
                                                                    default:
                                                                        i14 = this.f21742q;
                                                                        if (i14 != 0) {
                                                                            if (b12 != 33) {
                                                                                switch (b12) {
                                                                                    case o0.f11476g /* 44 */:
                                                                                        this.f21740o = Collections.EMPTY_LIST;
                                                                                        if (i14 != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i14 == 1) {
                                                                                            b bVar15 = this.f21739n;
                                                                                            arrayList = bVar15.f21726b;
                                                                                            arrayList.add(bVar15.d());
                                                                                            bVar15.f21727c.setLength(0);
                                                                                            bVar15.f21725a.clear();
                                                                                            iMin = Math.min(bVar15.f21732h, bVar15.f21728d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f21740o = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f21739n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i13 == 20) {
                                                        if (b12 == 32) {
                                                            l(2);
                                                        } else if (b12 != 41) {
                                                            switch (b12) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f21743r = 2;
                                                                    this.f21739n.f21732h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f21743r = 3;
                                                                    this.f21739n.f21732h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f21743r = 4;
                                                                    this.f21739n.f21732h = 4;
                                                                    break;
                                                                default:
                                                                    i14 = this.f21742q;
                                                                    if (i14 != 0) {
                                                                        if (b12 != 33) {
                                                                            switch (b12) {
                                                                                case o0.f11476g /* 44 */:
                                                                                    this.f21740o = Collections.EMPTY_LIST;
                                                                                    if (i14 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i14 == 1) {
                                                                                        b bVar16 = this.f21739n;
                                                                                        arrayList = bVar16.f21726b;
                                                                                        arrayList.add(bVar16.d());
                                                                                        bVar16.f21727c.setLength(0);
                                                                                        bVar16.f21725a.clear();
                                                                                        iMin = Math.min(bVar16.f21732h, bVar16.f21728d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f21740o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f21739n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i12 != 23) {
                                                    if (i13 == 20) {
                                                        if (b12 == 32) {
                                                            l(2);
                                                        } else if (b12 != 41) {
                                                            switch (b12) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f21743r = 2;
                                                                    this.f21739n.f21732h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f21743r = 3;
                                                                    this.f21739n.f21732h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f21743r = 4;
                                                                    this.f21739n.f21732h = 4;
                                                                    break;
                                                                default:
                                                                    i14 = this.f21742q;
                                                                    if (i14 != 0) {
                                                                        if (b12 != 33) {
                                                                            switch (b12) {
                                                                                case o0.f11476g /* 44 */:
                                                                                    this.f21740o = Collections.EMPTY_LIST;
                                                                                    if (i14 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i14 == 1) {
                                                                                        b bVar17 = this.f21739n;
                                                                                        arrayList = bVar17.f21726b;
                                                                                        arrayList.add(bVar17.d());
                                                                                        bVar17.f21727c.setLength(0);
                                                                                        bVar17.f21725a.clear();
                                                                                        iMin = Math.min(bVar17.f21732h, bVar17.f21728d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f21740o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f21739n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i13 == 20) {
                                                    if (b12 == 32) {
                                                        l(2);
                                                    } else if (b12 != 41) {
                                                        switch (b12) {
                                                            case 37:
                                                                l(1);
                                                                this.f21743r = 2;
                                                                this.f21739n.f21732h = 2;
                                                                break;
                                                            case 38:
                                                                l(1);
                                                                this.f21743r = 3;
                                                                this.f21739n.f21732h = 3;
                                                                break;
                                                            case 39:
                                                                l(1);
                                                                this.f21743r = 4;
                                                                this.f21739n.f21732h = 4;
                                                                break;
                                                            default:
                                                                i14 = this.f21742q;
                                                                if (i14 != 0) {
                                                                    if (b12 != 33) {
                                                                        switch (b12) {
                                                                            case o0.f11476g /* 44 */:
                                                                                this.f21740o = Collections.EMPTY_LIST;
                                                                                if (i14 != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i14 == 1) {
                                                                                    b bVar18 = this.f21739n;
                                                                                    arrayList = bVar18.f21726b;
                                                                                    arrayList.add(bVar18.d());
                                                                                    bVar18.f21727c.setLength(0);
                                                                                    bVar18.f21725a.clear();
                                                                                    iMin = Math.min(bVar18.f21732h, bVar18.f21728d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.f21740o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f21739n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if ((b11 & 240) != 16) {
                                                if (i12 != 23) {
                                                    if (i13 == 20) {
                                                        if (b12 == 32) {
                                                            l(2);
                                                        } else if (b12 != 41) {
                                                            switch (b12) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f21743r = 2;
                                                                    this.f21739n.f21732h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f21743r = 3;
                                                                    this.f21739n.f21732h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f21743r = 4;
                                                                    this.f21739n.f21732h = 4;
                                                                    break;
                                                                default:
                                                                    i14 = this.f21742q;
                                                                    if (i14 != 0) {
                                                                        if (b12 != 33) {
                                                                            switch (b12) {
                                                                                case o0.f11476g /* 44 */:
                                                                                    this.f21740o = Collections.EMPTY_LIST;
                                                                                    if (i14 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i14 == 1) {
                                                                                        b bVar19 = this.f21739n;
                                                                                        arrayList = bVar19.f21726b;
                                                                                        arrayList.add(bVar19.d());
                                                                                        bVar19.f21727c.setLength(0);
                                                                                        bVar19.f21725a.clear();
                                                                                        iMin = Math.min(bVar19.f21732h, bVar19.f21728d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f21740o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f21739n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i13 == 20) {
                                                    if (b12 == 32) {
                                                        l(2);
                                                    } else if (b12 != 41) {
                                                        switch (b12) {
                                                            case 37:
                                                                l(1);
                                                                this.f21743r = 2;
                                                                this.f21739n.f21732h = 2;
                                                                break;
                                                            case 38:
                                                                l(1);
                                                                this.f21743r = 3;
                                                                this.f21739n.f21732h = 3;
                                                                break;
                                                            case 39:
                                                                l(1);
                                                                this.f21743r = 4;
                                                                this.f21739n.f21732h = 4;
                                                                break;
                                                            default:
                                                                i14 = this.f21742q;
                                                                if (i14 != 0) {
                                                                    if (b12 != 33) {
                                                                        switch (b12) {
                                                                            case o0.f11476g /* 44 */:
                                                                                this.f21740o = Collections.EMPTY_LIST;
                                                                                if (i14 != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i14 == 1) {
                                                                                    b bVar110 = this.f21739n;
                                                                                    arrayList = bVar110.f21726b;
                                                                                    arrayList.add(bVar110.d());
                                                                                    bVar110.f21727c.setLength(0);
                                                                                    bVar110.f21725a.clear();
                                                                                    iMin = Math.min(bVar110.f21732h, bVar110.f21728d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.f21740o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f21739n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if (i12 != 23) {
                                                if (i13 == 20) {
                                                    if (b12 == 32) {
                                                        l(2);
                                                    } else if (b12 != 41) {
                                                        switch (b12) {
                                                            case 37:
                                                                l(1);
                                                                this.f21743r = 2;
                                                                this.f21739n.f21732h = 2;
                                                                break;
                                                            case 38:
                                                                l(1);
                                                                this.f21743r = 3;
                                                                this.f21739n.f21732h = 3;
                                                                break;
                                                            case 39:
                                                                l(1);
                                                                this.f21743r = 4;
                                                                this.f21739n.f21732h = 4;
                                                                break;
                                                            default:
                                                                i14 = this.f21742q;
                                                                if (i14 != 0) {
                                                                    if (b12 != 33) {
                                                                        switch (b12) {
                                                                            case o0.f11476g /* 44 */:
                                                                                this.f21740o = Collections.EMPTY_LIST;
                                                                                if (i14 != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i14 == 1) {
                                                                                    b bVar111 = this.f21739n;
                                                                                    arrayList = bVar111.f21726b;
                                                                                    arrayList.add(bVar111.d());
                                                                                    bVar111.f21727c.setLength(0);
                                                                                    bVar111.f21725a.clear();
                                                                                    iMin = Math.min(bVar111.f21732h, bVar111.f21728d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.f21740o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f21739n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if (i13 == 20) {
                                                if (b12 == 32) {
                                                    l(2);
                                                } else if (b12 != 41) {
                                                    switch (b12) {
                                                        case 37:
                                                            l(1);
                                                            this.f21743r = 2;
                                                            this.f21739n.f21732h = 2;
                                                            break;
                                                        case 38:
                                                            l(1);
                                                            this.f21743r = 3;
                                                            this.f21739n.f21732h = 3;
                                                            break;
                                                        case 39:
                                                            l(1);
                                                            this.f21743r = 4;
                                                            this.f21739n.f21732h = 4;
                                                            break;
                                                        default:
                                                            i14 = this.f21742q;
                                                            if (i14 != 0) {
                                                                if (b12 != 33) {
                                                                    switch (b12) {
                                                                        case o0.f11476g /* 44 */:
                                                                            this.f21740o = Collections.EMPTY_LIST;
                                                                            if (i14 != 1) {
                                                                                k();
                                                                            } else {
                                                                                k();
                                                                            }
                                                                            break;
                                                                        case 45:
                                                                            if (i14 == 1) {
                                                                                b bVar112 = this.f21739n;
                                                                                arrayList = bVar112.f21726b;
                                                                                arrayList.add(bVar112.d());
                                                                                bVar112.f21727c.setLength(0);
                                                                                bVar112.f21725a.clear();
                                                                                iMin = Math.min(bVar112.f21732h, bVar112.f21728d);
                                                                                while (arrayList.size() >= iMin) {
                                                                                    arrayList.remove(0);
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 46:
                                                                            k();
                                                                            break;
                                                                        case 47:
                                                                            this.f21740o = j();
                                                                            k();
                                                                            break;
                                                                    }
                                                                } else {
                                                                    this.f21739n.b();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    l(3);
                                                }
                                            }
                                        } else {
                                            i13 = b11 & 246;
                                            if (i13 != 18) {
                                                if (i12 != 17) {
                                                    if ((b11 & 240) != 16) {
                                                        if (i12 != 23) {
                                                            if (i13 == 20) {
                                                                if (b12 == 32) {
                                                                    l(2);
                                                                } else if (b12 != 41) {
                                                                    switch (b12) {
                                                                        case 37:
                                                                            l(1);
                                                                            this.f21743r = 2;
                                                                            this.f21739n.f21732h = 2;
                                                                            break;
                                                                        case 38:
                                                                            l(1);
                                                                            this.f21743r = 3;
                                                                            this.f21739n.f21732h = 3;
                                                                            break;
                                                                        case 39:
                                                                            l(1);
                                                                            this.f21743r = 4;
                                                                            this.f21739n.f21732h = 4;
                                                                            break;
                                                                        default:
                                                                            i14 = this.f21742q;
                                                                            if (i14 != 0) {
                                                                                if (b12 != 33) {
                                                                                    switch (b12) {
                                                                                        case o0.f11476g /* 44 */:
                                                                                            this.f21740o = Collections.EMPTY_LIST;
                                                                                            if (i14 != 1) {
                                                                                                k();
                                                                                            } else {
                                                                                                k();
                                                                                            }
                                                                                            break;
                                                                                        case 45:
                                                                                            if (i14 == 1) {
                                                                                                b bVar113 = this.f21739n;
                                                                                                arrayList = bVar113.f21726b;
                                                                                                arrayList.add(bVar113.d());
                                                                                                bVar113.f21727c.setLength(0);
                                                                                                bVar113.f21725a.clear();
                                                                                                iMin = Math.min(bVar113.f21732h, bVar113.f21728d);
                                                                                                while (arrayList.size() >= iMin) {
                                                                                                    arrayList.remove(0);
                                                                                                }
                                                                                            }
                                                                                            break;
                                                                                        case 46:
                                                                                            k();
                                                                                            break;
                                                                                        case 47:
                                                                                            this.f21740o = j();
                                                                                            k();
                                                                                            break;
                                                                                    }
                                                                                } else {
                                                                                    this.f21739n.b();
                                                                                    break;
                                                                                }
                                                                            }
                                                                            break;
                                                                    }
                                                                } else {
                                                                    l(3);
                                                                }
                                                            }
                                                        } else if (i13 == 20) {
                                                            if (b12 == 32) {
                                                                l(2);
                                                            } else if (b12 != 41) {
                                                                switch (b12) {
                                                                    case 37:
                                                                        l(1);
                                                                        this.f21743r = 2;
                                                                        this.f21739n.f21732h = 2;
                                                                        break;
                                                                    case 38:
                                                                        l(1);
                                                                        this.f21743r = 3;
                                                                        this.f21739n.f21732h = 3;
                                                                        break;
                                                                    case 39:
                                                                        l(1);
                                                                        this.f21743r = 4;
                                                                        this.f21739n.f21732h = 4;
                                                                        break;
                                                                    default:
                                                                        i14 = this.f21742q;
                                                                        if (i14 != 0) {
                                                                            if (b12 != 33) {
                                                                                switch (b12) {
                                                                                    case o0.f11476g /* 44 */:
                                                                                        this.f21740o = Collections.EMPTY_LIST;
                                                                                        if (i14 != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i14 == 1) {
                                                                                            b bVar114 = this.f21739n;
                                                                                            arrayList = bVar114.f21726b;
                                                                                            arrayList.add(bVar114.d());
                                                                                            bVar114.f21727c.setLength(0);
                                                                                            bVar114.f21725a.clear();
                                                                                            iMin = Math.min(bVar114.f21732h, bVar114.f21728d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f21740o = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f21739n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i12 != 23) {
                                                        if (i13 == 20) {
                                                            if (b12 == 32) {
                                                                l(2);
                                                            } else if (b12 != 41) {
                                                                switch (b12) {
                                                                    case 37:
                                                                        l(1);
                                                                        this.f21743r = 2;
                                                                        this.f21739n.f21732h = 2;
                                                                        break;
                                                                    case 38:
                                                                        l(1);
                                                                        this.f21743r = 3;
                                                                        this.f21739n.f21732h = 3;
                                                                        break;
                                                                    case 39:
                                                                        l(1);
                                                                        this.f21743r = 4;
                                                                        this.f21739n.f21732h = 4;
                                                                        break;
                                                                    default:
                                                                        i14 = this.f21742q;
                                                                        if (i14 != 0) {
                                                                            if (b12 != 33) {
                                                                                switch (b12) {
                                                                                    case o0.f11476g /* 44 */:
                                                                                        this.f21740o = Collections.EMPTY_LIST;
                                                                                        if (i14 != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i14 == 1) {
                                                                                            b bVar115 = this.f21739n;
                                                                                            arrayList = bVar115.f21726b;
                                                                                            arrayList.add(bVar115.d());
                                                                                            bVar115.f21727c.setLength(0);
                                                                                            bVar115.f21725a.clear();
                                                                                            iMin = Math.min(bVar115.f21732h, bVar115.f21728d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f21740o = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f21739n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i13 == 20) {
                                                        if (b12 == 32) {
                                                            l(2);
                                                        } else if (b12 != 41) {
                                                            switch (b12) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f21743r = 2;
                                                                    this.f21739n.f21732h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f21743r = 3;
                                                                    this.f21739n.f21732h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f21743r = 4;
                                                                    this.f21739n.f21732h = 4;
                                                                    break;
                                                                default:
                                                                    i14 = this.f21742q;
                                                                    if (i14 != 0) {
                                                                        if (b12 != 33) {
                                                                            switch (b12) {
                                                                                case o0.f11476g /* 44 */:
                                                                                    this.f21740o = Collections.EMPTY_LIST;
                                                                                    if (i14 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i14 == 1) {
                                                                                        b bVar116 = this.f21739n;
                                                                                        arrayList = bVar116.f21726b;
                                                                                        arrayList.add(bVar116.d());
                                                                                        bVar116.f21727c.setLength(0);
                                                                                        bVar116.f21725a.clear();
                                                                                        iMin = Math.min(bVar116.f21732h, bVar116.f21728d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f21740o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f21739n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if ((b11 & 240) != 16) {
                                                    if (i12 != 23) {
                                                        if (i13 == 20) {
                                                            if (b12 == 32) {
                                                                l(2);
                                                            } else if (b12 != 41) {
                                                                switch (b12) {
                                                                    case 37:
                                                                        l(1);
                                                                        this.f21743r = 2;
                                                                        this.f21739n.f21732h = 2;
                                                                        break;
                                                                    case 38:
                                                                        l(1);
                                                                        this.f21743r = 3;
                                                                        this.f21739n.f21732h = 3;
                                                                        break;
                                                                    case 39:
                                                                        l(1);
                                                                        this.f21743r = 4;
                                                                        this.f21739n.f21732h = 4;
                                                                        break;
                                                                    default:
                                                                        i14 = this.f21742q;
                                                                        if (i14 != 0) {
                                                                            if (b12 != 33) {
                                                                                switch (b12) {
                                                                                    case o0.f11476g /* 44 */:
                                                                                        this.f21740o = Collections.EMPTY_LIST;
                                                                                        if (i14 != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i14 == 1) {
                                                                                            b bVar117 = this.f21739n;
                                                                                            arrayList = bVar117.f21726b;
                                                                                            arrayList.add(bVar117.d());
                                                                                            bVar117.f21727c.setLength(0);
                                                                                            bVar117.f21725a.clear();
                                                                                            iMin = Math.min(bVar117.f21732h, bVar117.f21728d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f21740o = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f21739n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i13 == 20) {
                                                        if (b12 == 32) {
                                                            l(2);
                                                        } else if (b12 != 41) {
                                                            switch (b12) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f21743r = 2;
                                                                    this.f21739n.f21732h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f21743r = 3;
                                                                    this.f21739n.f21732h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f21743r = 4;
                                                                    this.f21739n.f21732h = 4;
                                                                    break;
                                                                default:
                                                                    i14 = this.f21742q;
                                                                    if (i14 != 0) {
                                                                        if (b12 != 33) {
                                                                            switch (b12) {
                                                                                case o0.f11476g /* 44 */:
                                                                                    this.f21740o = Collections.EMPTY_LIST;
                                                                                    if (i14 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i14 == 1) {
                                                                                        b bVar118 = this.f21739n;
                                                                                        arrayList = bVar118.f21726b;
                                                                                        arrayList.add(bVar118.d());
                                                                                        bVar118.f21727c.setLength(0);
                                                                                        bVar118.f21725a.clear();
                                                                                        iMin = Math.min(bVar118.f21732h, bVar118.f21728d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f21740o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f21739n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i12 != 23) {
                                                    if (i13 == 20) {
                                                        if (b12 == 32) {
                                                            l(2);
                                                        } else if (b12 != 41) {
                                                            switch (b12) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f21743r = 2;
                                                                    this.f21739n.f21732h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f21743r = 3;
                                                                    this.f21739n.f21732h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f21743r = 4;
                                                                    this.f21739n.f21732h = 4;
                                                                    break;
                                                                default:
                                                                    i14 = this.f21742q;
                                                                    if (i14 != 0) {
                                                                        if (b12 != 33) {
                                                                            switch (b12) {
                                                                                case o0.f11476g /* 44 */:
                                                                                    this.f21740o = Collections.EMPTY_LIST;
                                                                                    if (i14 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i14 == 1) {
                                                                                        b bVar119 = this.f21739n;
                                                                                        arrayList = bVar119.f21726b;
                                                                                        arrayList.add(bVar119.d());
                                                                                        bVar119.f21727c.setLength(0);
                                                                                        bVar119.f21725a.clear();
                                                                                        iMin = Math.min(bVar119.f21732h, bVar119.f21728d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f21740o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f21739n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i13 == 20) {
                                                    if (b12 == 32) {
                                                        l(2);
                                                    } else if (b12 != 41) {
                                                        switch (b12) {
                                                            case 37:
                                                                l(1);
                                                                this.f21743r = 2;
                                                                this.f21739n.f21732h = 2;
                                                                break;
                                                            case 38:
                                                                l(1);
                                                                this.f21743r = 3;
                                                                this.f21739n.f21732h = 3;
                                                                break;
                                                            case 39:
                                                                l(1);
                                                                this.f21743r = 4;
                                                                this.f21739n.f21732h = 4;
                                                                break;
                                                            default:
                                                                i14 = this.f21742q;
                                                                if (i14 != 0) {
                                                                    if (b12 != 33) {
                                                                        switch (b12) {
                                                                            case o0.f11476g /* 44 */:
                                                                                this.f21740o = Collections.EMPTY_LIST;
                                                                                if (i14 != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i14 == 1) {
                                                                                    b bVar1110 = this.f21739n;
                                                                                    arrayList = bVar1110.f21726b;
                                                                                    arrayList.add(bVar1110.d());
                                                                                    bVar1110.f21727c.setLength(0);
                                                                                    bVar1110.f21725a.clear();
                                                                                    iMin = Math.min(bVar1110.f21732h, bVar1110.f21728d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.f21740o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f21739n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if (i12 != 17) {
                                                if ((b11 & 240) != 16) {
                                                    if (i12 != 23) {
                                                        if (i13 == 20) {
                                                            if (b12 == 32) {
                                                                l(2);
                                                            } else if (b12 != 41) {
                                                                switch (b12) {
                                                                    case 37:
                                                                        l(1);
                                                                        this.f21743r = 2;
                                                                        this.f21739n.f21732h = 2;
                                                                        break;
                                                                    case 38:
                                                                        l(1);
                                                                        this.f21743r = 3;
                                                                        this.f21739n.f21732h = 3;
                                                                        break;
                                                                    case 39:
                                                                        l(1);
                                                                        this.f21743r = 4;
                                                                        this.f21739n.f21732h = 4;
                                                                        break;
                                                                    default:
                                                                        i14 = this.f21742q;
                                                                        if (i14 != 0) {
                                                                            if (b12 != 33) {
                                                                                switch (b12) {
                                                                                    case o0.f11476g /* 44 */:
                                                                                        this.f21740o = Collections.EMPTY_LIST;
                                                                                        if (i14 != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (i14 == 1) {
                                                                                            b bVar1111 = this.f21739n;
                                                                                            arrayList = bVar1111.f21726b;
                                                                                            arrayList.add(bVar1111.d());
                                                                                            bVar1111.f21727c.setLength(0);
                                                                                            bVar1111.f21725a.clear();
                                                                                            iMin = Math.min(bVar1111.f21732h, bVar1111.f21728d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.f21740o = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.f21739n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i13 == 20) {
                                                        if (b12 == 32) {
                                                            l(2);
                                                        } else if (b12 != 41) {
                                                            switch (b12) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f21743r = 2;
                                                                    this.f21739n.f21732h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f21743r = 3;
                                                                    this.f21739n.f21732h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f21743r = 4;
                                                                    this.f21739n.f21732h = 4;
                                                                    break;
                                                                default:
                                                                    i14 = this.f21742q;
                                                                    if (i14 != 0) {
                                                                        if (b12 != 33) {
                                                                            switch (b12) {
                                                                                case o0.f11476g /* 44 */:
                                                                                    this.f21740o = Collections.EMPTY_LIST;
                                                                                    if (i14 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i14 == 1) {
                                                                                        b bVar1112 = this.f21739n;
                                                                                        arrayList = bVar1112.f21726b;
                                                                                        arrayList.add(bVar1112.d());
                                                                                        bVar1112.f21727c.setLength(0);
                                                                                        bVar1112.f21725a.clear();
                                                                                        iMin = Math.min(bVar1112.f21732h, bVar1112.f21728d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f21740o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f21739n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i12 != 23) {
                                                    if (i13 == 20) {
                                                        if (b12 == 32) {
                                                            l(2);
                                                        } else if (b12 != 41) {
                                                            switch (b12) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f21743r = 2;
                                                                    this.f21739n.f21732h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f21743r = 3;
                                                                    this.f21739n.f21732h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f21743r = 4;
                                                                    this.f21739n.f21732h = 4;
                                                                    break;
                                                                default:
                                                                    i14 = this.f21742q;
                                                                    if (i14 != 0) {
                                                                        if (b12 != 33) {
                                                                            switch (b12) {
                                                                                case o0.f11476g /* 44 */:
                                                                                    this.f21740o = Collections.EMPTY_LIST;
                                                                                    if (i14 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i14 == 1) {
                                                                                        b bVar1113 = this.f21739n;
                                                                                        arrayList = bVar1113.f21726b;
                                                                                        arrayList.add(bVar1113.d());
                                                                                        bVar1113.f21727c.setLength(0);
                                                                                        bVar1113.f21725a.clear();
                                                                                        iMin = Math.min(bVar1113.f21732h, bVar1113.f21728d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f21740o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f21739n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i13 == 20) {
                                                    if (b12 == 32) {
                                                        l(2);
                                                    } else if (b12 != 41) {
                                                        switch (b12) {
                                                            case 37:
                                                                l(1);
                                                                this.f21743r = 2;
                                                                this.f21739n.f21732h = 2;
                                                                break;
                                                            case 38:
                                                                l(1);
                                                                this.f21743r = 3;
                                                                this.f21739n.f21732h = 3;
                                                                break;
                                                            case 39:
                                                                l(1);
                                                                this.f21743r = 4;
                                                                this.f21739n.f21732h = 4;
                                                                break;
                                                            default:
                                                                i14 = this.f21742q;
                                                                if (i14 != 0) {
                                                                    if (b12 != 33) {
                                                                        switch (b12) {
                                                                            case o0.f11476g /* 44 */:
                                                                                this.f21740o = Collections.EMPTY_LIST;
                                                                                if (i14 != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i14 == 1) {
                                                                                    b bVar1114 = this.f21739n;
                                                                                    arrayList = bVar1114.f21726b;
                                                                                    arrayList.add(bVar1114.d());
                                                                                    bVar1114.f21727c.setLength(0);
                                                                                    bVar1114.f21725a.clear();
                                                                                    iMin = Math.min(bVar1114.f21732h, bVar1114.f21728d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.f21740o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f21739n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if ((b11 & 240) != 16) {
                                                if (i12 != 23) {
                                                    if (i13 == 20) {
                                                        if (b12 == 32) {
                                                            l(2);
                                                        } else if (b12 != 41) {
                                                            switch (b12) {
                                                                case 37:
                                                                    l(1);
                                                                    this.f21743r = 2;
                                                                    this.f21739n.f21732h = 2;
                                                                    break;
                                                                case 38:
                                                                    l(1);
                                                                    this.f21743r = 3;
                                                                    this.f21739n.f21732h = 3;
                                                                    break;
                                                                case 39:
                                                                    l(1);
                                                                    this.f21743r = 4;
                                                                    this.f21739n.f21732h = 4;
                                                                    break;
                                                                default:
                                                                    i14 = this.f21742q;
                                                                    if (i14 != 0) {
                                                                        if (b12 != 33) {
                                                                            switch (b12) {
                                                                                case o0.f11476g /* 44 */:
                                                                                    this.f21740o = Collections.EMPTY_LIST;
                                                                                    if (i14 != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (i14 == 1) {
                                                                                        b bVar1115 = this.f21739n;
                                                                                        arrayList = bVar1115.f21726b;
                                                                                        arrayList.add(bVar1115.d());
                                                                                        bVar1115.f21727c.setLength(0);
                                                                                        bVar1115.f21725a.clear();
                                                                                        iMin = Math.min(bVar1115.f21732h, bVar1115.f21728d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.f21740o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.f21739n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i13 == 20) {
                                                    if (b12 == 32) {
                                                        l(2);
                                                    } else if (b12 != 41) {
                                                        switch (b12) {
                                                            case 37:
                                                                l(1);
                                                                this.f21743r = 2;
                                                                this.f21739n.f21732h = 2;
                                                                break;
                                                            case 38:
                                                                l(1);
                                                                this.f21743r = 3;
                                                                this.f21739n.f21732h = 3;
                                                                break;
                                                            case 39:
                                                                l(1);
                                                                this.f21743r = 4;
                                                                this.f21739n.f21732h = 4;
                                                                break;
                                                            default:
                                                                i14 = this.f21742q;
                                                                if (i14 != 0) {
                                                                    if (b12 != 33) {
                                                                        switch (b12) {
                                                                            case o0.f11476g /* 44 */:
                                                                                this.f21740o = Collections.EMPTY_LIST;
                                                                                if (i14 != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i14 == 1) {
                                                                                    b bVar1116 = this.f21739n;
                                                                                    arrayList = bVar1116.f21726b;
                                                                                    arrayList.add(bVar1116.d());
                                                                                    bVar1116.f21727c.setLength(0);
                                                                                    bVar1116.f21725a.clear();
                                                                                    iMin = Math.min(bVar1116.f21732h, bVar1116.f21728d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.f21740o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f21739n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if (i12 != 23) {
                                                if (i13 == 20) {
                                                    if (b12 == 32) {
                                                        l(2);
                                                    } else if (b12 != 41) {
                                                        switch (b12) {
                                                            case 37:
                                                                l(1);
                                                                this.f21743r = 2;
                                                                this.f21739n.f21732h = 2;
                                                                break;
                                                            case 38:
                                                                l(1);
                                                                this.f21743r = 3;
                                                                this.f21739n.f21732h = 3;
                                                                break;
                                                            case 39:
                                                                l(1);
                                                                this.f21743r = 4;
                                                                this.f21739n.f21732h = 4;
                                                                break;
                                                            default:
                                                                i14 = this.f21742q;
                                                                if (i14 != 0) {
                                                                    if (b12 != 33) {
                                                                        switch (b12) {
                                                                            case o0.f11476g /* 44 */:
                                                                                this.f21740o = Collections.EMPTY_LIST;
                                                                                if (i14 != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (i14 == 1) {
                                                                                    b bVar1117 = this.f21739n;
                                                                                    arrayList = bVar1117.f21726b;
                                                                                    arrayList.add(bVar1117.d());
                                                                                    bVar1117.f21727c.setLength(0);
                                                                                    bVar1117.f21725a.clear();
                                                                                    iMin = Math.min(bVar1117.f21732h, bVar1117.f21728d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.f21740o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.f21739n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if (i13 == 20) {
                                                if (b12 == 32) {
                                                    l(2);
                                                } else if (b12 != 41) {
                                                    switch (b12) {
                                                        case 37:
                                                            l(1);
                                                            this.f21743r = 2;
                                                            this.f21739n.f21732h = 2;
                                                            break;
                                                        case 38:
                                                            l(1);
                                                            this.f21743r = 3;
                                                            this.f21739n.f21732h = 3;
                                                            break;
                                                        case 39:
                                                            l(1);
                                                            this.f21743r = 4;
                                                            this.f21739n.f21732h = 4;
                                                            break;
                                                        default:
                                                            i14 = this.f21742q;
                                                            if (i14 != 0) {
                                                                if (b12 != 33) {
                                                                    switch (b12) {
                                                                        case o0.f11476g /* 44 */:
                                                                            this.f21740o = Collections.EMPTY_LIST;
                                                                            if (i14 != 1) {
                                                                                k();
                                                                            } else {
                                                                                k();
                                                                            }
                                                                            break;
                                                                        case 45:
                                                                            if (i14 == 1) {
                                                                                b bVar1118 = this.f21739n;
                                                                                arrayList = bVar1118.f21726b;
                                                                                arrayList.add(bVar1118.d());
                                                                                bVar1118.f21727c.setLength(0);
                                                                                bVar1118.f21725a.clear();
                                                                                iMin = Math.min(bVar1118.f21732h, bVar1118.f21728d);
                                                                                while (arrayList.size() >= iMin) {
                                                                                    arrayList.remove(0);
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 46:
                                                                            k();
                                                                            break;
                                                                        case 47:
                                                                            this.f21740o = j();
                                                                            k();
                                                                            break;
                                                                    }
                                                                } else {
                                                                    this.f21739n.b();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    l(3);
                                                }
                                            }
                                        }
                                    } else {
                                        b bVar20 = this.f21739n;
                                        int i19 = (b11 & ByteCompanionObject.MAX_VALUE) - 32;
                                        iArr = C;
                                        bVar20.a((char) iArr[i19]);
                                        if ((b12 & MessagePack.Code.NEGFIXINT_PREFIX) != 0) {
                                            this.f21739n.a((char) iArr[(b12 & ByteCompanionObject.MAX_VALUE) - 32]);
                                        }
                                    }
                                    z11 = true;
                                }
                            }
                        } else if (z12) {
                            k();
                            z11 = true;
                        }
                    }
                }
            }
        }
        if (z11) {
            int i21 = this.f21742q;
            if (i21 == 1 || i21 == 3) {
                this.f21740o = j();
                this.f21750y = this.f21798e;
            }
        }
    }

    @Override // h4.i, q2.c
    /* JADX INFO: renamed from: h */
    public final g4.c c() {
        g4.c cVar;
        g4.c cVarC = super.c();
        if (cVarC != null) {
            return cVarC;
        }
        long j11 = this.f21737l;
        if (j11 != -9223372036854775807L) {
            long j12 = this.f21750y;
            if (j12 != -9223372036854775807L && this.f21798e - j12 >= j11 && (cVar = (g4.c) this.f21795b.pollFirst()) != null) {
                this.f21740o = Collections.EMPTY_LIST;
                this.f21750y = -9223372036854775807L;
                f9.c cVarF = f();
                long j13 = this.f21798e;
                cVar.f36112d = j13;
                cVar.f19882f = cVarF;
                cVar.f19883g = j13;
                return cVar;
            }
        }
        return null;
    }

    @Override // h4.i
    public final boolean i() {
        return this.f21740o != this.f21741p;
    }

    public final ArrayList j() {
        ArrayList arrayList = this.f21738m;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        int iMin = 2;
        for (int i11 = 0; i11 < size; i11++) {
            m2.b bVarC = ((b) arrayList.get(i11)).c(IntCompanionObject.MIN_VALUE);
            arrayList2.add(bVarC);
            if (bVarC != null) {
                iMin = Math.min(iMin, bVarC.f28302i);
            }
        }
        ArrayList arrayList3 = new ArrayList(size);
        for (int i12 = 0; i12 < size; i12++) {
            m2.b bVarC2 = (m2.b) arrayList2.get(i12);
            if (bVarC2 != null) {
                if (bVarC2.f28302i != iMin) {
                    bVarC2 = ((b) arrayList.get(i12)).c(iMin);
                    bVarC2.getClass();
                }
                arrayList3.add(bVarC2);
            }
        }
        return arrayList3;
    }

    public final void k() {
        b bVar = this.f21739n;
        bVar.f21731g = this.f21742q;
        bVar.f21725a.clear();
        bVar.f21726b.clear();
        bVar.f21727c.setLength(0);
        bVar.f21728d = 15;
        bVar.f21729e = 0;
        bVar.f21730f = 0;
        ArrayList arrayList = this.f21738m;
        arrayList.clear();
        arrayList.add(this.f21739n);
    }

    public final void l(int i11) {
        int i12 = this.f21742q;
        if (i12 == i11) {
            return;
        }
        this.f21742q = i11;
        if (i11 == 3) {
            int i13 = 0;
            while (true) {
                ArrayList arrayList = this.f21738m;
                if (i13 >= arrayList.size()) {
                    break;
                }
                ((b) arrayList.get(i13)).f21731g = i11;
                i13++;
            }
        } else {
            k();
            if (i12 == 3 || i11 == 1 || i11 == 0) {
                this.f21740o = Collections.EMPTY_LIST;
            }
        }
    }

    @Override // h4.i, q2.c
    public final void release() {
    }
}
