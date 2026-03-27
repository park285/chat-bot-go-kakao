package com.kakao.talk.bubble.universal.data.model;

import My0.o;
import Py0.d;
import Qy0.T0;
import Qy0.Y0;
import Qy0.i;
import iy0.s;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: UniversalLinkData.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b.\b\u0087\b\u0018\u0000 G2\u00020\u0001:\u0002,GB[\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fBa\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0007¢\u0006\u0004\b\u001f\u0010\u001eJ\r\u0010 \u001a\u00020\u0007¢\u0006\u0004\b \u0010\u001eJ\r\u0010!\u001a\u00020\u0007¢\u0006\u0004\b!\u0010\u001eJ\r\u0010\"\u001a\u00020\u0007¢\u0006\u0004\b\"\u0010\u001eJ\u000f\u0010#\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0007¢\u0006\u0004\b%\u0010\u001eJ\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010$J\u0010\u0010'\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010*\u001a\u00020\u00072\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b,\u0010-\u0012\u0004\b1\u00102\u001a\u0004\b.\u0010$\"\u0004\b/\u00100R*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b3\u0010-\u0012\u0004\b6\u00102\u001a\u0004\b4\u0010$\"\u0004\b5\u00100R*\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b.\u0010-\u0012\u0004\b9\u00102\u001a\u0004\b7\u0010$\"\u0004\b8\u00100R*\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b:\u0010-\u0012\u0004\b<\u00102\u001a\u0004\b,\u0010$\"\u0004\b;\u00100R*\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b=\u0010>\u0012\u0004\bB\u00102\u001a\u0004\b3\u0010?\"\u0004\b@\u0010AR*\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\"\u0010-\u0012\u0004\bD\u00102\u001a\u0004\b:\u0010$\"\u0004\bC\u00100R*\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001d\u0010-\u0012\u0004\bF\u00102\u001a\u0004\b=\u0010$\"\u0004\bE\u00100¨\u0006H"}, d2 = {"Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;", "", "", "customScheme", "webSchemeMobile", "webSchemeAndroid", "actionType", "", "auth", "dialogMsg", "storeScheme", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;LQy0/T0;)V", "url", "l", "(Ljava/lang/String;)Z", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "n", "(Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "g", "()Z", "j", "h", "i", "f", "m", "()Ljava/lang/String;", "k", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "setCustomScheme", "(Ljava/lang/String;)V", "getCustomScheme$annotations", "()V", "b", "getWebSchemeMobile", "setWebSchemeMobile", "getWebSchemeMobile$annotations", "getWebSchemeAndroid", "setWebSchemeAndroid", "getWebSchemeAndroid$annotations", "d", "setActionType", "getActionType$annotations", "e", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setAuth", "(Ljava/lang/Boolean;)V", "getAuth$annotations", "setDialogMsg", "getDialogMsg$annotations", "setStoreScheme", "getStoreScheme$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UniversalLinkData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int h = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public String customScheme;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public String webSchemeMobile;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public String webSchemeAndroid;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public String actionType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public Boolean auth;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public String dialogMsg;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public String storeScheme;

    /* JADX INFO: compiled from: UniversalLinkData.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<UniversalLinkData> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public UniversalLinkData() {
        this((String) null, (String) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, 127, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void n(UniversalLinkData self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.customScheme != null) {
            output.z(serialDesc, 0, Y0.a, self.customScheme);
        }
        if (output.o(serialDesc, 1) || self.webSchemeMobile != null) {
            output.z(serialDesc, 1, Y0.a, self.webSchemeMobile);
        }
        if (output.o(serialDesc, 2) || self.webSchemeAndroid != null) {
            output.z(serialDesc, 2, Y0.a, self.webSchemeAndroid);
        }
        if (output.o(serialDesc, 3) || self.actionType != null) {
            output.z(serialDesc, 3, Y0.a, self.actionType);
        }
        if (output.o(serialDesc, 4) || self.auth != null) {
            output.z(serialDesc, 4, i.a, self.auth);
        }
        if (output.o(serialDesc, 5) || self.dialogMsg != null) {
            output.z(serialDesc, 5, Y0.a, self.dialogMsg);
        }
        if (!output.o(serialDesc, 6) && self.storeScheme == null) {
            return;
        }
        output.z(serialDesc, 6, Y0.a, self.storeScheme);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getActionType() {
        return this.actionType;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Boolean getAuth() {
        return this.auth;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getCustomScheme() {
        return this.customScheme;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getDialogMsg() {
        return this.dialogMsg;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getStoreScheme() {
        return this.storeScheme;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalLinkData)) {
            return false;
        }
        UniversalLinkData universalLinkData = (UniversalLinkData) other;
        return Intrinsics.e(this.customScheme, universalLinkData.customScheme) && Intrinsics.e(this.webSchemeMobile, universalLinkData.webSchemeMobile) && Intrinsics.e(this.webSchemeAndroid, universalLinkData.webSchemeAndroid) && Intrinsics.e(this.actionType, universalLinkData.actionType) && Intrinsics.e(this.auth, universalLinkData.auth) && Intrinsics.e(this.dialogMsg, universalLinkData.dialogMsg) && Intrinsics.e(this.storeScheme, universalLinkData.storeScheme);
    }

    public final boolean f() {
        String str = this.actionType;
        return !(str == null || StringsKt__StringsKt.z0(str));
    }

    public final boolean g() {
        String str = this.customScheme;
        return (str == null || StringsKt__StringsKt.z0(str) || l(this.customScheme)) ? false : true;
    }

    public final boolean h() {
        String str = this.storeScheme;
        return (str == null || StringsKt__StringsKt.z0(str) || l(this.storeScheme)) ? false : true;
    }

    public int hashCode() {
        String str = this.customScheme;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.webSchemeMobile;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.webSchemeAndroid;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.actionType;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.auth;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.dialogMsg;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.storeScheme;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final boolean i() {
        return g() || j() || h();
    }

    public final boolean j() {
        String strM = m();
        return (strM == null || StringsKt__StringsKt.z0(strM) || !l(m())) ? false : true;
    }

    public final boolean k() {
        return Intrinsics.e(this.auth, Boolean.TRUE);
    }

    public final boolean l(String url) {
        if (url == null) {
            return false;
        }
        return s.Y(url, "http", false, 2, (Object) null) || s.Y(url, "https", false, 2, (Object) null);
    }

    public final String m() {
        String str = this.webSchemeAndroid;
        return str == null ? this.webSchemeMobile : str;
    }

    public String toString() {
        return "UniversalLinkData(customScheme=" + this.customScheme + ", webSchemeMobile=" + this.webSchemeMobile + ", webSchemeAndroid=" + this.webSchemeAndroid + ", actionType=" + this.actionType + ", auth=" + this.auth + ", dialogMsg=" + this.dialogMsg + ", storeScheme=" + this.storeScheme + ")";
    }

    public /* synthetic */ UniversalLinkData(int i, String str, String str2, String str3, String str4, Boolean bool, String str5, String str6, T0 t0) {
        if ((i & 1) == 0) {
            this.customScheme = null;
        } else {
            this.customScheme = str;
        }
        if ((i & 2) == 0) {
            this.webSchemeMobile = null;
        } else {
            this.webSchemeMobile = str2;
        }
        if ((i & 4) == 0) {
            this.webSchemeAndroid = null;
        } else {
            this.webSchemeAndroid = str3;
        }
        if ((i & 8) == 0) {
            this.actionType = null;
        } else {
            this.actionType = str4;
        }
        if ((i & 16) == 0) {
            this.auth = null;
        } else {
            this.auth = bool;
        }
        if ((i & 32) == 0) {
            this.dialogMsg = null;
        } else {
            this.dialogMsg = str5;
        }
        if ((i & 64) == 0) {
            this.storeScheme = null;
        } else {
            this.storeScheme = str6;
        }
    }

    public UniversalLinkData(String str, String str2, String str3, String str4, Boolean bool, String str5, String str6) {
        this.customScheme = str;
        this.webSchemeMobile = str2;
        this.webSchemeAndroid = str3;
        this.actionType = str4;
        this.auth = bool;
        this.dialogMsg = str5;
        this.storeScheme = str6;
    }

    public /* synthetic */ UniversalLinkData(String str, String str2, String str3, String str4, Boolean bool, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : bool, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6);
    }
}
