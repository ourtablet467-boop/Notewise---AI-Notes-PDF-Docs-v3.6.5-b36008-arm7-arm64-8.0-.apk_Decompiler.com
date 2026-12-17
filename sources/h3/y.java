package h3;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.Surface;
import com.huawei.hms.support.api.entity.common.CommonConstant;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f21703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f21704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f21705c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f21706d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f21709g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f21712j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f21714m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f21715n;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21707e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f21708f = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f21710h = -9223372036854775807L;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f21711i = -9223372036854775807L;
    public float k = 1.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public n2.y f21713l = n2.y.f29746a;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f21716o = true;

    public y(Context context, k kVar, long j11) {
        this.f21703a = kVar;
        this.f21705c = j11;
        this.f21704b = new d0(context);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:103:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:105:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:106:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:107:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:110:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:113:0x020c  */
    /* JADX WARN: Code duplicated, block: B:114:0x020e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0212  */
    /* JADX WARN: Code duplicated, block: B:119:0x0226  */
    /* JADX WARN: Code duplicated, block: B:126:0x023f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0242  */
    /* JADX WARN: Code duplicated, block: B:130:0x025a  */
    /* JADX WARN: Code duplicated, block: B:132:0x0264  */
    /* JADX WARN: Code duplicated, block: B:134:0x026c  */
    /* JADX WARN: Code duplicated, block: B:135:0x026f  */
    /* JADX WARN: Code duplicated, block: B:137:0x0273  */
    /* JADX WARN: Code duplicated, block: B:139:0x0277  */
    /* JADX WARN: Code duplicated, block: B:140:0x027e  */
    /* JADX WARN: Code duplicated, block: B:144:0x028e  */
    /* JADX WARN: Code duplicated, block: B:151:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:156:0x02be  */
    /* JADX WARN: Code duplicated, block: B:160:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:162:0x02cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:164:0x02d0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:165:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:168:0x02d9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:170:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0084  */
    /* JADX WARN: Code duplicated, block: B:91:0x018a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:92:0x018b  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ad  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final int a(long j11, long j12, long j13, long j14, boolean z5, boolean z11, d4.b bVar) {
        long j15;
        long j16;
        long j17;
        int i11;
        int i12;
        boolean z12;
        d0 d0Var;
        long j18;
        int i13;
        long j19;
        a0 a0Var;
        long j21;
        boolean z13;
        long j22;
        int i14;
        long j23;
        long j24;
        long j25;
        long j26;
        long j27;
        long j28;
        long jAbs;
        long j29;
        long j31;
        long j32;
        long j33;
        float f10;
        float f11;
        long j34;
        f fVar;
        long j35;
        e eVar;
        long j36;
        bVar.f16403a = -9223372036854775807L;
        bVar.f16404b = -9223372036854775807L;
        if (this.f21706d && this.f21708f == -9223372036854775807L) {
            this.f21708f = j12;
        }
        if (this.f21710h != j11) {
            d0 d0Var2 = this.f21704b;
            j15 = -9223372036854775807L;
            long j37 = d0Var2.f21578n;
            if (j37 != -1) {
                d0Var2.f21581q = j37;
                d0Var2.f21582r = d0Var2.f21579o;
                d0Var2.f21583s = d0Var2.f21580p;
                d0Var2.k = d0Var2.f21576l;
            }
            d0Var2.f21577m++;
            f fVar2 = d0Var2.f21566a;
            j16 = 1000;
            long j38 = j11 * 1000;
            fVar2.f21603a.b(j38);
            if (fVar2.f21603a.a()) {
                fVar2.f21605c = false;
                j17 = 0;
            } else {
                j17 = 0;
                if (fVar2.f21606d != -9223372036854775807L) {
                    if (fVar2.f21605c) {
                        e eVar2 = fVar2.f21604b;
                        long j39 = eVar2.f21587d;
                        if (j39 == 0 ? false : eVar2.f21590g[(int) ((j39 - 1) % 15)]) {
                            fVar2.f21604b.c();
                            fVar2.f21604b.b(fVar2.f21606d);
                        }
                    } else {
                        fVar2.f21604b.c();
                        fVar2.f21604b.b(fVar2.f21606d);
                    }
                    fVar2.f21605c = true;
                    fVar2.f21604b.b(j38);
                }
            }
            if (fVar2.f21605c && fVar2.f21604b.a()) {
                e eVar3 = fVar2.f21603a;
                fVar2.f21603a = fVar2.f21604b;
                fVar2.f21604b = eVar3;
                fVar2.f21605c = false;
            }
            fVar2.f21606d = j38;
            fVar2.f21607e = fVar2.f21603a.a() ? 0 : fVar2.f21607e + 1;
            d0Var2.c();
            this.f21710h = j11;
        } else {
            j15 = -9223372036854775807L;
            j16 = 1000;
            j17 = 0;
        }
        long jK = (long) ((j11 - j12) / ((double) this.k));
        if (this.f21706d) {
            this.f21713l.getClass();
            jK -= n2.d0.K(SystemClock.elapsedRealtime()) - j13;
        }
        bVar.f16403a = jK;
        if (!z5 || z11) {
            if (this.f21714m || !this.f21716o) {
                if (!this.f21716o) {
                    this.f21715n = true;
                }
                int i15 = 2;
                if (this.f21711i == j15 || this.f21712j) {
                    int i16 = this.f21707e;
                    if (i16 != 0) {
                        if (i16 == 1) {
                            i11 = 3;
                            i12 = 5;
                        } else if (i16 == 2) {
                            i11 = 3;
                            i12 = 5;
                            if (j12 >= j14) {
                            }
                        } else {
                            if (i16 != 3) {
                                throw new IllegalStateException();
                            }
                            this.f21713l.getClass();
                            i11 = 3;
                            i12 = 5;
                            long jK2 = n2.d0.K(SystemClock.elapsedRealtime()) - this.f21709g;
                            if (this.f21706d) {
                                long j40 = this.f21708f;
                                if (j40 == j15 || j40 == j12 || jK >= -30000 || jK2 <= 100000) {
                                }
                            }
                        }
                        z12 = true;
                    } else {
                        i11 = 3;
                        i12 = 5;
                        z12 = this.f21706d;
                    }
                    if (z12) {
                        return 0;
                    }
                    if (this.f21706d && j12 != this.f21708f) {
                        this.f21713l.getClass();
                        long jNanoTime = System.nanoTime();
                        d0Var = this.f21704b;
                        j18 = (bVar.f16403a * j16) + jNanoTime;
                        if (d0Var.f21581q != -1) {
                            if (d0Var.f21566a.f21603a.a()) {
                                fVar = d0Var.f21566a;
                                if (fVar.f21603a.a()) {
                                    eVar = fVar.f21603a;
                                    j19 = -30000;
                                    j36 = eVar.f21588e;
                                    i13 = 1;
                                    if (j36 == j17) {
                                        j35 = j17;
                                    } else {
                                        j35 = eVar.f21589f / j36;
                                    }
                                } else {
                                    i13 = 1;
                                    j19 = -30000;
                                    j35 = j15;
                                }
                                f10 = (d0Var.f21577m - d0Var.f21581q) * j35;
                                f11 = d0Var.f21574i;
                            } else {
                                i13 = 1;
                                j19 = -30000;
                                f10 = (j11 - d0Var.f21583s) * j16;
                                f11 = d0Var.f21574i;
                            }
                            j34 = d0Var.f21582r + ((long) (f10 / f11));
                            if (Math.abs(j18 - j34) <= 20000000) {
                                j18 = j34;
                            } else {
                                d0Var.b();
                            }
                        } else {
                            i13 = 1;
                            j19 = -30000;
                            i15 = 2;
                        }
                        d0Var.f21578n = d0Var.f21577m;
                        d0Var.f21579o = j18;
                        d0Var.f21580p = j11;
                        a0Var = d0Var.f21568c;
                        if (a0Var != null) {
                            j23 = a0Var.f21549d;
                            j24 = d0Var.f21568c.f21550e;
                            if (j23 != j15 && j24 != j15) {
                                j25 = (((j18 - j23) / j24) * j24) + j23;
                                if (j18 <= j25) {
                                    j26 = j25 - j24;
                                } else {
                                    j25 += j24;
                                    j26 = j25;
                                }
                                j27 = j25 - j18;
                                j28 = j18 - j26;
                                jAbs = Math.abs(j27 - j28);
                                if (jAbs < j24 / 2) {
                                    j31 = j24;
                                    j32 = j31 / 4;
                                    if (jAbs < j32) {
                                        j29 = j26;
                                        j33 = d0Var.k;
                                        if (j33 != j17) {
                                            d0Var.f21576l = j33;
                                        } else {
                                            if (j27 < j28) {
                                                j32 = -j32;
                                            }
                                            d0Var.f21576l = j32;
                                        }
                                    } else {
                                        j29 = j26;
                                        d0Var.f21576l = j17;
                                    }
                                } else {
                                    j29 = j26;
                                    j31 = j24;
                                    d0Var.f21576l = d0Var.k;
                                }
                                if (j27 + d0Var.f21576l >= j28) {
                                    j25 = j29;
                                }
                                j18 = j25 - ((j31 * 80) / 100);
                            }
                        }
                        bVar.f16404b = j18;
                        j21 = (j18 - jNanoTime) / j16;
                        bVar.f16403a = j21;
                        if (this.f21711i != j15 || this.f21712j) {
                            z13 = 0;
                        } else {
                            z13 = i13;
                        }
                        if (!this.f21703a.P0(j21, j12, z11, z13)) {
                            j22 = bVar.f16403a;
                            if (j22 < j19 || z11) {
                                i14 = 0;
                            } else {
                                i14 = i13;
                            }
                            if (i14 != 0) {
                                if (z13 != 0) {
                                    return i11;
                                }
                                return i15;
                            }
                            if (j22 > 50000) {
                                return i13;
                            }
                        }
                    }
                    return i12;
                }
                i11 = 3;
                i12 = 5;
                z12 = false;
                if (z12) {
                    return 0;
                }
                if (this.f21706d) {
                    this.f21713l.getClass();
                    long jNanoTime2 = System.nanoTime();
                    d0Var = this.f21704b;
                    j18 = (bVar.f16403a * j16) + jNanoTime2;
                    if (d0Var.f21581q != -1) {
                        if (d0Var.f21566a.f21603a.a()) {
                            fVar = d0Var.f21566a;
                            if (fVar.f21603a.a()) {
                                eVar = fVar.f21603a;
                                j19 = -30000;
                                j36 = eVar.f21588e;
                                i13 = 1;
                                if (j36 == j17) {
                                    j35 = j17;
                                } else {
                                    j35 = eVar.f21589f / j36;
                                }
                            } else {
                                i13 = 1;
                                j19 = -30000;
                                j35 = j15;
                            }
                            f10 = (d0Var.f21577m - d0Var.f21581q) * j35;
                            f11 = d0Var.f21574i;
                        } else {
                            i13 = 1;
                            j19 = -30000;
                            f10 = (j11 - d0Var.f21583s) * j16;
                            f11 = d0Var.f21574i;
                        }
                        j34 = d0Var.f21582r + ((long) (f10 / f11));
                        if (Math.abs(j18 - j34) <= 20000000) {
                            j18 = j34;
                        } else {
                            d0Var.b();
                        }
                    } else {
                        i13 = 1;
                        j19 = -30000;
                        i15 = 2;
                    }
                    d0Var.f21578n = d0Var.f21577m;
                    d0Var.f21579o = j18;
                    d0Var.f21580p = j11;
                    a0Var = d0Var.f21568c;
                    if (a0Var != null) {
                        j23 = a0Var.f21549d;
                        j24 = d0Var.f21568c.f21550e;
                        if (j23 != j15) {
                            j25 = (((j18 - j23) / j24) * j24) + j23;
                            if (j18 <= j25) {
                                j26 = j25 - j24;
                            } else {
                                j25 += j24;
                                j26 = j25;
                            }
                            j27 = j25 - j18;
                            j28 = j18 - j26;
                            jAbs = Math.abs(j27 - j28);
                            if (jAbs < j24 / 2) {
                                j31 = j24;
                                j32 = j31 / 4;
                                if (jAbs < j32) {
                                    j29 = j26;
                                    j33 = d0Var.k;
                                    if (j33 != j17) {
                                        d0Var.f21576l = j33;
                                    } else {
                                        if (j27 < j28) {
                                            j32 = -j32;
                                        }
                                        d0Var.f21576l = j32;
                                    }
                                } else {
                                    j29 = j26;
                                    d0Var.f21576l = j17;
                                }
                            } else {
                                j29 = j26;
                                j31 = j24;
                                d0Var.f21576l = d0Var.k;
                            }
                            if (j27 + d0Var.f21576l >= j28) {
                                j25 = j29;
                            }
                            j18 = j25 - ((j31 * 80) / 100);
                        }
                    }
                    bVar.f16404b = j18;
                    j21 = (j18 - jNanoTime2) / j16;
                    bVar.f16403a = j21;
                    if (this.f21711i != j15) {
                        z13 = 0;
                    } else {
                        z13 = 0;
                    }
                    if (!this.f21703a.P0(j21, j12, z11, z13)) {
                        j22 = bVar.f16403a;
                        if (j22 < j19) {
                            i14 = 0;
                        } else {
                            i14 = 0;
                        }
                        if (i14 != 0) {
                            if (z13 != 0) {
                                return i11;
                            }
                            return i15;
                        }
                        if (j22 > 50000) {
                            return i13;
                        }
                    }
                }
                return i12;
            }
            if (!this.f21703a.P0(jK, j12, z11, true)) {
                if (!this.f21706d || bVar.f16403a >= 30000) {
                    this.f21715n = true;
                    return 5;
                }
            }
            return 4;
        }
        return 3;
    }

    public final boolean b(boolean z5) {
        if (!z5 || (this.f21707e != 3 && (!this.f21715n || (this.f21714m && this.f21716o)))) {
            if (this.f21711i == -9223372036854775807L) {
                return false;
            }
            this.f21713l.getClass();
            if (SystemClock.elapsedRealtime() < this.f21711i) {
                return true;
            }
            this.f21711i = -9223372036854775807L;
            return false;
        }
        this.f21711i = -9223372036854775807L;
        return true;
    }

    public final void c(boolean z5) {
        long jElapsedRealtime;
        this.f21712j = z5;
        long j11 = this.f21705c;
        if (j11 > 0) {
            this.f21713l.getClass();
            jElapsedRealtime = SystemClock.elapsedRealtime() + j11;
        } else {
            jElapsedRealtime = -9223372036854775807L;
        }
        this.f21711i = jElapsedRealtime;
    }

    public final void d() {
        this.f21706d = true;
        this.f21713l.getClass();
        this.f21709g = n2.d0.K(SystemClock.elapsedRealtime());
        d0 d0Var = this.f21704b;
        d0Var.f21569d = true;
        d0Var.b();
        DisplayManager displayManager = (DisplayManager) d0Var.f21567b.getSystemService(CommonConstant.ReqAccessTokenParam.DISPLAY_LABEL);
        a0 c0Var = null;
        if (displayManager != null) {
            try {
                Choreographer choreographer = Choreographer.getInstance();
                c0Var = Build.VERSION.SDK_INT >= 33 ? new c0(choreographer, displayManager) : new b0(choreographer, displayManager);
            } catch (RuntimeException e10) {
                n2.a.v("Vsync sampling disabled due to platform error", e10);
            }
        }
        d0Var.f21568c = c0Var;
        if (c0Var != null) {
            c0Var.a();
        }
        d0Var.d(false);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void e(int i11) {
        if (i11 == 0) {
            this.f21707e = 1;
        } else if (i11 == 1) {
            this.f21707e = 0;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException();
            }
            this.f21707e = Math.min(this.f21707e, 2);
        }
        this.f21704b.b();
    }

    public final void f(float f10) {
        d0 d0Var = this.f21704b;
        d0Var.f21571f = f10;
        f fVar = d0Var.f21566a;
        fVar.f21603a.c();
        fVar.f21604b.c();
        fVar.f21605c = false;
        fVar.f21606d = -9223372036854775807L;
        fVar.f21607e = 0;
        d0Var.c();
    }

    public final void g(Surface surface) {
        this.f21714m = surface != null;
        this.f21715n = false;
        d0 d0Var = this.f21704b;
        if (d0Var.f21570e != surface) {
            d0Var.a();
            d0Var.f21570e = surface;
            d0Var.d(true);
        }
        this.f21707e = Math.min(this.f21707e, 1);
    }

    public final void h(float f10) {
        tc.b.e(f10 > 0.0f);
        if (f10 == this.k) {
            return;
        }
        this.k = f10;
        d0 d0Var = this.f21704b;
        d0Var.f21574i = f10;
        d0Var.d(false);
    }
}
