package com.kakao.talk.bubble.leverage.model.component;

import My0.o;
import Py0.d;
import Qy0.T0;
import Qy0.Y0;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: KakaoLinkInfo.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0087\b\u0018\u0000 72\u00020\u0001:\u0002\u00157BA\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nBK\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\t\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0015\u0010\u001f\u0012\u0004\b#\u0010$\u001a\u0004\b \u0010\u0018\"\u0004\b!\u0010\"R*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b%\u0010\u001f\u0012\u0004\b(\u0010$\u001a\u0004\b&\u0010\u0018\"\u0004\b'\u0010\"R*\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b)\u0010\u001f\u0012\u0004\b,\u0010$\u001a\u0004\b*\u0010\u0018\"\u0004\b+\u0010\"R*\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b-\u0010\u001f\u0012\u0004\b0\u0010$\u001a\u0004\b.\u0010\u0018\"\u0004\b/\u0010\"R(\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b1\u00102\u0012\u0004\b6\u0010$\u001a\u0004\b3\u0010\u001a\"\u0004\b4\u00105¨\u00068"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/component/KakaoLinkInfo;", "", "", "linkver", "appkey", "appver", "appid", "", "template_id", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "a", "(Lcom/kakao/talk/bubble/leverage/model/component/KakaoLinkInfo;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLinkver", "setLinkver", "(Ljava/lang/String;)V", "getLinkver$annotations", "()V", "b", "getAppkey", "setAppkey", "getAppkey$annotations", "c", "getAppver", "setAppver", "getAppver$annotations", "d", "getAppid", "setAppid", "getAppid$annotations", "e", "I", "getTemplate_id", "setTemplate_id", "(I)V", "getTemplate_id$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class KakaoLinkInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int f = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public String linkver;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public String appkey;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public String appver;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public String appid;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public int template_id;

    /* JADX INFO: compiled from: KakaoLinkInfo.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/component/KakaoLinkInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/leverage/model/component/KakaoLinkInfo;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<KakaoLinkInfo> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public KakaoLinkInfo() {
        this((String) null, (String) null, (String) null, (String) null, 0, 31, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void a(KakaoLinkInfo self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.linkver != null) {
            output.z(serialDesc, 0, Y0.a, self.linkver);
        }
        if (output.o(serialDesc, 1) || self.appkey != null) {
            output.z(serialDesc, 1, Y0.a, self.appkey);
        }
        if (output.o(serialDesc, 2) || self.appver != null) {
            output.z(serialDesc, 2, Y0.a, self.appver);
        }
        if (output.o(serialDesc, 3) || self.appid != null) {
            output.z(serialDesc, 3, Y0.a, self.appid);
        }
        if (!output.o(serialDesc, 4) && self.template_id == 0) {
            return;
        }
        output.l(serialDesc, 4, self.template_id);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KakaoLinkInfo)) {
            return false;
        }
        KakaoLinkInfo kakaoLinkInfo = (KakaoLinkInfo) other;
        return Intrinsics.e(this.linkver, kakaoLinkInfo.linkver) && Intrinsics.e(this.appkey, kakaoLinkInfo.appkey) && Intrinsics.e(this.appver, kakaoLinkInfo.appver) && Intrinsics.e(this.appid, kakaoLinkInfo.appid) && this.template_id == kakaoLinkInfo.template_id;
    }

    public int hashCode() {
        String str = this.linkver;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.appkey;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.appver;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.appid;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + Integer.hashCode(this.template_id);
    }

    public String toString() {
        return "KakaoLinkInfo(linkver=" + this.linkver + ", appkey=" + this.appkey + ", appver=" + this.appver + ", appid=" + this.appid + ", template_id=" + this.template_id + ")";
    }

    public /* synthetic */ KakaoLinkInfo(int i, String str, String str2, String str3, String str4, int i2, T0 t0) {
        if ((i & 1) == 0) {
            this.linkver = null;
        } else {
            this.linkver = str;
        }
        if ((i & 2) == 0) {
            this.appkey = null;
        } else {
            this.appkey = str2;
        }
        if ((i & 4) == 0) {
            this.appver = null;
        } else {
            this.appver = str3;
        }
        if ((i & 8) == 0) {
            this.appid = null;
        } else {
            this.appid = str4;
        }
        if ((i & 16) == 0) {
            this.template_id = 0;
        } else {
            this.template_id = i2;
        }
    }

    public KakaoLinkInfo(String str, String str2, String str3, String str4, int i) {
        this.linkver = str;
        this.appkey = str2;
        this.appver = str3;
        this.appid = str4;
        this.template_id = i;
    }

    public /* synthetic */ KakaoLinkInfo(String str, String str2, String str3, String str4, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? 0 : i);
    }
}
