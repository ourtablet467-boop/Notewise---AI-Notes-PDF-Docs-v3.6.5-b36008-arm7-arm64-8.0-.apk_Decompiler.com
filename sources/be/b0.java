package be;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b0 extends m2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2719d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f2720e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f2721f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f2722g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f2723h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f2724i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f2725j;
    public final l2 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final r1 f2726l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final o1 f2727m;

    public b0(String str, String str2, int i11, String str3, String str4, String str5, String str6, String str7, String str8, l2 l2Var, r1 r1Var, o1 o1Var) {
        this.f2717b = str;
        this.f2718c = str2;
        this.f2719d = i11;
        this.f2720e = str3;
        this.f2721f = str4;
        this.f2722g = str5;
        this.f2723h = str6;
        this.f2724i = str7;
        this.f2725j = str8;
        this.k = l2Var;
        this.f2726l = r1Var;
        this.f2727m = o1Var;
    }

    public final a0 a() {
        a0 a0Var = new a0();
        a0Var.f2689a = this.f2717b;
        a0Var.f2690b = this.f2718c;
        a0Var.f2691c = this.f2719d;
        a0Var.f2692d = this.f2720e;
        a0Var.f2693e = this.f2721f;
        a0Var.f2694f = this.f2722g;
        a0Var.f2695g = this.f2723h;
        a0Var.f2696h = this.f2724i;
        a0Var.f2697i = this.f2725j;
        a0Var.f2698j = this.k;
        a0Var.k = this.f2726l;
        a0Var.f2699l = this.f2727m;
        a0Var.f2700m = (byte) 1;
        return a0Var;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0073  */
    /* JADX WARN: Code duplicated, block: B:28:0x0076  */
    /* JADX WARN: Code duplicated, block: B:29:0x0078  */
    /* JADX WARN: Code duplicated, block: B:31:0x0080  */
    /* JADX WARN: Code duplicated, block: B:34:0x0086  */
    /* JADX WARN: Code duplicated, block: B:36:0x0089  */
    /* JADX WARN: Code duplicated, block: B:37:0x008b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0093  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:57:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00db  */
    /* JADX WARN: Code duplicated, block: B:64:0x00de  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e8  */
    public final boolean equals(Object obj) {
        String str;
        String str2;
        l2 l2Var;
        r1 r1Var;
        o1 o1Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof m2) {
            b0 b0Var = (b0) ((m2) obj);
            o1 o1Var2 = b0Var.f2727m;
            r1 r1Var2 = b0Var.f2726l;
            l2 l2Var2 = b0Var.k;
            String str3 = b0Var.f2723h;
            String str4 = b0Var.f2722g;
            String str5 = b0Var.f2721f;
            if (this.f2717b.equals(b0Var.f2717b) && this.f2718c.equals(b0Var.f2718c) && this.f2719d == b0Var.f2719d && this.f2720e.equals(b0Var.f2720e)) {
                String str6 = this.f2721f;
                if (str6 == null) {
                    if (str5 == null) {
                        str = this.f2722g;
                        if (str == null) {
                            if (str4 == null) {
                                str2 = this.f2723h;
                                if (str2 == null) {
                                    if (str3 == null) {
                                        if (this.f2724i.equals(b0Var.f2724i) && this.f2725j.equals(b0Var.f2725j)) {
                                            l2Var = this.k;
                                            if (l2Var == null) {
                                                if (l2Var2 == null) {
                                                    r1Var = this.f2726l;
                                                    if (r1Var == null) {
                                                        if (r1Var2 == null) {
                                                            o1Var = this.f2727m;
                                                            if (o1Var == null) {
                                                                if (o1Var2 == null) {
                                                                    return true;
                                                                }
                                                            } else if (o1Var.equals(o1Var2)) {
                                                                return true;
                                                            }
                                                        }
                                                    } else if (r1Var.equals(r1Var2)) {
                                                        o1Var = this.f2727m;
                                                        if (o1Var == null) {
                                                            if (o1Var2 == null) {
                                                                return true;
                                                            }
                                                        } else if (o1Var.equals(o1Var2)) {
                                                            return true;
                                                        }
                                                    }
                                                }
                                            } else if (l2Var.equals(l2Var2)) {
                                                r1Var = this.f2726l;
                                                if (r1Var == null) {
                                                    if (r1Var2 == null) {
                                                        o1Var = this.f2727m;
                                                        if (o1Var == null) {
                                                            if (o1Var2 == null) {
                                                                return true;
                                                            }
                                                        } else if (o1Var.equals(o1Var2)) {
                                                            return true;
                                                        }
                                                    }
                                                } else if (r1Var.equals(r1Var2)) {
                                                    o1Var = this.f2727m;
                                                    if (o1Var == null) {
                                                        if (o1Var2 == null) {
                                                            return true;
                                                        }
                                                    } else if (o1Var.equals(o1Var2)) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else if (str2.equals(str3)) {
                                    if (this.f2724i.equals(b0Var.f2724i)) {
                                        l2Var = this.k;
                                        if (l2Var == null) {
                                            if (l2Var2 == null) {
                                                r1Var = this.f2726l;
                                                if (r1Var == null) {
                                                    if (r1Var2 == null) {
                                                        o1Var = this.f2727m;
                                                        if (o1Var == null) {
                                                            if (o1Var2 == null) {
                                                                return true;
                                                            }
                                                        } else if (o1Var.equals(o1Var2)) {
                                                            return true;
                                                        }
                                                    }
                                                } else if (r1Var.equals(r1Var2)) {
                                                    o1Var = this.f2727m;
                                                    if (o1Var == null) {
                                                        if (o1Var2 == null) {
                                                            return true;
                                                        }
                                                    } else if (o1Var.equals(o1Var2)) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        } else if (l2Var.equals(l2Var2)) {
                                            r1Var = this.f2726l;
                                            if (r1Var == null) {
                                                if (r1Var2 == null) {
                                                    o1Var = this.f2727m;
                                                    if (o1Var == null) {
                                                        if (o1Var2 == null) {
                                                            return true;
                                                        }
                                                    } else if (o1Var.equals(o1Var2)) {
                                                        return true;
                                                    }
                                                }
                                            } else if (r1Var.equals(r1Var2)) {
                                                o1Var = this.f2727m;
                                                if (o1Var == null) {
                                                    if (o1Var2 == null) {
                                                        return true;
                                                    }
                                                } else if (o1Var.equals(o1Var2)) {
                                                    return true;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (str.equals(str4)) {
                            str2 = this.f2723h;
                            if (str2 == null) {
                                if (str3 == null) {
                                    if (this.f2724i.equals(b0Var.f2724i)) {
                                        l2Var = this.k;
                                        if (l2Var == null) {
                                            if (l2Var2 == null) {
                                                r1Var = this.f2726l;
                                                if (r1Var == null) {
                                                    if (r1Var2 == null) {
                                                        o1Var = this.f2727m;
                                                        if (o1Var == null) {
                                                            if (o1Var2 == null) {
                                                                return true;
                                                            }
                                                        } else if (o1Var.equals(o1Var2)) {
                                                            return true;
                                                        }
                                                    }
                                                } else if (r1Var.equals(r1Var2)) {
                                                    o1Var = this.f2727m;
                                                    if (o1Var == null) {
                                                        if (o1Var2 == null) {
                                                            return true;
                                                        }
                                                    } else if (o1Var.equals(o1Var2)) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        } else if (l2Var.equals(l2Var2)) {
                                            r1Var = this.f2726l;
                                            if (r1Var == null) {
                                                if (r1Var2 == null) {
                                                    o1Var = this.f2727m;
                                                    if (o1Var == null) {
                                                        if (o1Var2 == null) {
                                                            return true;
                                                        }
                                                    } else if (o1Var.equals(o1Var2)) {
                                                        return true;
                                                    }
                                                }
                                            } else if (r1Var.equals(r1Var2)) {
                                                o1Var = this.f2727m;
                                                if (o1Var == null) {
                                                    if (o1Var2 == null) {
                                                        return true;
                                                    }
                                                } else if (o1Var.equals(o1Var2)) {
                                                    return true;
                                                }
                                            }
                                        }
                                    }
                                }
                            } else if (str2.equals(str3)) {
                                if (this.f2724i.equals(b0Var.f2724i)) {
                                    l2Var = this.k;
                                    if (l2Var == null) {
                                        if (l2Var2 == null) {
                                            r1Var = this.f2726l;
                                            if (r1Var == null) {
                                                if (r1Var2 == null) {
                                                    o1Var = this.f2727m;
                                                    if (o1Var == null) {
                                                        if (o1Var2 == null) {
                                                            return true;
                                                        }
                                                    } else if (o1Var.equals(o1Var2)) {
                                                        return true;
                                                    }
                                                }
                                            } else if (r1Var.equals(r1Var2)) {
                                                o1Var = this.f2727m;
                                                if (o1Var == null) {
                                                    if (o1Var2 == null) {
                                                        return true;
                                                    }
                                                } else if (o1Var.equals(o1Var2)) {
                                                    return true;
                                                }
                                            }
                                        }
                                    } else if (l2Var.equals(l2Var2)) {
                                        r1Var = this.f2726l;
                                        if (r1Var == null) {
                                            if (r1Var2 == null) {
                                                o1Var = this.f2727m;
                                                if (o1Var == null) {
                                                    if (o1Var2 == null) {
                                                        return true;
                                                    }
                                                } else if (o1Var.equals(o1Var2)) {
                                                    return true;
                                                }
                                            }
                                        } else if (r1Var.equals(r1Var2)) {
                                            o1Var = this.f2727m;
                                            if (o1Var == null) {
                                                if (o1Var2 == null) {
                                                    return true;
                                                }
                                            } else if (o1Var.equals(o1Var2)) {
                                                return true;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (str6.equals(str5)) {
                    str = this.f2722g;
                    if (str == null) {
                        if (str4 == null) {
                            str2 = this.f2723h;
                            if (str2 == null) {
                                if (str3 == null) {
                                    if (this.f2724i.equals(b0Var.f2724i)) {
                                        l2Var = this.k;
                                        if (l2Var == null) {
                                            if (l2Var2 == null) {
                                                r1Var = this.f2726l;
                                                if (r1Var == null) {
                                                    if (r1Var2 == null) {
                                                        o1Var = this.f2727m;
                                                        if (o1Var == null) {
                                                            if (o1Var2 == null) {
                                                                return true;
                                                            }
                                                        } else if (o1Var.equals(o1Var2)) {
                                                            return true;
                                                        }
                                                    }
                                                } else if (r1Var.equals(r1Var2)) {
                                                    o1Var = this.f2727m;
                                                    if (o1Var == null) {
                                                        if (o1Var2 == null) {
                                                            return true;
                                                        }
                                                    } else if (o1Var.equals(o1Var2)) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        } else if (l2Var.equals(l2Var2)) {
                                            r1Var = this.f2726l;
                                            if (r1Var == null) {
                                                if (r1Var2 == null) {
                                                    o1Var = this.f2727m;
                                                    if (o1Var == null) {
                                                        if (o1Var2 == null) {
                                                            return true;
                                                        }
                                                    } else if (o1Var.equals(o1Var2)) {
                                                        return true;
                                                    }
                                                }
                                            } else if (r1Var.equals(r1Var2)) {
                                                o1Var = this.f2727m;
                                                if (o1Var == null) {
                                                    if (o1Var2 == null) {
                                                        return true;
                                                    }
                                                } else if (o1Var.equals(o1Var2)) {
                                                    return true;
                                                }
                                            }
                                        }
                                    }
                                }
                            } else if (str2.equals(str3)) {
                                if (this.f2724i.equals(b0Var.f2724i)) {
                                    l2Var = this.k;
                                    if (l2Var == null) {
                                        if (l2Var2 == null) {
                                            r1Var = this.f2726l;
                                            if (r1Var == null) {
                                                if (r1Var2 == null) {
                                                    o1Var = this.f2727m;
                                                    if (o1Var == null) {
                                                        if (o1Var2 == null) {
                                                            return true;
                                                        }
                                                    } else if (o1Var.equals(o1Var2)) {
                                                        return true;
                                                    }
                                                }
                                            } else if (r1Var.equals(r1Var2)) {
                                                o1Var = this.f2727m;
                                                if (o1Var == null) {
                                                    if (o1Var2 == null) {
                                                        return true;
                                                    }
                                                } else if (o1Var.equals(o1Var2)) {
                                                    return true;
                                                }
                                            }
                                        }
                                    } else if (l2Var.equals(l2Var2)) {
                                        r1Var = this.f2726l;
                                        if (r1Var == null) {
                                            if (r1Var2 == null) {
                                                o1Var = this.f2727m;
                                                if (o1Var == null) {
                                                    if (o1Var2 == null) {
                                                        return true;
                                                    }
                                                } else if (o1Var.equals(o1Var2)) {
                                                    return true;
                                                }
                                            }
                                        } else if (r1Var.equals(r1Var2)) {
                                            o1Var = this.f2727m;
                                            if (o1Var == null) {
                                                if (o1Var2 == null) {
                                                    return true;
                                                }
                                            } else if (o1Var.equals(o1Var2)) {
                                                return true;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (str.equals(str4)) {
                        str2 = this.f2723h;
                        if (str2 == null) {
                            if (str3 == null) {
                                if (this.f2724i.equals(b0Var.f2724i)) {
                                    l2Var = this.k;
                                    if (l2Var == null) {
                                        if (l2Var2 == null) {
                                            r1Var = this.f2726l;
                                            if (r1Var == null) {
                                                if (r1Var2 == null) {
                                                    o1Var = this.f2727m;
                                                    if (o1Var == null) {
                                                        if (o1Var2 == null) {
                                                            return true;
                                                        }
                                                    } else if (o1Var.equals(o1Var2)) {
                                                        return true;
                                                    }
                                                }
                                            } else if (r1Var.equals(r1Var2)) {
                                                o1Var = this.f2727m;
                                                if (o1Var == null) {
                                                    if (o1Var2 == null) {
                                                        return true;
                                                    }
                                                } else if (o1Var.equals(o1Var2)) {
                                                    return true;
                                                }
                                            }
                                        }
                                    } else if (l2Var.equals(l2Var2)) {
                                        r1Var = this.f2726l;
                                        if (r1Var == null) {
                                            if (r1Var2 == null) {
                                                o1Var = this.f2727m;
                                                if (o1Var == null) {
                                                    if (o1Var2 == null) {
                                                        return true;
                                                    }
                                                } else if (o1Var.equals(o1Var2)) {
                                                    return true;
                                                }
                                            }
                                        } else if (r1Var.equals(r1Var2)) {
                                            o1Var = this.f2727m;
                                            if (o1Var == null) {
                                                if (o1Var2 == null) {
                                                    return true;
                                                }
                                            } else if (o1Var.equals(o1Var2)) {
                                                return true;
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (str2.equals(str3)) {
                            if (this.f2724i.equals(b0Var.f2724i)) {
                                l2Var = this.k;
                                if (l2Var == null) {
                                    if (l2Var2 == null) {
                                        r1Var = this.f2726l;
                                        if (r1Var == null) {
                                            if (r1Var2 == null) {
                                                o1Var = this.f2727m;
                                                if (o1Var == null) {
                                                    if (o1Var2 == null) {
                                                        return true;
                                                    }
                                                } else if (o1Var.equals(o1Var2)) {
                                                    return true;
                                                }
                                            }
                                        } else if (r1Var.equals(r1Var2)) {
                                            o1Var = this.f2727m;
                                            if (o1Var == null) {
                                                if (o1Var2 == null) {
                                                    return true;
                                                }
                                            } else if (o1Var.equals(o1Var2)) {
                                                return true;
                                            }
                                        }
                                    }
                                } else if (l2Var.equals(l2Var2)) {
                                    r1Var = this.f2726l;
                                    if (r1Var == null) {
                                        if (r1Var2 == null) {
                                            o1Var = this.f2727m;
                                            if (o1Var == null) {
                                                if (o1Var2 == null) {
                                                    return true;
                                                }
                                            } else if (o1Var.equals(o1Var2)) {
                                                return true;
                                            }
                                        }
                                    } else if (r1Var.equals(r1Var2)) {
                                        o1Var = this.f2727m;
                                        if (o1Var == null) {
                                            if (o1Var2 == null) {
                                                return true;
                                            }
                                        } else if (o1Var.equals(o1Var2)) {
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
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.f2717b.hashCode() ^ 1000003) * 1000003) ^ this.f2718c.hashCode()) * 1000003) ^ this.f2719d) * 1000003) ^ this.f2720e.hashCode()) * 1000003;
        int iHashCode2 = 0;
        String str = this.f2721f;
        int iHashCode3 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f2722g;
        int iHashCode4 = (iHashCode3 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f2723h;
        int iHashCode5 = (((((iHashCode4 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.f2724i.hashCode()) * 1000003) ^ this.f2725j.hashCode()) * 1000003;
        l2 l2Var = this.k;
        int iHashCode6 = (iHashCode5 ^ (l2Var == null ? 0 : l2Var.hashCode())) * 1000003;
        r1 r1Var = this.f2726l;
        int iHashCode7 = (iHashCode6 ^ (r1Var == null ? 0 : r1Var.hashCode())) * 1000003;
        o1 o1Var = this.f2727m;
        if (o1Var != null) {
            iHashCode2 = o1Var.hashCode();
        }
        return iHashCode7 ^ iHashCode2;
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.f2717b + ", gmpAppId=" + this.f2718c + ", platform=" + this.f2719d + ", installationUuid=" + this.f2720e + ", firebaseInstallationId=" + this.f2721f + ", firebaseAuthenticationToken=" + this.f2722g + ", appQualitySessionId=" + this.f2723h + ", buildVersion=" + this.f2724i + ", displayVersion=" + this.f2725j + ", session=" + this.k + ", ndkPayload=" + this.f2726l + ", appExitInfo=" + this.f2727m + "}";
    }
}
