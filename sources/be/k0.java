package be;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k0 extends t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f2868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f2869e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f2870f;

    public k0(String str, String str2, String str3, String str4, String str5, String str6) {
        this.f2865a = str;
        this.f2866b = str2;
        this.f2867c = str3;
        this.f2868d = str4;
        this.f2869e = str5;
        this.f2870f = str6;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    /* JADX WARN: Code duplicated, block: B:25:0x005b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    /* JADX WARN: Code duplicated, block: B:30:0x0069  */
    /* JADX WARN: Code duplicated, block: B:32:0x006c  */
    /* JADX WARN: Code duplicated, block: B:33:0x006e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0076  */
    /* JADX WARN: Code duplicated, block: B:38:0x007c  */
    /* JADX WARN: Code duplicated, block: B:40:0x007f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0081  */
    /* JADX WARN: Code duplicated, block: B:43:0x0089  */
    public final boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof t1) {
            k0 k0Var = (k0) ((t1) obj);
            String str4 = k0Var.f2870f;
            String str5 = k0Var.f2869e;
            String str6 = k0Var.f2868d;
            String str7 = k0Var.f2867c;
            if (this.f2865a.equals(k0Var.f2865a) && this.f2866b.equals(k0Var.f2866b)) {
                String str8 = this.f2867c;
                if (str8 == null) {
                    if (str7 == null) {
                        str = this.f2868d;
                        if (str == null) {
                            if (str6 == null) {
                                str2 = this.f2869e;
                                if (str2 == null) {
                                    if (str5 == null) {
                                        str3 = this.f2870f;
                                        if (str3 == null) {
                                            if (str4 == null) {
                                                return true;
                                            }
                                        } else if (str3.equals(str4)) {
                                            return true;
                                        }
                                    }
                                } else if (str2.equals(str5)) {
                                    str3 = this.f2870f;
                                    if (str3 == null) {
                                        if (str4 == null) {
                                            return true;
                                        }
                                    } else if (str3.equals(str4)) {
                                        return true;
                                    }
                                }
                            }
                        } else if (str.equals(str6)) {
                            str2 = this.f2869e;
                            if (str2 == null) {
                                if (str5 == null) {
                                    str3 = this.f2870f;
                                    if (str3 == null) {
                                        if (str4 == null) {
                                            return true;
                                        }
                                    } else if (str3.equals(str4)) {
                                        return true;
                                    }
                                }
                            } else if (str2.equals(str5)) {
                                str3 = this.f2870f;
                                if (str3 == null) {
                                    if (str4 == null) {
                                        return true;
                                    }
                                } else if (str3.equals(str4)) {
                                    return true;
                                }
                            }
                        }
                    }
                } else if (str8.equals(str7)) {
                    str = this.f2868d;
                    if (str == null) {
                        if (str6 == null) {
                            str2 = this.f2869e;
                            if (str2 == null) {
                                if (str5 == null) {
                                    str3 = this.f2870f;
                                    if (str3 == null) {
                                        if (str4 == null) {
                                            return true;
                                        }
                                    } else if (str3.equals(str4)) {
                                        return true;
                                    }
                                }
                            } else if (str2.equals(str5)) {
                                str3 = this.f2870f;
                                if (str3 == null) {
                                    if (str4 == null) {
                                        return true;
                                    }
                                } else if (str3.equals(str4)) {
                                    return true;
                                }
                            }
                        }
                    } else if (str.equals(str6)) {
                        str2 = this.f2869e;
                        if (str2 == null) {
                            if (str5 == null) {
                                str3 = this.f2870f;
                                if (str3 == null) {
                                    if (str4 == null) {
                                        return true;
                                    }
                                } else if (str3.equals(str4)) {
                                    return true;
                                }
                            }
                        } else if (str2.equals(str5)) {
                            str3 = this.f2870f;
                            if (str3 == null) {
                                if (str4 == null) {
                                    return true;
                                }
                            } else if (str3.equals(str4)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((this.f2865a.hashCode() ^ 1000003) * 1000003) ^ this.f2866b.hashCode()) * 1000003;
        int iHashCode2 = 0;
        String str = this.f2867c;
        int iHashCode3 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * (-721379959);
        String str2 = this.f2868d;
        int iHashCode4 = (iHashCode3 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f2869e;
        int iHashCode5 = (iHashCode4 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f2870f;
        if (str4 != null) {
            iHashCode2 = str4.hashCode();
        }
        return iHashCode5 ^ iHashCode2;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Application{identifier=");
        sb2.append(this.f2865a);
        sb2.append(", version=");
        sb2.append(this.f2866b);
        sb2.append(", displayVersion=");
        sb2.append(this.f2867c);
        sb2.append(", organization=null, installationUuid=");
        sb2.append(this.f2868d);
        sb2.append(", developmentPlatform=");
        sb2.append(this.f2869e);
        sb2.append(", developmentPlatformVersion=");
        return a2.b.k(sb2, this.f2870f, "}");
    }
}
