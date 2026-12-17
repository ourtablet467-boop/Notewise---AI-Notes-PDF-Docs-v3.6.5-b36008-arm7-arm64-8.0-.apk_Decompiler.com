package s8;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class s extends e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f39140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f39141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a0 f39142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f39143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f39144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f39145f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f39146g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i0 f39147h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b0 f39148i;

    public s(long j11, Integer num, a0 a0Var, long j12, byte[] bArr, String str, long j13, i0 i0Var, b0 b0Var) {
        this.f39140a = j11;
        this.f39141b = num;
        this.f39142c = a0Var;
        this.f39143d = j12;
        this.f39144e = bArr;
        this.f39145f = str;
        this.f39146g = j13;
        this.f39147h = i0Var;
        this.f39148i = b0Var;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0049  */
    /* JADX WARN: Code duplicated, block: B:22:0x004c  */
    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0056  */
    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    /* JADX WARN: Code duplicated, block: B:30:0x0068  */
    /* JADX WARN: Code duplicated, block: B:31:0x0070  */
    /* JADX WARN: Code duplicated, block: B:34:0x007e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0084  */
    /* JADX WARN: Code duplicated, block: B:38:0x0087  */
    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    /* JADX WARN: Code duplicated, block: B:41:0x0091  */
    /* JADX WARN: Code duplicated, block: B:44:0x009d  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c3  */
    public final boolean equals(Object obj) {
        a0 a0Var;
        byte[] bArr;
        String str;
        i0 i0Var;
        b0 b0Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof e0) {
            e0 e0Var = (e0) obj;
            s sVar = (s) e0Var;
            b0 b0Var2 = sVar.f39148i;
            i0 i0Var2 = sVar.f39147h;
            String str2 = sVar.f39145f;
            a0 a0Var2 = sVar.f39142c;
            Integer num = sVar.f39141b;
            if (this.f39140a == sVar.f39140a) {
                Integer num2 = this.f39141b;
                if (num2 == null) {
                    if (num == null) {
                        a0Var = this.f39142c;
                        if (a0Var == null) {
                            if (a0Var2 == null) {
                                if (this.f39143d == sVar.f39143d) {
                                    if (e0Var instanceof s) {
                                        bArr = ((s) e0Var).f39144e;
                                    } else {
                                        bArr = sVar.f39144e;
                                    }
                                    if (Arrays.equals(this.f39144e, bArr)) {
                                        str = this.f39145f;
                                        if (str == null) {
                                            if (str2 == null) {
                                                if (this.f39146g == sVar.f39146g) {
                                                    i0Var = this.f39147h;
                                                    if (i0Var == null) {
                                                        if (i0Var2 == null) {
                                                            b0Var = this.f39148i;
                                                            if (b0Var == null) {
                                                                if (b0Var2 == null) {
                                                                    return true;
                                                                }
                                                            } else if (b0Var.equals(b0Var2)) {
                                                                return true;
                                                            }
                                                        }
                                                    } else if (i0Var.equals(i0Var2)) {
                                                        b0Var = this.f39148i;
                                                        if (b0Var == null) {
                                                            if (b0Var2 == null) {
                                                                return true;
                                                            }
                                                        } else if (b0Var.equals(b0Var2)) {
                                                            return true;
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (str.equals(str2)) {
                                            if (this.f39146g == sVar.f39146g) {
                                                i0Var = this.f39147h;
                                                if (i0Var == null) {
                                                    if (i0Var2 == null) {
                                                        b0Var = this.f39148i;
                                                        if (b0Var == null) {
                                                            if (b0Var2 == null) {
                                                                return true;
                                                            }
                                                        } else if (b0Var.equals(b0Var2)) {
                                                            return true;
                                                        }
                                                    }
                                                } else if (i0Var.equals(i0Var2)) {
                                                    b0Var = this.f39148i;
                                                    if (b0Var == null) {
                                                        if (b0Var2 == null) {
                                                            return true;
                                                        }
                                                    } else if (b0Var.equals(b0Var2)) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (a0Var.equals(a0Var2)) {
                            if (this.f39143d == sVar.f39143d) {
                                if (e0Var instanceof s) {
                                    bArr = ((s) e0Var).f39144e;
                                } else {
                                    bArr = sVar.f39144e;
                                }
                                if (Arrays.equals(this.f39144e, bArr)) {
                                    str = this.f39145f;
                                    if (str == null) {
                                        if (str2 == null) {
                                            if (this.f39146g == sVar.f39146g) {
                                                i0Var = this.f39147h;
                                                if (i0Var == null) {
                                                    if (i0Var2 == null) {
                                                        b0Var = this.f39148i;
                                                        if (b0Var == null) {
                                                            if (b0Var2 == null) {
                                                                return true;
                                                            }
                                                        } else if (b0Var.equals(b0Var2)) {
                                                            return true;
                                                        }
                                                    }
                                                } else if (i0Var.equals(i0Var2)) {
                                                    b0Var = this.f39148i;
                                                    if (b0Var == null) {
                                                        if (b0Var2 == null) {
                                                            return true;
                                                        }
                                                    } else if (b0Var.equals(b0Var2)) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    } else if (str.equals(str2)) {
                                        if (this.f39146g == sVar.f39146g) {
                                            i0Var = this.f39147h;
                                            if (i0Var == null) {
                                                if (i0Var2 == null) {
                                                    b0Var = this.f39148i;
                                                    if (b0Var == null) {
                                                        if (b0Var2 == null) {
                                                            return true;
                                                        }
                                                    } else if (b0Var.equals(b0Var2)) {
                                                        return true;
                                                    }
                                                }
                                            } else if (i0Var.equals(i0Var2)) {
                                                b0Var = this.f39148i;
                                                if (b0Var == null) {
                                                    if (b0Var2 == null) {
                                                        return true;
                                                    }
                                                } else if (b0Var.equals(b0Var2)) {
                                                    return true;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (num2.equals(num)) {
                    a0Var = this.f39142c;
                    if (a0Var == null) {
                        if (a0Var2 == null) {
                            if (this.f39143d == sVar.f39143d) {
                                if (e0Var instanceof s) {
                                    bArr = ((s) e0Var).f39144e;
                                } else {
                                    bArr = sVar.f39144e;
                                }
                                if (Arrays.equals(this.f39144e, bArr)) {
                                    str = this.f39145f;
                                    if (str == null) {
                                        if (str2 == null) {
                                            if (this.f39146g == sVar.f39146g) {
                                                i0Var = this.f39147h;
                                                if (i0Var == null) {
                                                    if (i0Var2 == null) {
                                                        b0Var = this.f39148i;
                                                        if (b0Var == null) {
                                                            if (b0Var2 == null) {
                                                                return true;
                                                            }
                                                        } else if (b0Var.equals(b0Var2)) {
                                                            return true;
                                                        }
                                                    }
                                                } else if (i0Var.equals(i0Var2)) {
                                                    b0Var = this.f39148i;
                                                    if (b0Var == null) {
                                                        if (b0Var2 == null) {
                                                            return true;
                                                        }
                                                    } else if (b0Var.equals(b0Var2)) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    } else if (str.equals(str2)) {
                                        if (this.f39146g == sVar.f39146g) {
                                            i0Var = this.f39147h;
                                            if (i0Var == null) {
                                                if (i0Var2 == null) {
                                                    b0Var = this.f39148i;
                                                    if (b0Var == null) {
                                                        if (b0Var2 == null) {
                                                            return true;
                                                        }
                                                    } else if (b0Var.equals(b0Var2)) {
                                                        return true;
                                                    }
                                                }
                                            } else if (i0Var.equals(i0Var2)) {
                                                b0Var = this.f39148i;
                                                if (b0Var == null) {
                                                    if (b0Var2 == null) {
                                                        return true;
                                                    }
                                                } else if (b0Var.equals(b0Var2)) {
                                                    return true;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (a0Var.equals(a0Var2)) {
                        if (this.f39143d == sVar.f39143d) {
                            if (e0Var instanceof s) {
                                bArr = ((s) e0Var).f39144e;
                            } else {
                                bArr = sVar.f39144e;
                            }
                            if (Arrays.equals(this.f39144e, bArr)) {
                                str = this.f39145f;
                                if (str == null) {
                                    if (str2 == null) {
                                        if (this.f39146g == sVar.f39146g) {
                                            i0Var = this.f39147h;
                                            if (i0Var == null) {
                                                if (i0Var2 == null) {
                                                    b0Var = this.f39148i;
                                                    if (b0Var == null) {
                                                        if (b0Var2 == null) {
                                                            return true;
                                                        }
                                                    } else if (b0Var.equals(b0Var2)) {
                                                        return true;
                                                    }
                                                }
                                            } else if (i0Var.equals(i0Var2)) {
                                                b0Var = this.f39148i;
                                                if (b0Var == null) {
                                                    if (b0Var2 == null) {
                                                        return true;
                                                    }
                                                } else if (b0Var.equals(b0Var2)) {
                                                    return true;
                                                }
                                            }
                                        }
                                    }
                                } else if (str.equals(str2)) {
                                    if (this.f39146g == sVar.f39146g) {
                                        i0Var = this.f39147h;
                                        if (i0Var == null) {
                                            if (i0Var2 == null) {
                                                b0Var = this.f39148i;
                                                if (b0Var == null) {
                                                    if (b0Var2 == null) {
                                                        return true;
                                                    }
                                                } else if (b0Var.equals(b0Var2)) {
                                                    return true;
                                                }
                                            }
                                        } else if (i0Var.equals(i0Var2)) {
                                            b0Var = this.f39148i;
                                            if (b0Var == null) {
                                                if (b0Var2 == null) {
                                                    return true;
                                                }
                                            } else if (b0Var.equals(b0Var2)) {
                                                return true;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        long j11 = this.f39140a;
        int i11 = (((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003;
        int iHashCode = 0;
        Integer num = this.f39141b;
        int iHashCode2 = (i11 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        a0 a0Var = this.f39142c;
        int iHashCode3 = (iHashCode2 ^ (a0Var == null ? 0 : a0Var.hashCode())) * 1000003;
        long j12 = this.f39143d;
        int iHashCode4 = (((iHashCode3 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f39144e)) * 1000003;
        String str = this.f39145f;
        int iHashCode5 = (iHashCode4 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j13 = this.f39146g;
        int i12 = (iHashCode5 ^ ((int) (j13 ^ (j13 >>> 32)))) * 1000003;
        i0 i0Var = this.f39147h;
        int iHashCode6 = (i12 ^ (i0Var == null ? 0 : i0Var.hashCode())) * 1000003;
        b0 b0Var = this.f39148i;
        if (b0Var != null) {
            iHashCode = b0Var.hashCode();
        }
        return iHashCode6 ^ iHashCode;
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.f39140a + ", eventCode=" + this.f39141b + ", complianceData=" + this.f39142c + ", eventUptimeMs=" + this.f39143d + ", sourceExtension=" + Arrays.toString(this.f39144e) + ", sourceExtensionJsonProto3=" + this.f39145f + ", timezoneOffsetSeconds=" + this.f39146g + ", networkConnectionInfo=" + this.f39147h + ", experimentIds=" + this.f39148i + "}";
    }
}
